package com.farmfeed.pro.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farmfeed.pro.data.AnimalProfileDao
import com.farmfeed.pro.data.model.AnimalProfile
import com.farmfeed.pro.data.model.AnimalType
import com.farmfeed.pro.data.model.FeedIngredient
import com.farmfeed.pro.data.model.FeedRecipeResult
import com.farmfeed.pro.logic.NutritionEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StepperViewModel : ViewModel() {
    var selectedAnimalType: AnimalType? = null
    var weight: Float = 400f
    var milkYield: Float = 10f
    var profileName: String = "My Animal"
    
    private val _selectedIngredients = MutableStateFlow<List<FeedIngredient>>(emptyList())
    val selectedIngredients: StateFlow<List<FeedIngredient>> = _selectedIngredients

    fun setSelectedIngredients(ingredients: List<FeedIngredient>) {
        _selectedIngredients.value = ingredients
    }

    fun calculateResult(): FeedRecipeResult? {
        val type = selectedAnimalType ?: return null
        val profile = AnimalProfile(
            name = profileName,
            type = type,
            weight = weight,
            milkYield = milkYield
        )
        return NutritionEngine.calculateRecipe(profile, _selectedIngredients.value)
    }

    fun saveProfile(dao: AnimalProfileDao) {
        val type = selectedAnimalType ?: return
        viewModelScope.launch {
            dao.insertProfile(
                AnimalProfile(
                    name = profileName,
                    type = type,
                    weight = weight,
                    milkYield = milkYield
                )
            )
        }
    }
}
