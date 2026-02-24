package com.emilioanimalapp.data.repository

import androidx.lifecycle.LiveData
import com.emilioanimalapp.data.database.AnimalDao
import com.emilioanimalapp.data.model.Animal

// EN: The Repository is the "messenger" - it knows how to talk to the database
// ES: El Repository es el "mensajero" - sabe cómo hablarle a la base de datos 📨
class AnimalRepository(private val animalDao: AnimalDao) {

    // EN: This automatically updates every time the database changes, like magic! 🪄
    // ES: Esto se actualiza automáticamente cada vez que la BD cambia, ¡como magia! 🪄
    val allAnimals: LiveData<List<Animal>> = animalDao.getAllAnimals()

    // EN: ADD animal - we use suspend because it runs in the background
    // ES: AGREGAR animal - usamos suspend porque corre en segundo plano 🔄
    suspend fun insert(animal: Animal) {
        animalDao.insertAnimal(animal)
    }

    // EN: UPDATE animal - like editing a contact in your phone
    // ES: ACTUALIZAR animal - como editar un contacto en tu teléfono ✏️
    suspend fun update(animal: Animal) {
        animalDao.updateAnimal(animal)
    }

    // EN: DELETE animal - removes it forever from the database
    // ES: ELIMINAR animal - lo borra para siempre de la base de datos 🗑️
    suspend fun delete(animal: Animal) {
        animalDao.deleteAnimal(animal)
    }
}