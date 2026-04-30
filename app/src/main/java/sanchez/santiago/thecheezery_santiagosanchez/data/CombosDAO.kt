package sanchez.santiago.thecheezery_santiagosanchez.data

import android.content.ContentValues
import android.database.Cursor
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.CombosEntry
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsComboEntry
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsEntry
import sanchez.santiago.thecheezery_santiagosanchez.domain.Combo
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.domain.ProductType

class CombosDAO(private val dbHelper: DatabaseHelper) {

    fun insertCombo(combo: Combo, productIds: List<Int>): Long {
        val db = dbHelper.writableDatabase
        db.beginTransaction()
        try {
            val values = ContentValues().apply {
                put(CombosEntry.COLUMN_NAME, combo.name)
                put(CombosEntry.COLUMN_PRICE, combo.price)
            }
            val comboId = db.insert(CombosEntry.TABLE_NAME, null, values)

            if (comboId != -1L) {
                productIds.forEach { productId ->
                    val relValues = ContentValues().apply {
                        put(ProductsComboEntry.COLUMN_COMBO_ID, comboId)
                        put(ProductsComboEntry.COLUMN_PRODUCT_ID, productId)
                    }
                    db.insert(ProductsComboEntry.TABLE_NAME, null, relValues)
                }
            }
            db.setTransactionSuccessful()
            return comboId
        } finally {
            db.endTransaction()
        }
    }

    fun getAllCombos(): List<Combo> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(CombosEntry.TABLE_NAME, null, null, null, null, null, null)
        val combos = mutableListOf<Combo>()
        with(cursor) {
            while (moveToNext()) {
                val comboId = getInt(getColumnIndexOrThrow(CombosEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(CombosEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE))
                
                val products = getProductsForCombo(comboId)
                combos.add(Combo(comboId, name, price, products))
            }
        }
        cursor.close()
        return combos
    }

    private fun getProductsForCombo(comboId: Int): List<Product> {
        val db = dbHelper.readableDatabase
        val query = """
            SELECT p.* FROM ${ProductsEntry.TABLE_NAME} p
            JOIN ${ProductsComboEntry.TABLE_NAME} pc ON p.${ProductsEntry.COLUMN_ID} = pc.${ProductsComboEntry.COLUMN_PRODUCT_ID}
            WHERE pc.${ProductsComboEntry.COLUMN_COMBO_ID} = ?
        """.trimIndent()
        
        val cursor = db.rawQuery(query, arrayOf(comboId.toString()))
        val products = mutableListOf<Product>()
        with(cursor) {
            while (moveToNext()) {
                products.add(mapCursorToProduct(this))
            }
        }
        cursor.close()
        return products
    }

    private fun mapCursorToProduct(cursor: Cursor): Product {
        val id = cursor.getInt(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_ID))
        val name = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME))
        val image = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE))
        val price = cursor.getFloat(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE))
        val description = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION))
        val typeStr = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE))
        val type = try { ProductType.valueOf(typeStr) } catch (e: Exception) { ProductType.HOT_DRINKS }
        return Product(id, name, price, image, description, type)
    }
}
