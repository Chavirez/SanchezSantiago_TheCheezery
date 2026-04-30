package sanchez.santiago.thecheezery_santiagosanchez.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import sanchez.santiago.thecheezery_santiagosanchez.data.ProductDAO
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.domain.ProductType

class ProductsViewModel(private val dao: ProductDAO, private val context: Context) : ViewModel() {

    var productsListState by mutableStateOf(listOf<Product>())
        private set

    fun saveProduct(product: Product) {
        val newProduct = dao.insertProduct(product)
        if (newProduct != -1L) {
            Toast.makeText(context, "Product saved", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Error trying to save the product", Toast.LENGTH_SHORT).show()
        }
    }

    fun getAllProducts() {
        productsListState = dao.getAllProducts()
    }

    fun getProductsByType(type: ProductType) {
        productsListState = dao.getProductsByType(type)
    }
}
