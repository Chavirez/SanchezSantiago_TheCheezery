package sanchez.santiago.thecheezery_santiagosanchez.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sanchez.santiago.thecheezery_santiagosanchez.R
import sanchez.santiago.thecheezery_santiagosanchez.components.ProductForm
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.viewmodel.ProductsViewModel
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.Pinky
@Composable
fun ProductsScreen(
    innerPadding: PaddingValues,
    products: List<Product>,
    onSaveProduct: (name: String, price: Float, image: String, description: String) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(innerPadding),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ProductForm(onSaveProduct)
        Spacer(Modifier.height(20.dp))
        Text("Products", textAlign = TextAlign.Center, fontSize = 30.sp)
        LazyColumn(Modifier.fillMaxWidth()) {
            items(products) { product ->
                Row {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher_background),
                        contentDescription = null
                    )
                    Column {
                        Text(product.name)
                        Text("${product.description}")
                    }

                    Text("$${product.price}")
                }
            }
        }
    }
}

@Composable
fun ShowProducts(viewModel: ProductsViewModel){

    Column{
        Text("Productos")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)){
            items(viewModel.productsListState){ product ->

                ProductItem(product)

           }
        }
    }
}

@Composable
fun ProductItem(product: Product){

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
        Image(painterResource(R.drawable.espresso), contentDescription = "espresso")
        Column(modifier = Modifier.fillMaxWidth(0.7F)){
            Text("${product.name}")
            Text("${product.description}")
        }
        Text("$${product.price}")
    }

}

@Composable
fun AddProductScreen(innerPadding: PaddingValues, viewModel: ProductsViewModel = viewModel()){

    var name by remember { mutableStateOf( value = "") }
    var priceField by remember { mutableStateOf( value = "") }
    var description by remember { mutableStateOf( value = "") }

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth().padding(innerPadding)
            Text("Add a new product", color = Pinky, fontSize = 30.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Spacer(Modifier.height( height = 30.dp))
            OutlinedTextField(
            value = name,
            onValueChange = {name = it},
            label = {Text( text = "Name")}
    )
            OutlinedTextField(
            value = priceField,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        onValueChange = {priceField = it},
        label = {Text( text = "Price")},
        trailingIcon = { Image(
            painter = painterResource( id = R.drawable.dollar_24),
            contentDescription = "Dolar icon",
        ) }
    )

    OutlinedTextField(
        value = description,
        onValueChange = {description = it},
        label = {Text( text = "Description")},
    )
}

@Preview(showBackground = true)
@Composable
fun ProductsScreenPreview() {
    ProductsScreen(
        PaddingValues(20.dp),
        listOf(Product(1, "Latte", 40f, "", "")),
        { _, _, _, _ -> }
    )
}
