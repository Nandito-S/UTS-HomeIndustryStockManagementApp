package com.homeindustryapp.uts.data

enum class ItemType { MATERIAL, PRODUCT }

data class ItemModel(
    val id: String,
    val name: String,
    val type: ItemType,
    var stock: Double,
    val minThreshold: Double,
    val unit: String
)

object DataRepository {
    val itemList = mutableListOf<ItemModel>()

    init {
        itemList.add(ItemModel("P01", "Detergen Cair 500ml", ItemType.PRODUCT, 20.0, 10.0, "Pcs"))
        itemList.add(ItemModel("P02", "Detergen Cair 1L", ItemType.PRODUCT, 15.0, 5.0, "Pcs"))
        itemList.add(ItemModel("P03", "Detergen Cair 5L", ItemType.PRODUCT, 4.0, 2.0, "Pcs"))
        itemList.add(ItemModel("P04", "Sabun Cuci Piring 500ml", ItemType.PRODUCT, 25.0, 10.0, "Pcs"))
        itemList.add(ItemModel("P05", "Sabun Cuci Piring 1L", ItemType.PRODUCT, 10.0, 5.0, "Pcs"))
        itemList.add(ItemModel("P06", "Sabun Cuci Piring 5L", ItemType.PRODUCT, 2.0, 2.0, "Pcs"))
        itemList.add(ItemModel("P07", "Softener", ItemType.PRODUCT, 18.0, 5.0, "Pcs"))
        itemList.add(ItemModel("P08", "Karbol Lantai", ItemType.PRODUCT, 8.0, 5.0, "Pcs"))
        itemList.add(ItemModel("P09", "Spray Setrika", ItemType.PRODUCT, 20.0, 10.0, "Pcs"))
        itemList.add(ItemModel("P10", "Sabun Mandi (Apple Sweet)", ItemType.PRODUCT, 10.0, 5.0, "Botol"))
        itemList.add(ItemModel("P11", "Sabun Mandi (Vanilla)", ItemType.PRODUCT, 8.0, 5.0, "Botol"))
        itemList.add(ItemModel("P12", "Sabun Mandi (Lemon Fresh)", ItemType.PRODUCT, 12.0, 5.0, "Botol"))
        itemList.add(ItemModel("P13", "Pembersih Lantai (Apple Sweet)", ItemType.PRODUCT, 15.0, 10.0, "Pouch"))
        itemList.add(ItemModel("P14", "Pembersih Lantai (Paris Hilton)", ItemType.PRODUCT, 20.0, 10.0, "Pouch"))


        itemList.add(ItemModel("M01", "Texapon", ItemType.MATERIAL, 50.0, 10.0, "Kg"))
        itemList.add(ItemModel("M02", "NaCl", ItemType.MATERIAL, 30.0, 5.0, "Kg"))
        itemList.add(ItemModel("M03", "Na2SO4", ItemType.MATERIAL, 20.0, 5.0, "Kg"))
        itemList.add(ItemModel("M04", "EDTA", ItemType.MATERIAL, 5.0, 0.5, "Kg"))
        itemList.add(ItemModel("M05", "Citrun", ItemType.MATERIAL, 10.0, 2.0, "Kg"))
        itemList.add(ItemModel("M06", "CAPB", ItemType.MATERIAL, 15.0, 3.0, "Liter"))
        itemList.add(ItemModel("M07", "Foam Booster", ItemType.MATERIAL, 10.0, 2.0, "Liter"))
        itemList.add(ItemModel("M08", "Soda Ash", ItemType.MATERIAL, 12.0, 3.0, "Kg"))
        itemList.add(ItemModel("M09", "Arpus", ItemType.MATERIAL, 5.0, 1.0, "Kg"))
        itemList.add(ItemModel("M10", "NaOH", ItemType.MATERIAL, 10.0, 2.0, "Kg"))
        itemList.add(ItemModel("M11", "Kamper", ItemType.MATERIAL, 5.0, 1.0, "Kg"))
        itemList.add(ItemModel("M12", "Pine Oil", ItemType.MATERIAL, 5.0, 1.0, "Liter"))
        itemList.add(ItemModel("M13", "Metanol", ItemType.MATERIAL, 20.0, 5.0, "Liter"))
        itemList.add(ItemModel("M14", "Fixlative", ItemType.MATERIAL, 2.0, 0.2, "Liter"))
        itemList.add(ItemModel("M15", "Soft Lake", ItemType.MATERIAL, 5.0, 1.0, "Kg"))
        itemList.add(ItemModel("M16", "Propilenglicol", ItemType.MATERIAL, 5.0, 1.0, "Liter"))


        itemList.add(ItemModel("F01", "Parfum Ocean Blue", ItemType.MATERIAL, 1.0, 0.2, "Liter"))
        itemList.add(ItemModel("F02", "Parfum Apple Sweet", ItemType.MATERIAL, 1.0, 0.2, "Liter"))
        itemList.add(ItemModel("F03", "Parfum Vanilla", ItemType.MATERIAL, 0.8, 0.2, "Liter"))
        itemList.add(ItemModel("F04", "Parfum Strawberry", ItemType.MATERIAL, 1.0, 0.2, "Liter"))
        itemList.add(ItemModel("F05", "Parfum Paris Hilton", ItemType.MATERIAL, 0.4, 0.1, "Liter"))
        itemList.add(ItemModel("F06", "Parfum Lemon Fresh", ItemType.MATERIAL, 1.2, 0.2, "Liter"))

        itemList.add(ItemModel("C01", "Pewarna Biru", ItemType.MATERIAL, 0.5, 0.1, "Kg"))
        itemList.add(ItemModel("C02", "Pewarna Merah", ItemType.MATERIAL, 0.5, 0.1, "Kg"))
        itemList.add(ItemModel("C03", "Pewarna Kuning", ItemType.MATERIAL, 0.5, 0.1, "Kg"))
        itemList.add(ItemModel("C04", "Pewarna Hijau", ItemType.MATERIAL, 0.5, 0.1, "Kg"))
        itemList.add(ItemModel("C05", "Pewarna Ungu", ItemType.MATERIAL, 1.0, 0.1, "Kg"))
        itemList.add(ItemModel("C06", "Pewarna Jingga", ItemType.MATERIAL, 1.0, 0.1, "Kg"))

        itemList.add(ItemModel("X01", "Glycerin", ItemType.MATERIAL, 5.0, 1.0, "Liter"))
        itemList.add(ItemModel("X02", "Preservative", ItemType.MATERIAL, 2.0, 0.2, "Kg"))
    }

    fun getLowStockItems() = itemList.filter { it.stock <= it.minThreshold }
    fun getTotalProducts() = itemList.count { it.type == ItemType.PRODUCT }
    fun getTotalMaterials() = itemList.count { it.type == ItemType.MATERIAL }


    fun addNewItem(name: String, type: ItemType, unit: String, minThreshold: Double) {
        val newId = if(type == ItemType.PRODUCT) "P${itemList.size + 1}" else "M${itemList.size + 1}"
        itemList.add(ItemModel(newId, name, type, 0.0, minThreshold, unit))
    }
}