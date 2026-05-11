package com.farmfeed.pro.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.farmfeed.pro.R
import com.farmfeed.pro.data.model.AnimalType
import com.farmfeed.pro.data.model.FeedIngredient
import com.farmfeed.pro.databinding.ItemIngredientBinding

class IngredientAdapter(private val animalType: AnimalType?) : RecyclerView.Adapter<IngredientAdapter.ViewHolder>() {

    private val ingredients: List<FeedIngredient> = when (animalType) {
        AnimalType.COW -> listOf(
            FeedIngredient("Maize", "Makka", 0.88f, 0.09f, 13.5f, 22f),
            FeedIngredient("Wheat Bran", "Chokar", 0.89f, 0.14f, 10.0f, 25f),
            FeedIngredient("Cottonseed Cake", "Binola", 0.92f, 0.22f, 11.0f, 34f),
            FeedIngredient("Green Fodder", "Hara Chara", 0.25f, 0.03f, 2.5f, 5f),
            FeedIngredient("Dry Hay", "Sookhi Ghaas", 0.90f, 0.07f, 8.0f, 12f),
            FeedIngredient("Silage", "Silage", 0.35f, 0.08f, 10.5f, 15f),
            FeedIngredient("Mineral Mixture", "Khanij Mishran", 0.95f, 0f, 0f, 60f)
        )
        AnimalType.BUFFALO -> listOf(
            FeedIngredient("Maize Fodder", "Makka Chara", 0.28f, 0.02f, 2.8f, 6f),
            FeedIngredient("Mustard Cake", "Sarson Khali", 0.90f, 0.35f, 11.5f, 30f),
            FeedIngredient("Cottonseed Cake", "Binola", 0.92f, 0.22f, 11.0f, 34f),
            FeedIngredient("Napier Grass", "Napier", 0.22f, 0.02f, 2.2f, 4f),
            FeedIngredient("Wheat Bran", "Chokar", 0.89f, 0.14f, 10.0f, 25f),
            FeedIngredient("Rice Bran", "Rice Polish", 0.91f, 0.12f, 12.0f, 18f),
            FeedIngredient("Dry Straw", "Bhusa", 0.90f, 0.03f, 6.0f, 8f)
        )
        AnimalType.POULTRY -> listOf(
            FeedIngredient("Maize", "Makka", 0.88f, 0.09f, 13.5f, 22f),
            FeedIngredient("Soybean Meal", "Soybean Khali", 0.91f, 0.45f, 12.5f, 45f),
            FeedIngredient("Rice Bran", "Rice Polish", 0.91f, 0.12f, 12.0f, 18f),
            FeedIngredient("Fish Meal", "Machli ka Chura", 0.92f, 0.60f, 11.0f, 75f),
            FeedIngredient("Groundnut Cake", "Moongfali Khali", 0.92f, 0.45f, 13.0f, 40f),
            FeedIngredient("Mineral Supplements", "Khanij Purak", 0.98f, 0f, 0f, 50f),
            FeedIngredient("Protein Feed", "Protein Khurak", 0.90f, 0.40f, 12.0f, 42f)
        )
        AnimalType.GOAT -> listOf(
            FeedIngredient("Green Leaves", "Hari Pattiyan", 0.25f, 0.04f, 3.0f, 4f),
            FeedIngredient("Shrubs", "Jhariyan", 0.30f, 0.03f, 2.5f, 2f),
            FeedIngredient("Dry Fodder", "Sookha Chara", 0.90f, 0.05f, 7.5f, 10f),
            FeedIngredient("Maize Grain", "Makka", 0.88f, 0.09f, 13.5f, 22f),
            FeedIngredient("Wheat Bran", "Chokar", 0.89f, 0.14f, 10.0f, 25f),
            FeedIngredient("Oil Cakes", "Tel ki Khali", 0.91f, 0.30f, 11.0f, 32f),
            FeedIngredient("Mineral Mixture", "Khanij Mishran", 0.95f, 0f, 0f, 60f)
        )
        AnimalType.SHEEP -> listOf(
            FeedIngredient("Grass Fodder", "Ghaas", 0.20f, 0.02f, 2.0f, 3f),
            FeedIngredient("Hay", "Sookhi Ghaas", 0.90f, 0.07f, 8.0f, 12f),
            FeedIngredient("Silage", "Silage", 0.35f, 0.08f, 10.5f, 15f),
            FeedIngredient("Maize", "Makka", 0.88f, 0.09f, 13.5f, 22f),
            FeedIngredient("Wheat Bran", "Chokar", 0.89f, 0.14f, 10.0f, 25f),
            FeedIngredient("Legume Fodder", "Dalhan Chara", 0.25f, 0.05f, 2.8f, 8f),
            FeedIngredient("Salt & Minerals", "Namak aur Khanij", 0.98f, 0f, 0f, 40f)
        )
        AnimalType.PIG -> listOf(
            FeedIngredient("Maize", "Makka", 0.88f, 0.09f, 13.5f, 22f),
            FeedIngredient("Soybean Meal", "Soybean Khali", 0.91f, 0.45f, 12.5f, 45f),
            FeedIngredient("Rice Bran", "Rice Polish", 0.91f, 0.12f, 12.0f, 18f),
            FeedIngredient("Kitchen Waste", "Rasoi Kachra", 0.20f, 0.02f, 3.0f, 0f),
            FeedIngredient("Groundnut Cake", "Moongfali Khali", 0.92f, 0.45f, 13.0f, 40f),
            FeedIngredient("Protein Supplements", "Protein Purak", 0.90f, 0.40f, 12.0f, 50f),
            FeedIngredient("Vitamin & Minerals", "Vitamin Mishran", 0.98f, 0f, 0f, 80f)
        )
        else -> emptyList()
    }

    fun getSelectedIngredients(): List<FeedIngredient> {
        return ingredients.filter { it.isSelected }
    }

    class ViewHolder(val binding: ItemIngredientBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemIngredientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = ingredients[position]
        with(holder.binding) {
            txtName.text = item.name
            txtLocalName.text = "(${item.localName})"
            txtPrice.text = "₹ ${item.costPerKg.toInt()}/kg"
            
            checkBox.setOnCheckedChangeListener(null)
            checkBox.isChecked = item.isSelected
            
            // Set initial toggle state
            toggleGroup.check(when(item.quantityKg) {
                0.5f -> R.id.btn05
                1.5f -> R.id.btn15
                2.0f -> R.id.btn2
                else -> R.id.btn1
            })

            txtMultiplier.text = "x${item.multiplier}"

            checkBox.setOnCheckedChangeListener { _, isChecked ->
                item.isSelected = isChecked
            }

            toggleGroup.addOnButtonCheckedListener { _, checkedId, isChecked ->
                if (isChecked) {
                    item.quantityKg = when(checkedId) {
                        R.id.btn05 -> 0.5f
                        R.id.btn15 -> 1.5f
                        R.id.btn2 -> 2.0f
                        else -> 1.0f
                    }
                }
            }

            btnPlus.setOnClickListener {
                item.multiplier++
                txtMultiplier.text = "x${item.multiplier}"
            }

            btnMinus.setOnClickListener {
                if (item.multiplier > 1) {
                    item.multiplier--
                    txtMultiplier.text = "x${item.multiplier}"
                }
            }

            root.setOnClickListener {
                checkBox.isChecked = !checkBox.isChecked
            }
        }
    }

    override fun getItemCount() = ingredients.size
}
