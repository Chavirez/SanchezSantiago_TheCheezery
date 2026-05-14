package sanchez.santiago.thecheezery_santiagosanchez.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboProductsEntity

@Dao
interface ProductComboDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombo(productCombo: ComboProductsEntity)
}
