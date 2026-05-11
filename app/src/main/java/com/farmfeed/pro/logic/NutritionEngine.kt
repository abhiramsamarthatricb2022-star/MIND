package com.farmfeed.pro.logic

import com.farmfeed.pro.data.model.AnimalProfile
import com.farmfeed.pro.data.model.FeedIngredient
import com.farmfeed.pro.data.model.FeedRecipeResult

object NutritionEngine {

    fun calculateRecipe(
        profile: AnimalProfile,
        selectedIngredients: List<FeedIngredient>
    ): FeedRecipeResult {
        // Required DMI logic based on animal weight
        val requiredDmi = profile.weight * 0.03f
        val requiredProtein = requiredDmi * 0.16f
        
        val recipe = mutableMapOf<String, Float>()
        var totalHomemadeCost = 0f
        var totalQuantityProvided = 0f
        
        selectedIngredients.forEach { ingredient ->
            // Use totalWeight (quantity * multiplier)
            val weight = ingredient.totalWeight
            recipe[ingredient.localName] = weight
            totalHomemadeCost += weight * ingredient.costPerKg
            totalQuantityProvided += weight
        }

        // market baseline
        val standardMarketPricePerKg = 32f 
        val totalMarketDailyCost = requiredDmi * standardMarketPricePerKg
        
        // Savings compare what farmer provides vs market cost of same amount
        val marketCostOfSameQuantity = totalQuantityProvided * standardMarketPricePerKg
        val dailySavings = marketCostOfSameQuantity - totalHomemadeCost

        return FeedRecipeResult(
            dailyDMI = totalQuantityProvided,
            dailyProtein = requiredProtein,
            ingredientsMap = recipe,
            homemadeCost = totalHomemadeCost,
            marketCost = totalMarketDailyCost,
            monthlySavings = dailySavings * 30
        )
    }
}
