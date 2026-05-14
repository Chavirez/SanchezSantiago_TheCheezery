package sanchez.santiago.thecheezery_santiagosanchez.data.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ProductComboEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.relation.ComboWithProducts

@Dao
interface ComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCombo(combo: ComboEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductCombo(productCombo: ProductComboEntity)

    @Update
    suspend fun updateCombo(combo: ComboEntity)

    @Delete
    suspend fun deleteCombo(combo: ComboEntity)

    @Transaction
    @Query("SELECT * FROM Combos")
    fun getAllCombosWithProducts(): Flow<List<ComboWithProducts>>

    @Transaction
    @Query("SELECT * FROM Combos WHERE idCombo = :comboId")
    suspend fun getComboWithProductsById(comboId: Int): ComboWithProducts?
}
