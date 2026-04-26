package com.homeindustryapp.uts

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.tabs.TabLayoutMediator
import com.google.android.material.textfield.TextInputEditText
import com.homeindustryapp.uts.data.DataRepository
import com.homeindustryapp.uts.data.ItemModel
import com.homeindustryapp.uts.data.ItemType
import com.homeindustryapp.uts.databinding.FragmentStockBinding

class StockFragment : Fragment() {

    private lateinit var binding: FragmentStockBinding
    private var searchQuery = ""
    private lateinit var pagerAdapter: StockPagerAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_stock, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupViewPagerAndTabs()
        setupSearch()
    }

    private fun setupViewPagerAndTabs() {
        pagerAdapter = StockPagerAdapter()
        binding.viewPager.adapter = pagerAdapter
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = if (position == 0) "DAFTAR PRODUK" else "DAFTAR BAHAN"
        }.attach()
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s.toString()
                pagerAdapter.notifyDataSetChanged()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    inner class StockPagerAdapter : RecyclerView.Adapter<StockPagerAdapter.PageViewHolder>() {
        inner class PageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val container = view.findViewById<LinearLayout>(R.id.containerStokPage)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
            val view =
                LayoutInflater.from(parent.context).inflate(R.layout.item_stock_page, parent, false)
            return PageViewHolder(view)
        }

        override fun getItemCount(): Int = 2
        override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
            holder.container.removeAllViews()

            val currentType = if (position == 0) ItemType.PRODUCT else ItemType.MATERIAL
            val filteredList = DataRepository.itemList.filter {
                it.type == currentType && it.name.contains(searchQuery, ignoreCase = true)
            }

            if (filteredList.isEmpty()) {
                val tvEmpty = TextView(requireContext()).apply {
                    text = "Barang tidak ditemukan"
                    setPadding(0, 32, 0, 0)
                }
                holder.container.addView(tvEmpty)
            } else {
                for (item in filteredList) {
                    val card = createItemCard(item)
                    holder.container.addView(card)
                }
            }
        }
    }


    private fun createItemCard(item: ItemModel): View {
        val cardView = LayoutInflater.from(requireContext()).inflate(R.layout.item_stock_card, null)

        val layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
        )
        layoutParams.setMargins(0, 0, 0, 24)
        cardView.layoutParams = layoutParams

        val cvBadge = cardView.findViewById<com.google.android.material.card.MaterialCardView>(R.id.cvStatusBadge)
        val tvName = cardView.findViewById<TextView>(R.id.tvItemName)
        val tvStock = cardView.findViewById<TextView>(R.id.tvItemStock)
        val tvStatus = cardView.findViewById<TextView>(R.id.tvItemStatus)
        val ivIcon = cardView.findViewById<ImageView>(R.id.ivIconType)


        ivIcon.setImageResource(if (item.type == ItemType.MATERIAL) R.drawable.ic_science else R.drawable.ic_inventory)

        tvName.text = item.name
        tvStock.text = "Sisa: ${item.stock} ${item.unit}"


        val mainCard = cardView as com.google.android.material.card.MaterialCardView
        if (item.stock <= item.minThreshold) {
            tvStatus.text = "STOK MENIPIS"
            cvBadge.setCardBackgroundColor(Color.parseColor("#FF5252"))
            mainCard.setCardBackgroundColor(Color.parseColor("#FFEBEE"))
        } else {
            tvStatus.text = "STOK AMAN"
            cvBadge.setCardBackgroundColor(Color.parseColor("#4CAF50"))
            mainCard.setCardBackgroundColor(Color.parseColor("#FFFFFF"))
        }

        mainCard.setOnClickListener {
            showUpdateStockDialog(item)
        }

        return mainCard
    }


    private fun showUpdateStockDialog(item: ItemModel) {
        val dialogView =
            LayoutInflater.from(requireContext()).inflate(R.layout.dialog_update_stock, null)
        val tvTitle = dialogView.findViewById<TextView>(R.id.tvDialogTitle)
        val rbMasuk = dialogView.findViewById<RadioButton>(R.id.rbMasuk)
        val etQuantity = dialogView.findViewById<TextInputEditText>(R.id.etQuantity)

        tvTitle.text = "Update Stok: ${item.name}"

        MaterialAlertDialogBuilder(requireContext()).setView(dialogView)
            .setPositiveButton("Simpan") { dialog, _ ->
                val inputText = etQuantity.text.toString()
                if (inputText.isNotEmpty()) {
                    val inputValue = inputText.toDoubleOrNull()
                    if (inputValue != null) {
                        if (rbMasuk.isChecked) item.stock += inputValue else item.stock -= inputValue
                        if (item.stock < 0.0) item.stock = 0.0

                        Toast.makeText(requireContext(), "Stok diupdate!", Toast.LENGTH_SHORT)
                            .show()
                        pagerAdapter.notifyDataSetChanged()
                    }
                }
                dialog.dismiss()
            }.setNegativeButton("Batal") { dialog, _ -> dialog.cancel() }.show()
    }
}