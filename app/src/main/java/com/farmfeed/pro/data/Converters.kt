package com.farmfeed.pro.data

import androidx.room.TypeConverter
import com.farmfeed.pro.data.model.AnimalType

class Converters {
    @TypeConverter
    fun fromAnimalType(value: AnimalType): String {
        return value.name
    }

    @TypeConverter
    fun toAnimalType(value: String): AnimalType {
        return AnimalType.valueOf(value)
    }
}
