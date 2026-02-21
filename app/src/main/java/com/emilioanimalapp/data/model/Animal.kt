package com.emilioanimalapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// EN: This "mold" tells our app what every Animal looks like
// ES: Este "molde" le dice a nuestra app cómo es cada Animal

@Entity(tableName = "animals")
// EN: @Entity means "this class is a table in our database"
// ES: @Entity significa "esta clase es una tabla en nuestra base de datos" 🗄️
data class Animal(

        @PrimaryKey(autoGenerate = true)
        // EN: @PrimaryKey is like a unique ID card for each animal - no two are the same
        // ES: @PrimaryKey es como una cédula única para cada animal - no hay dos iguales 🪪
        val id: Int = 0,

    // EN: The animal's name - like "Lion" or "Elephant"
    // ES: El nombre del animal - como "León" o "Elefante"
        val name: String,

    // EN: What type of animal it is - like "Mammal" or "Reptile"
    // ES: Qué tipo de animal es - como "Mamífero" o "Reptil"
        val type: String,

    // EN: A short description of the animal
    // ES: Una descripción corta del animal
        val description: String,

    // EN: We save the path to the animal's photo here
    // ES: Aquí guardamos la ruta a la foto del animal 📸
        val imagePath: String = ""
)