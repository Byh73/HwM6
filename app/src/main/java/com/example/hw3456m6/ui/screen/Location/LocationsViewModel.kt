package com.example.hw3456m6.ui.screen.Location

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.hw3456m6.data.repository.LocationsRepository

class LocationsViewModel(private val repository: LocationsRepository) : ViewModel() {
    val locations = repository.getLocationsPager()
        .flow
        .cachedIn(viewModelScope)
}