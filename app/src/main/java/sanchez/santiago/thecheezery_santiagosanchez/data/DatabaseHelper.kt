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
        private const val DATABASE_VERSION = 3 // Incrementado a 3 para incluir tablas de combos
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
            FOREIGN KEY(${ProductsComboEntry.COLUMN_COMBO_ID}) REFERENCES ${CombosEntry.TABLE_NAME}(${CombosEntry.COLUMN_ID}),
            FOREIGN KEY(${ProductsComboEntry.COLUMN_PRODUCT_ID}) REFERENCES ${ProductsEntry.TABLE_NAME}(${ProductsEntry.COLUMN_ID})
        )""".trimIndent())
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE ${ProductsEntry.TABLE_NAME} ADD COLUMN ${ProductsEntry.COLUMN_TYPE} TEXT NOT NULL DEFAULT 'HOT_DRINKS'")
        }
        if (oldVersion < 3) {
            // Crear tablas de combos si estamos subiendo a v3
            db.execSQL("""CREATE TABLE ${CombosEntry.TABLE_NAME} (
                ${CombosEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${CombosEntry.COLUMN_NAME} TEXT NOT NULL,
                ${CombosEntry.COLUMN_PRICE} REAL NOT NULL
            )""".trimIndent())

            db.execSQL("""CREATE TABLE ${ProductsComboEntry.TABLE_NAME} (
                ${ProductsComboEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${ProductsComboEntry.COLUMN_COMBO_ID} INTEGER NOT NULL,
                ${ProductsComboEntry.COLUMN_PRODUCT_ID} INTEGER NOT NULL,
                FOREIGN KEY(${ProductsComboEntry.COLUMN_COMBO_ID}) REFERENCES ${CombosEntry.TABLE_NAME}(${CombosEntry.COLUMN_ID}),
                FOREIGN KEY(${ProductsComboEntry.COLUMN_PRODUCT_ID}) REFERENCES ${ProductsEntry.TABLE_NAME}(${ProductsEntry.COLUMN_ID})
            )""".trimIndent())
        }
    }
}
