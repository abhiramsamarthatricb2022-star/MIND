package com.farmfeed.pro.data.model

enum class AnimalType(
    val displayName: String, 
    val icon: String,
    val minWeight: Float,
    val maxWeight: Float,
    val defaultWeight: Float
) {
    COW("Cow", "🐄", 100f, 800f, 450f),
    BUFFALO("Buffalo", "🐃", 200f, 1000f, 600f),
    POULTRY("Poultry", "🐔", 0.5f, 10f, 2f),
    GOAT("Goat", "🐐", 10f, 150f, 40f),
    SHEEP("Sheep", "🐑", 15f, 160f, 50f),
    PIG("Pig", "🐖", 20f, 400f, 100f)
}
