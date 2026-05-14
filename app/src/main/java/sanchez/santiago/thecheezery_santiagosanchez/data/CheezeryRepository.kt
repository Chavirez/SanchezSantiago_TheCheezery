package sanchez.santiago.thecheezery_santiagosanchez.data

import kotlinx.coroutines.flow.Flow
import sanchez.santiago.thecheezery_santiagosanchez.data.dao.ProductDao
import sanchez.santiago.thecheezery_santiagosanchez.data.dao.ComboDao
import sanchez.santiago.thecheezery_santiagosanchez.data.dao.ProductComboDao
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ProductEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboProductsEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.relation.ComboWithProducts

class CheezeryRepository(private val database: AppDatabase) {

    private val productDao = database.productDao()
    private val comboDao = database.comboDao()
    private val productComboDao = database.productComboDao()

    // Product Functions
    suspend fun insertProduct(product: ProductEntity): Long {
        return productDao.insertProduct(product)
    }

    suspend fun insertProducts(products: List<ProductEntity>) {
        productDao.insertProducts(products)
    }

    suspend fun updateProduct(product: ProductEntity) {
        productDao.updateProduct(product)
    }

    suspend fun deleteProduct(product: ProductEntity) {
        productDao.deleteProduct(product)
    }

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    suspend fun getProductById(id: Int): ProductEntity? {
        return productDao.getProductById(productId = id)
    }

    fun searchProducts(name: String): Flow<List<ProductEntity>> {
        return productDao.searchProducts(name)
    }

    // Combo Functions
    suspend fun insertCombo(combo: ComboEntity): Long {
        return comboDao.insertCombo(combo)
    }

    suspend fun updateCombo(combo: ComboEntity) {
        comboDao.updateCombo(combo)
    }

    suspend fun deleteCombo(combo: ComboEntity) {
        comboDao.deleteCombo(combo)
    }

    fun getAllCombosWithProducts(): Flow<List<ComboWithProducts>> {
        return comboDao.getAllCombosWithProducts()
    }

    suspend fun getComboWithProductsById(comboId: Int): ComboWithProducts? {
        return comboDao.getComboWithProductsById(comboId)
    }

    // Relation Functions
    suspend fun insertProductCombo(productCombo: ComboProductsEntity) {
        productComboDao.insertProductCombo(productCombo)
    }
}
