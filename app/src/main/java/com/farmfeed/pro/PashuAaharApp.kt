package com.farmfeed.pro

import android.app.Application
import androidx.room.Room
import com.farmfeed.pro.data.AppDatabase

class PashuAaharApp : Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(this, AppDatabase::class.java, "pashu_aahar_db")
            .fallbackToDestructiveMigration()
            .build()
    }
}
