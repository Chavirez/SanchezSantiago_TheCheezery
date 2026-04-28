package sanchez.santiago.thecheezery_santiagosanchez.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sanchez.santiago.thecheezery_santiagosanchez.R
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.Brighter_Pink
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.Less_Purple
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.Pinky
import sanchez.santiago.thecheezery_santiagosanchez.ui.theme.Very_purple

@Composable
fun MenuScreen() {
    val firstGradient = Brush.verticalGradient(listOf(Brighter_Pink, Pinky))
    val secondGradient = Brush.verticalGradient(listOf(Pinky, Less_Purple))
    val thirdGradient = Brush.verticalGradient(listOf(Less_Purple, Very_purple))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        
        Image(
            painter = painterResource(id = R.drawable.grupo2),
            contentDescription = "The Cheezery Logo",
            modifier = Modifier.size(180.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MenuItem("Hot drinks", firstGradient)
                MenuItem("Salties", secondGradient)
                MenuItem("Combos", thirdGradient)
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MenuItem("Cold drinks", firstGradient)
                MenuItem("Sweets", secondGradient)
                MenuItem("Add new product", thirdGradient)
            }
        }
    }
}

@Composable
fun MenuItem(text: String, gradient: Brush) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 16.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    MenuScreen()
}
