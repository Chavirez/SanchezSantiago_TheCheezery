package sanchez.santiago.thecheezery_santiagosanchez.data.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ProductEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboProductsEntity

data class ComboWithProducts(
    @Embedded
    val combo: ComboEntity,

    @Relation(
        parentColumn = "idCombo",
        entityColumn = "idProduct",
        associateBy = Junction(
            value = ComboProductsEntity::class,
            parentColumn = "idCombo",
            entityColumn = "idProduct"
        )
    )
    val products: List<ProductEntity>
)
