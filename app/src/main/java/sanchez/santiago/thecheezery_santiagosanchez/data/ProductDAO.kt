package sanchez.santiago.thecheezery_santiagosanchez.data

import android.content.ContentValues
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsEntry
import kotlin.arrayOf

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

    fun getAllProducts(): List<Product>{

        val db = dbHelper.readableDatabase
        val cursor = db.query(
            ProductsEntry.TABLE_NAME,
            arrayOf(ProductsEntry.COLUMN_ID,
                ProductsEntry.TABLE_NAME,
                ProductsEntry.COLUMN_PRICE,
                ProductsEntry.COLUMN_IMAGE,
                ProductsEntry.COLUMN_DESCRIPTION
        ),
        null,null,null,null,null)

        val products = mutableListOf<Product>()

        with (cursor){

            while (moveToNext()){

                val id = getInt(getColumnIndexOrThrow(ProductsEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME))
                val image = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE))
                val price = getFloat(getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE))
                val description = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION))

                products.add(Product(id, name, price, image, description))

            }

        }
        cursor.close()

        return products

    }

    fun getProductById(productId : Int): Product?{
        val db = dbHelper.readableDatabase
        val cursor = db.query(
        ProductsEntry.TABLE_NAME,
        arrayOf(ProductsEntry.COLUMN_ID,
            ProductsEntry.TABLE_NAME,
            ProductsEntry.COLUMN_PRICE,
            ProductsEntry.COLUMN_IMAGE,
            ProductsEntry.COLUMN_DESCRIPTION
        ),
        "${ProductsEntry.COLUMN_ID} = ?",
        arrayOf(productId.toString()),
        null, null, null)

        val product : Product ? = cursor.use{
            if(it.moveToFirst()){
                val id = it.getInt(it.getColumnIndexOrThrow(ProductsEntry.COLUMN_ID))
                val name = it.getString(it.getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME))
                val image = it.getString(it.getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE))
                val price = it.getFloat(it.getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE))
                val description = it.getString(it.getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION))

                Product(id, name, price, image, description)
            } else {null}
        }

        return product
    }

    
}