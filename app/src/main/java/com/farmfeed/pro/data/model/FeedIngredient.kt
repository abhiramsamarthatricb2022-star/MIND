package com.farmfeed.pro.data.model

data class FeedIngredient(
    val name: String,
    val localName: String,
    val dryMatter: Float, // percentage
    val crudeProtein: Float, // percentage
    val energy: Float, // MJ/kg
    val costPerKg: Float,
    var isSelected: Boolean = false,
    var quantityKg: Float = 1.0f, // Base quantity selected (0.5, 1, 1.5, 2)
    var multiplier: Int = 1 // Number of packets/units
) {
    val totalWeight: Float get() = quantityKg * multiplier
}
