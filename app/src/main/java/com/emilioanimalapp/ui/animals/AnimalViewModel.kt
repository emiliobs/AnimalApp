package com.emilioanimalapp.ui.animals

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.emilioanimalapp.data.database.AnimalDatabase
import com.emilioanimalapp.data.model.Animal
import com.emilioanimalapp.data.repository.AnimalRepository
import kotlinx.coroutines.launch

// EN: AndroidViewModel is like the brain - it survives screen rotations!
// ES: AndroidViewModel es como el cerebro - ¡sobrevive las rotaciones de pantalla! 🔄
class AnimalViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AnimalRepository

    // EN: allAnimals automatically updates the UI when data changes - like magic! 🪄
    // ES: allAnimals actualiza la UI automáticamente cuando los datos cambian - ¡magia! 🪄
    val allAnimals: LiveData<List<Animal>>

    init {
        // EN: init is the first thing that runs when ViewModel is created
        // ES: init es lo primero que corre cuando se crea el ViewModel 🚀
        val dao = AnimalDatabase.getDatabase(application).animalDao()
        repository = AnimalRepository(dao)
        allAnimals = repository.allAnimals
    }

    // EN: insert - adds a new animal. viewModelScope means "run in background"
    // ES: insert - agrega un animal nuevo. viewModelScope significa "corre en segundo plano" 🔄
    fun insert(animal: Animal) = viewModelScope.launch {
        repository.insert(animal)
    }

    // EN: update - edits an existing animal
    // ES: update - edita un animal existente ✏️
    fun update(animal: Animal) = viewModelScope.launch {
        repository.update(animal)
    }

    // EN: delete - removes an animal forever
    // ES: delete - elimina un animal para siempre 🗑️
    fun delete(animal: Animal) = viewModelScope.launch {
        repository.delete(animal)
    }
}