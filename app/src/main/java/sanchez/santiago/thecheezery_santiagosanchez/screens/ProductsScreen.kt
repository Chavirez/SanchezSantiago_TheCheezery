package sanchez.santiago.thecheezery_santiagosanchez.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import sanchez.santiago.thecheezery_santiagosanchez.R
import sanchez.santiago.thecheezery_santiagosanchez.components.ProductForm
import sanchez.santiago.thecheezery_santiagosanchez.domain.Product
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.Pinky
import sanchez.santiago.thecheezery_santiagosanchez.viewmodel.ProductsViewModel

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
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ShowProducts(viewModel: ProductsViewModel) {
    Column {
        Text("Productos")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(viewModel.productsListState) { product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: Product) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = product.image,
            contentDescription = product.name,
            modifier = Modifier.size(64.dp),
            placeholder = painterResource(R.drawable.espresso),
            error = painterResource(R.drawable.espresso),
            contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(product.name, fontSize = 18.sp)
            product.description?.let {
                Text(it, fontSize = 14.sp, color = MaterialTheme.colorScheme.secondary)
            }
        }
        Text("$${product.price}")
    }
}

@Composable
fun AddProductScreen(innerPadding: PaddingValues, viewModel: ProductsViewModel = viewModel()) {
    var name by remember { mutableStateOf("") }
    var priceField by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
    ) {
        Text(
            text = "Add a new product",
            color = Pinky,
            fontSize = 30.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(30.dp))
        
        // Imagen seleccionable
        Box(
            modifier = Modifier
                .size(120.dp)
                .clickable { launcher.launch("image/*") }
                .background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.medium),
            contentAlignment = Alignment.Center
        ) {
            if (imageUri != null) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = "Selected image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    painter = painterResource(android.R.drawable.ic_menu_camera),
                    contentDescription = "Select image",
                    modifier = Modifier.size(48.dp)
                )
            }
        }
        
        Text("Tap to select an image", fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )
        OutlinedTextField(
            value = priceField,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { priceField = it },
            label = { Text("Price") },
            trailingIcon = {
                Image(
                    painter = painterResource(id = R.drawable.dollar_24),
                    contentDescription = "Dolar icon"
                )
            }
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") }
        )
        
        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            viewModel.saveProduct(
                Product(
                    name = name,
                    price = priceField.toFloatOrNull() ?: 0f,
                    description = description,
                    image = imageUri?.toString() ?: ""
                )
            )
        }) {
            Text("Save Product")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductsScreenPreview() {
    ProductsScreen(
        PaddingValues(20.dp),
        listOf(Product(1, "Latte", 40f, "", "Delicious coffee")),
        { _, _, _, _ -> }
    )
}
