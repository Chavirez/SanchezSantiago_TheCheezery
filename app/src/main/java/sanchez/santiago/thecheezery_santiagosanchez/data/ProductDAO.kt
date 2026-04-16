package sanchez.santiago.thecheezery_santiagosanchez.data

import android.content.ContentValues
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsEntry

class ProductDAO(private val dbHelper: DatabaseHelper) {

    fun insertProduct(product: Product): Long{
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductsEntry.COLUMN_ID, product.id)
            put(ProductsEntry.COLUMN_NAME, product.name)
            put(ProductsEntry.COLUMN_IMAGE, product.image)
            put(ProductsEntry.COLUMN_PRICE, product.price)
            put(ProductsEntry.COLUMN_DESCRIPTION, product.description)
        }

        return db.insert(ProductsEntry.TABLE_NAME, null, values)

    }

    
}