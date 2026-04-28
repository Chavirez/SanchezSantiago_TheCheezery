package sanchez.santiago.thecheezery_santiagosanchez.domain

enum class ProductType(val displayName: String) {
    HOT_DRINKS("Hot drinks"),
    COLD_DRINKS("Cold drinks"),
    SALTIES("Salties"),
    SWEETS("Sweets")
}

data class Product(
    val id: Int = 0,
    val name: String,
    val price: Float,
    val image: String? = null,
    val description: String? = null,
    val type: ProductType = ProductType.HOT_DRINKS
)
