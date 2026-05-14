package sanchez.santiago.thecheezery_santiagosanchez.data

object CheezeryContract {

    object ProductsEntry {
        const val TABLE_NAME = "Products"
        const val COLUMN_ID = "idProduct"
        const val COLUMN_NAME = "nameProduct"
        const val COLUMN_PRICE = "priceProduct"
        const val COLUMN_IMAGE = "imageProduct"
        const val COLUMN_DESCRIPTION = "descriptionProduct"
        const val COLUMN_TYPE = "typeProduct"
    }

    object CombosEntry {
        const val TABLE_NAME = "Combos"
        const val COLUMN_ID = "comboId"
        const val COLUMN_NAME = "comboName"
        const val COLUMN_PRICE = "comboPrice"
    }

    object ProductsComboEntry {
        const val TABLE_NAME = "ProductsCombo"
        const val COLUMN_ID = "id"
        const val COLUMN_COMBO_ID = "comboId"
        const val COLUMN_PRODUCT_ID = "productId"
    }

}
