package sanchez.santiago.thecheezery_santiagosanchez

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import sanchez.santiago.thecheezery_santiagosanchez.data.DatabaseHelper
import sanchez.santiago.thecheezery_santiagosanchez.data.ProductDAO
import sanchez.santiago.thecheezery_santiagosanchez.domain.ProductType
import sanchez.santiago.thecheezery_santiagosanchez.screens.AddProductScreen
import sanchez.santiago.thecheezery_santiagosanchez.screens.MenuScreen
import sanchez.santiago.thecheezery_santiagosanchez.screens.ProductsScreen
import sanchez.santiago.thecheezery_santiagosanchez.screens.WelcomeScreen
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.TheCheezery_SantiagoSanchezTheme
import sanchez.santiago.thecheezery_santiagosanchez.viewmodel.ProductsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dbHelper = DatabaseHelper(this)
        val dao = ProductDAO(dbHelper)

        setContent {
            TheCheezery_SantiagoSanchezTheme {
                val navController = rememberNavController()
                
                // Proveemos el ViewModel con el DAO y Context necesarios
                val viewModel: ProductsViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return ProductsViewModel(dao, applicationContext) as T
                        }
                    }
                )

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "welcome"
                    ) {
                        composable("welcome") {
                            WelcomeScreen(onGetStarted = {
                                navController.navigate("menu")
                            })
                        }
                        
                        composable("menu") {
                            MenuScreen(
                                onProductTypeClick = { type ->
                                    navController.navigate("products/${type.name}")
                                },
                                onAddProductClick = {
                                    navController.navigate("add_product")
                                }
                            )
                        }
                        
                        composable(
                            route = "products/{type}",
                            arguments = listOf(navArgument("type") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val typeStr = backStackEntry.arguments?.getString("type")
                            val type = typeStr?.let { ProductType.valueOf(it) } ?: ProductType.HOT_DRINKS
                            
                            // Cargamos los productos filtrados cuando entramos a la pantalla
                            LaunchedEffect(type) {
                                viewModel.getProductsByType(type)
                            }

                            ProductsScreen(
                                innerPadding = innerPadding,
                                products = viewModel.productsListState,
                                onSaveProduct = { name, price, image, description ->
                                    // Lógica opcional para guardar desde esta pantalla
                                }
                            )
                        }
                        
                        composable("add_product") {
                            AddProductScreen(
                                innerPadding = innerPadding,
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}
