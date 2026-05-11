package com.farmfeed.pro.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.farmfeed.pro.data.model.AnimalProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimalProfileDao {
    @Query("SELECT * FROM animal_profiles")
    fun getAllProfiles(): Flow<List<AnimalProfile>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: AnimalProfile)

    @Query("DELETE FROM animal_profiles WHERE id = :id")
    suspend fun deleteProfile(id: Long)
}
