package com.farmfeed.pro.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farmfeed.pro.data.AnimalProfileDao
import com.farmfeed.pro.data.model.AnimalProfile
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val dao: AnimalProfileDao) : ViewModel() {

    val allProfiles: StateFlow<List<AnimalProfile>> = dao.getAllProfiles()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addProfile(profile: AnimalProfile) {
        viewModelScope.launch {
            dao.insertProfile(profile)
        }
    }
}
