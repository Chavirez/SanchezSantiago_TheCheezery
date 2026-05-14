package sanchez.santiago.thecheezery_santiagosanchez.data.entity

import androidx.room.*

@Entity(
    tableName = "ProductsCombo",
    foreignKeys = [
        ForeignKey(
            entity = ProductEntity::class,
            parentColumns = ["idProduct"],
            childColumns = ["idProduct"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ComboEntity::class,
            parentColumns = ["idCombo"],
            childColumns = ["idCombo"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["idProduct"]),
        Index(value = ["idCombo"]),
        Index(value = ["idProduct", "idCombo"], unique = true)
    ]
)
data class ComboProductsEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "idProductCombo")
    val id: Int = 0,

    @ColumnInfo(name = "idCombo")
    val idCombo: Int,

    @ColumnInfo(name = "idProduct")
    val idProduct: Int
)
