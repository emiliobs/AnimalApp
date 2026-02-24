package com.emilioanimalapp.ui.animals

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.emilioanimalapp.R
import com.emilioanimalapp.data.model.Animal
import com.emilioanimalapp.databinding.ItemAnimalBinding

// EN: ListAdapter is a smart adapter that only updates items that changed (better performance!)
// ES: ListAdapter es un adapter inteligente que solo actualiza los items que cambiaron (¡mejor rendimiento!) 🚀
class AnimalAdapter(
        private val onEditClick: (Animal) -> Unit,
        private val onDeleteClick: (Animal) -> Unit
) : ListAdapter<Animal, AnimalAdapter.AnimalViewHolder>(DiffCallback()) {

    // EN: This creates one "card" view for each animal
    // ES: Esto crea una "tarjeta" vista para cada animal 🐾
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val binding = ItemAnimalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AnimalViewHolder(binding)
    }

    // EN: This fills each card with the animal's data
    // ES: Esto llena cada tarjeta con los datos del animal 📝
    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    // EN: ViewHolder holds one animal card and fills it with data
    // ES: ViewHolder sostiene una tarjeta de animal y la llena con datos
    inner class AnimalViewHolder(
            private val binding: ItemAnimalBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(animal: Animal) {
            // EN: Fill the text fields with animal data
            // ES: Llenar los campos de texto con datos del animal 📝
            binding.tvAnimalName.text = animal.name
            binding.tvAnimalType.text = animal.type
            binding.tvAnimalDescription.text = animal.description

            // EN: Load the animal photo using Glide
            // ES: Cargar la foto del animal usando Glide 🖼️
            if (animal.imagePath.isNotEmpty()) {
                Glide.with(binding.imgAnimal.context)
                    .load(Uri.parse(animal.imagePath))
                    .centerCrop()
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(binding.imgAnimal)
            } else {
                binding.imgAnimal.setImageResource(R.drawable.ic_launcher_background)
            }

            // EN: When edit button is clicked, send this animal to the edit screen
            // ES: Cuando se hace click en editar, enviar este animal a la pantalla de edición ✏️
            binding.btnEdit.setOnClickListener {
                onEditClick(animal)
            }

            // EN: When delete button is clicked, remove this animal
            // ES: Cuando se hace click en eliminar, borrar este animal 🗑️
            binding.btnDelete.setOnClickListener {
                onDeleteClick(animal)
            }
        }
    }

    // EN: DiffCallback helps the list know WHAT changed so it only redraws what's necessary
    // ES: DiffCallback ayuda a la lista a saber QUÉ cambió para solo redibujar lo necesario ⚡
    class DiffCallback : DiffUtil.ItemCallback<Animal>() {
        override fun areItemsTheSame(oldItem: Animal, newItem: Animal): Boolean {
            // EN: Are they the same animal? Compare IDs
            // ES: ¿Son el mismo animal? Comparar IDs 🪪
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Animal, newItem: Animal): Boolean {
            // EN: Did the animal's data change?
            // ES: ¿Cambiaron los datos del animal?
            return oldItem == newItem
        }
    }
}