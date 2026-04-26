package com.homeindustryapp.uts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.homeindustryapp.uts.data.DataRepository
import com.homeindustryapp.uts.data.ItemType
import com.homeindustryapp.uts.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {

    private lateinit var binding: FragmentDashboardBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_dashboard, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val namaUser = arguments?.getString("NAMA_USER")
        if (!namaUser.isNullOrEmpty()) {
            binding.tvGreeting.text = "Halo, $namaUser!"
        }


        updateDashboardData()


        binding.btnKelolaStok.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, StockFragment())
                .addToBackStack(null)
                .commit()
        }
        binding.btnTambahBaru.setOnClickListener {
            showAddItemDialog()
        }
        binding.scrollLowStock.setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            false
        }
    }

    private fun updateDashboardData() {
        binding.tvTotalProducts.text = "${DataRepository.getTotalProducts()} Item"
        binding.tvTotalMaterials.text = "${DataRepository.getTotalMaterials()} Item"
        val lowStockItems = DataRepository.getLowStockItems()
        binding.containerLowStock.removeAllViews()

        if (lowStockItems.isEmpty()) {
            val tvAman = TextView(requireContext()).apply {
                text = "Aman, Stok di dalam Gudang masih Berlimpah"
                setTextColor(android.graphics.Color.parseColor("#01579B"))
                textSize = 14f
            }
            binding.containerLowStock.addView(tvAman)
        } else {
            for (item in lowStockItems) {
                val row = LinearLayout(requireContext()).apply {
                    orientation = LinearLayout.HORIZONTAL
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply { setMargins(0, 0, 0, 20) }
                }


                val tvName = TextView(requireContext()).apply {
                    text = "• ${item.name}"
                    layoutParams =
                        LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.5f)
                    setTextColor(android.graphics.Color.parseColor("#01579B"))
                    textSize = 14f
                }


                val tvStock = TextView(requireContext()).apply {
                    text = "${item.stock} ${item.unit}"
                    layoutParams =
                        LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.5f)
                    setTextColor(android.graphics.Color.parseColor("#FF5252"))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                    textSize = 14f
                    gravity = android.view.Gravity.END
                }

                row.addView(tvName)
                row.addView(tvStock)
                binding.containerLowStock.addView(row)
            }
        }
    }

    private fun showAddItemDialog() {
        val dialogView =
            LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_item, null)

        val etName = dialogView.findViewById<TextInputEditText>(R.id.etNewItemName)
        val etUnit = dialogView.findViewById<TextInputEditText>(R.id.etNewItemUnit)
        val etMinThreshold = dialogView.findViewById<TextInputEditText>(R.id.etNewItemMinThreshold)
        val rbProduct = dialogView.findViewById<RadioButton>(R.id.rbProduct)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Input Barang Baru")
            .setView(dialogView)
            .setPositiveButton("Tambah") { dialog, _ ->
                val name = etName.text.toString()
                val unit = etUnit.text.toString()
                val thresholdStr = etMinThreshold.text.toString()

                if (name.isNotEmpty() && unit.isNotEmpty() && thresholdStr.isNotEmpty()) {
                    val type = if (rbProduct.isChecked) ItemType.PRODUCT else ItemType.MATERIAL
                    val minThreshold = thresholdStr.toDoubleOrNull() ?: 5.0

                    DataRepository.addNewItem(name, type, unit, minThreshold)

                    Toast.makeText(
                        requireContext(),
                        "$name berhasil didaftarkan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    updateDashboardData()
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Form tidak boleh kosong",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ -> dialog.cancel() }
            .show()
    }
}