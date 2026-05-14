package sanchez.santiago.thecheezery_santiagosanchez.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import sanchez.santiago.thecheezery_santiagosanchez.data.dao.ProductDao
import sanchez.santiago.thecheezery_santiagosanchez.data.dao.ComboDao
import sanchez.santiago.thecheezery_santiagosanchez.data.dao.ProductComboDao
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ProductEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboEntity
import sanchez.santiago.thecheezery_santiagosanchez.data.entity.ComboProductsEntity

@Database(
    entities = [ProductEntity::class, ComboEntity::class, ComboProductsEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun comboDao(): ComboDao
    abstract fun productComboDao(): ProductComboDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cheezery.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
