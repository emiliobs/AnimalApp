package com.emilioanimalapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.emilioanimalapp.data.model.Animal

// EN: @Database tells Room "this is our main filing cabinet with Animal files inside"
// ES: @Database le dice a Room "este es nuestro archivero principal con fichas de Animal"
@Database(
    entities = [Animal::class], // EN: What "forms" we store / ES: Qué "fichas" guardamos
    version = 1,                // EN: Version 1 of our database / ES: Versión 1 de nuestra BD
    exportSchema = false
)
abstract class AnimalDatabase : RoomDatabase() {

    // EN: This gives us access to our "waiter" (DAO)
    // ES: Esto nos da acceso a nuestro "mesero" (DAO)
    abstract fun animalDao(): AnimalDao

    companion object {
        // EN: INSTANCE makes sure we only have ONE filing cabinet, never two
        // ES: INSTANCE asegura que solo tengamos UN archivero, nunca dos 🗄️
        @Volatile
        private var INSTANCE: AnimalDatabase? = null

        fun getDatabase(context: Context): AnimalDatabase {
            // EN: If the cabinet already exists, use it. If not, create it.
            // ES: Si el archivero ya existe, úsalo. Si no, créalo. 📦
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AnimalDatabase::class.java,
                    "animal_database" // EN: The name of our database file / ES: El nombre de nuestro archivo de BD
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}