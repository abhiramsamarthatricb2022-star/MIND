package com.farmfeed.pro.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animal_profiles")
data class AnimalProfile(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val type: AnimalType,
    val weight: Float, // in kg
    val milkYield: Float = 0f, // in liters/day
    val fatPercentage: Float = 4.0f,
    val lactationStage: String = "Middle",
    val breed: String = "Local",
    val healthStatus: String = "Healthy", // Healthy, Under Treatment, Need Checkup
    val lastVaccinationDate: String = "Not recorded",
    val nextCheckupDate: String = "Scheduled: Oct 25"
)
