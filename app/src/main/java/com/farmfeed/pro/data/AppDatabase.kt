package com.farmfeed.pro.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.farmfeed.pro.data.model.AnimalProfile

@Database(entities = [AnimalProfile::class], version = 2, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun animalProfileDao(): AnimalProfileDao
}
