package com.example.hw3456m6.data.paging.location

import com.example.hw3456m6.ui.model.LocationModel

sealed class LocationDetailState {
    object Loading : LocationDetailState()
    data class Success(val location:
                       LocationModel) : LocationDetailState()
    data class Error(val message: String) : LocationDetailState()
}