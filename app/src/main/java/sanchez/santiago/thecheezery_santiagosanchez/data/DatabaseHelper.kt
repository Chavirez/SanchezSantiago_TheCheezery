package sanchez.santiago.thecheezery_santiagosanchez.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsEntry
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.CombosEntry
import sanchez.santiago.thecheezery_santiagosanchez.data.CheezeryContract.ProductsComboEntry

class DatabaseHelper(context: Context):
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "cheezery.db"
        private const val DATABASE_VERSION = 4 // Incrementado para reflejar cambios en nombres de columnas
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("PRAGMA foreign_keys = ON")
        
        // Tabla de Productos
        db.execSQL("""CREATE TABLE ${ProductsEntry.TABLE_NAME} (
            ${ProductsEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
            ${ProductsEntry.COLUMN_NAME} TEXT NOT NULL,
            ${ProductsEntry.COLUMN_IMAGE} TEXT,
            ${ProductsEntry.COLUMN_PRICE} REAL NOT NULL,
            ${ProductsEntry.COLUMN_DESCRIPTION} TEXT,
            ${ProductsEntry.COLUMN_TYPE} TEXT NOT NULL DEFAULT 'HOT_DRINKS'
        )""".trimIndent())

        // Tabla de Combos
        db.execSQL("""CREATE TABLE ${CombosEntry.TABLE_NAME} (
            ${CombosEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
            ${CombosEntry.COLUMN_NAME} TEXT NOT NULL,
            ${CombosEntry.COLUMN_PRICE} REAL NOT NULL
        )""".trimIndent())

        // Tabla de relación M:N ProductsCombo
        db.execSQL("""CREATE TABLE ${ProductsComboEntry.TABLE_NAME} (
            ${ProductsComboEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
            ${ProductsComboEntry.COLUMN_COMBO_ID} INTEGER NOT NULL,
            ${ProductsComboEntry.COLUMN_PRODUCT_ID} INTEGER NOT NULL,
            FOREIGN KEY(${ProductsComboEntry.COLUMN_COMBO_ID}) REFERENCES ${CombosEntry.TABLE_NAME}(${CombosEntry.COLUMN_ID}) ON DELETE CASCADE,
            FOREIGN KEY(${ProductsComboEntry.COLUMN_PRODUCT_ID}) REFERENCES ${ProductsEntry.TABLE_NAME}(${ProductsEntry.COLUMN_ID}) ON DELETE CASCADE
        )""".trimIndent())
        
        // Índices para ProductsCombo
        db.execSQL("CREATE INDEX index_ProductsCombo_idProduct ON ${ProductsComboEntry.TABLE_NAME} (${ProductsComboEntry.COLUMN_PRODUCT_ID})")
        db.execSQL("CREATE INDEX index_ProductsCombo_idCombo ON ${ProductsComboEntry.TABLE_NAME} (${ProductsComboEntry.COLUMN_COMBO_ID})")
        db.execSQL("CREATE UNIQUE INDEX index_ProductsCombo_unique ON ${ProductsComboEntry.TABLE_NAME} (${ProductsComboEntry.COLUMN_PRODUCT_ID}, ${ProductsComboEntry.COLUMN_COMBO_ID})")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // En un entorno de desarrollo, podemos recrear las tablas para aplicar los cambios de nombres de columnas
        db.execSQL("DROP TABLE IF EXISTS ${ProductsComboEntry.TABLE_NAME}")
        db.execSQL("DROP TABLE IF EXISTS ${CombosEntry.TABLE_NAME}")
        db.execSQL("DROP TABLE IF EXISTS ${ProductsEntry.TABLE_NAME}")
        onCreate(db)
    }
}
