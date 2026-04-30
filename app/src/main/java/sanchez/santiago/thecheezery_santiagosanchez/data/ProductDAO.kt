package sanchez.santiago.thecheezery_santiagosanchez.data

import android.content.ContentValues
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsEntry
import sanchez.santiago.thecheezery_santiagosanchez.domain.ProductType

class ProductDAO(private val dbHelper: DatabaseHelper) {

    fun insertProduct(product: Product): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductsEntry.COLUMN_NAME, product.name)
            put(ProductsEntry.COLUMN_IMAGE, product.image)
            put(ProductsEntry.COLUMN_PRICE, product.price)
            put(ProductsEntry.COLUMN_DESCRIPTION, product.description)
            put(ProductsEntry.COLUMN_TYPE, product.type.name)
        }

        return db.insert(ProductsEntry.TABLE_NAME, null, values)
    }

    fun getAllProducts(): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            ProductsEntry.TABLE_NAME,
            null, null, null, null, null, null
        )

        val products = mutableListOf<Product>()
        with(cursor) {
            while (moveToNext()) {
                products.add(mapCursorToProduct(this))
            }
        }
        cursor.close()
        return products
    }

    fun getProductsByType(type: ProductType): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            ProductsEntry.TABLE_NAME,
            null,
            "${ProductsEntry.COLUMN_TYPE} = ?",
            arrayOf(type.name),
            null, null, null
        )

        val products = mutableListOf<Product>()
        with(cursor) {
            while (moveToNext()) {
                products.add(mapCursorToProduct(this))
            }
        }
        cursor.close()
        return products
    }

    private fun mapCursorToProduct(cursor: android.database.Cursor): Product {
        val id = cursor.getInt(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_ID))
        val name = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME))
        val image = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE))
        val price = cursor.getFloat(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE))
        val description = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION))
        val typeStr = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE))
        val type = try {
            ProductType.valueOf(typeStr)
        } catch (e: Exception) {
            ProductType.HOT_DRINKS
        }

        return Product(id, name, price, image, description, type)
    }
}
