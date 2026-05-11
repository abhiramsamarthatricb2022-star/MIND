package com.farmfeed.pro.data.model

data class FeedRecipeResult(
    val dailyDMI: Float,
    val dailyProtein: Float,
    val ingredientsMap: Map<String, Float>, // Name to Quantity in kg
    val homemadeCost: Float,
    val marketCost: Float,
    val monthlySavings: Float
)
