package com.emilioanimalapp.data.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.emilioanimalapp.data.model.Animal

// EN: @Dao tells Room "this interface has all the orders for the database"
// ES: @Dao le dice a Room "esta interfaz tiene todos los pedidos para la base de datos"
@Dao
interface AnimalDao {

    // EN: GET ALL animals - like asking "show me everyone on the list"
    // ES: OBTENER TODOS los animales - como pedir "muéstrame todos de la lista" 📋
    @Query("SELECT * FROM animals ORDER BY name ASC")
    fun getAllAnimals(): LiveData<List<Animal>>

    // EN: ADD a new animal - like writing a new name on the list
    // ES: AGREGAR un nuevo animal - como escribir un nombre nuevo en la lista ➕
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimal(animal: Animal): Long

    // EN: UPDATE an animal - like erasing and rewriting on the list
    // ES: ACTUALIZAR un animal - como borrar y reescribir en la lista ✏️
    @Update
    suspend fun updateAnimal(animal: Animal): Int

    // EN: DELETE an animal - like crossing out a name from the list
    // ES: ELIMINAR un animal - como tachar un nombre de la lista 🗑️
    @Delete
    suspend fun deleteAnimal(animal: Animal)
}