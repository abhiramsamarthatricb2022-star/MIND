package com.farmfeed.pro.ui.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.farmfeed.pro.R
import com.farmfeed.pro.data.model.AnimalType
import com.farmfeed.pro.databinding.ItemAnimalBinding

class AnimalAdapter(private val onSelected: (AnimalType) -> Unit) :
    ListAdapter<AnimalType, AnimalAdapter.ViewHolder>(AnimalDiffCallback()) {

    private var selectedType: AnimalType? = null

    fun setSelected(type: AnimalType?) {
        val oldSelected = selectedType
        selectedType = type
        
        // Refresh only the affected items for efficiency
        currentList.forEachIndexed { index, animalType ->
            if (animalType == oldSelected || animalType == type) {
                notifyItemChanged(index)
            }
        }
    }

    class ViewHolder(val binding: ItemAnimalBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAnimalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val animal = getItem(position)
        val isSelected = animal == selectedType
        
        with(holder.binding) {
            txtName.text = animal.displayName
            txtIcon.text = animal.icon
            
            // Selection UI Logic
            if (isSelected) {
                cardAnimal.strokeColor = holder.itemView.context.getColor(R.color.indian_green)
                cardAnimal.strokeWidth = 6 // Thicker stroke for selected
                iconBackground.backgroundTintList = holder.itemView.context.getColorStateList(R.color.soft_green_gradient_end)
                cardAnimal.setCardBackgroundColor(holder.itemView.context.getColor(R.color.soft_green_gradient_start))
            } else {
                cardAnimal.strokeColor = Color.parseColor("#F0F0F0")
                cardAnimal.strokeWidth = 2
                iconBackground.backgroundTintList = holder.itemView.context.getColorStateList(R.color.soft_green_gradient_start)
                cardAnimal.setCardBackgroundColor(Color.WHITE)
            }

            root.setOnClickListener { 
                root.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction {
                    root.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                    onSelected(animal)
                }.start()
            }
        }
    }

    private class AnimalDiffCallback : DiffUtil.ItemCallback<AnimalType>() {
        override fun areItemsTheSame(oldItem: AnimalType, newItem: AnimalType) = oldItem == newItem
        override fun areContentsTheSame(oldItem: AnimalType, newItem: AnimalType) = oldItem == newItem
    }
}
