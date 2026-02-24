package com.emilioanimalapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.emilioanimalapp.databinding.ActivityMainBinding
import com.emilioanimalapp.ui.animals.AddAnimalActivity
import com.emilioanimalapp.ui.animals.AnimalAdapter
import com.emilioanimalapp.ui.animals.AnimalViewModel

// EN: MainActivity is the FIRST screen the user sees when opening the app
// ES: MainActivity es la PRIMERA pantalla que el usuario ve al abrir la app 📱
class MainActivity : AppCompatActivity() {

    // EN: ViewBinding lets us access our layout elements easily without findViewById
    // ES: ViewBinding nos permite acceder a los elementos del layout fácilmente 🎯
    private lateinit var binding: ActivityMainBinding

    // EN: Our brain - the ViewModel
    // ES: Nuestro cerebro - el ViewModel 🧠
    private val viewModel: AnimalViewModel by viewModels()

    // EN: Our adapter - it knows how to show each animal in the list
    // ES: Nuestro adapter - sabe cómo mostrar cada animal en la lista 📋
    private lateinit var adapter: AnimalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // EN: Connect this activity with its layout
        // ES: Conectar esta activity con su layout 🔗
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }

    // EN: Setup the list that shows all animals
    // ES: Configurar la lista que muestra todos los animales 📋
    private fun setupRecyclerView() {
        adapter = AnimalAdapter(
            onEditClick = { animal ->
                // EN: Open edit screen with the selected animal
                // ES: Abrir pantalla de edición con el animal seleccionado ✏️
                val intent = Intent(this, AddAnimalActivity::class.java)
                intent.putExtra("animal_id", animal.id)
                intent.putExtra("animal_name", animal.name)
                intent.putExtra("animal_type", animal.type)
                intent.putExtra("animal_description", animal.description)
                intent.putExtra("animal_image", animal.imagePath)
                startActivity(intent)
            },
            onDeleteClick = { animal ->
                // EN: Delete the animal from database
                // ES: Eliminar el animal de la base de datos 🗑️
                viewModel.delete(animal)
            }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    // EN: Watch for changes in the animal list and update the UI automatically
    // ES: Observar cambios en la lista y actualizar la UI automáticamente 👀
    private fun setupObservers() {
        viewModel.allAnimals.observe(this) { animals ->
            adapter.submitList(animals)
            // EN: Show empty state if no animals exist
            // ES: Mostrar estado vacío si no hay animales
            if (animals.isEmpty()) {
                binding.layoutEmpty.visibility = android.view.View.VISIBLE
                binding.recyclerView.visibility = android.view.View.GONE
            } else {
                binding.layoutEmpty.visibility = android.view.View.GONE
                binding.recyclerView.visibility = android.view.View.VISIBLE
            }
        }
    }

    // EN: Setup button clicks
    // ES: Configurar clicks de botones 👆
    private fun setupClickListeners() {
        binding.fabAdd.setOnClickListener {
            // EN: Open the Add Animal screen
            // ES: Abrir la pantalla de Agregar Animal ➕
            startActivity(Intent(this, AddAnimalActivity::class.java))
        }
    }
}