package com.emilioanimalapp.ui.animals

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.emilioanimalapp.data.model.Animal
import com.emilioanimalapp.databinding.ActivityAddAnimalBinding

// EN: This screen is used for BOTH adding and editing an animal
// ES: Esta pantalla se usa TANTO para agregar como para editar un animal ✏️
class AddAnimalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddAnimalBinding
    private val viewModel: AnimalViewModel by viewModels()

    // EN: Stores the path of the selected image
    // ES: Guarda la ruta de la imagen seleccionada 📸
    private var selectedImageUri: String = ""

    // EN: This is the animal we're editing (null if we're adding a new one)
    // ES: Este es el animal que estamos editando (null si estamos agregando uno nuevo)
    private var editingAnimalId: Int = -1

    // EN: Image picker - opens the gallery and waits for the user to pick a photo
    // ES: Selector de imagen - abre la galería y espera que el usuario escoja una foto 🖼️
    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.data?.let { uri ->
                selectedImageUri = uri.toString()
                // EN: Show the selected photo in the preview
                // ES: Mostrar la foto seleccionada en la vista previa
                Glide.with(this)
                    .load(uri)
                    .centerCrop()
                    .into(binding.imgAnimalPreview)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddAnimalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadEditingData()
        setupClickListeners()
    }

    // EN: If we're editing, load the existing animal data into the fields
    // ES: Si estamos editando, cargar los datos del animal existente en los campos 📝
    private fun loadEditingData() {
        editingAnimalId = intent.getIntExtra("animal_id", -1)

        if (editingAnimalId != -1) {
            // EN: We're in EDIT mode - fill the fields with existing data
            // ES: Estamos en modo EDITAR - llenar los campos con datos existentes ✏️
            binding.toolbar.title = "Edit Animal"
            binding.etAnimalName.setText(intent.getStringExtra("animal_name"))
            binding.etAnimalType.setText(intent.getStringExtra("animal_type"))
            binding.etAnimalDescription.setText(intent.getStringExtra("animal_description"))

            selectedImageUri = intent.getStringExtra("animal_image") ?: ""
            if (selectedImageUri.isNotEmpty()) {
                Glide.with(this)
                    .load(Uri.parse(selectedImageUri))
                    .centerCrop()
                    .into(binding.imgAnimalPreview)
            }
        } else {
            // EN: We're in ADD mode
            // ES: Estamos en modo AGREGAR ➕
            binding.toolbar.title = "Add Animal"
        }
    }

    private fun setupClickListeners() {

        // EN: Back button
        // ES: Botón de regresar ←
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // EN: Select photo button - opens the gallery
        // ES: Botón de seleccionar foto - abre la galería 📷
        binding.btnSelectImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImageLauncher.launch(intent)
        }

        // EN: Save button - validates and saves the animal
        // ES: Botón guardar - valida y guarda el animal 💾
        binding.btnSave.setOnClickListener {
            saveAnimal()
        }
    }

    private fun saveAnimal() {
        val name = binding.etAnimalName.text.toString().trim()
        val type = binding.etAnimalType.text.toString().trim()
        val description = binding.etAnimalDescription.text.toString().trim()

        // EN: Validate - make sure name and type are not empty
        // ES: Validar - asegurarse que nombre y tipo no estén vacíos ⚠️
        if (name.isEmpty()) {
            binding.etAnimalName.error = "Name is required"
            return
        }
        if (type.isEmpty()) {
            binding.etAnimalType.error = "Type is required"
            return
        }

        if (editingAnimalId != -1) {
            // EN: UPDATE existing animal
            // ES: ACTUALIZAR animal existente ✏️
            val updatedAnimal = Animal(
                id = editingAnimalId,
                name = name,
                type = type,
                description = description,
                imagePath = selectedImageUri
            )
            viewModel.update(updatedAnimal)
            Toast.makeText(this, "✅ Animal updated!", Toast.LENGTH_SHORT).show()
        } else {
            // EN: INSERT new animal
            // ES: INSERTAR nuevo animal ➕
            val newAnimal = Animal(
                name = name,
                type = type,
                description = description,
                imagePath = selectedImageUri
            )
            viewModel.insert(newAnimal)
            Toast.makeText(this, "✅ Animal saved!", Toast.LENGTH_SHORT).show()
        }

        // EN: Go back to the main screen
        // ES: Regresar a la pantalla principal 🏠
        finish()
    }
}