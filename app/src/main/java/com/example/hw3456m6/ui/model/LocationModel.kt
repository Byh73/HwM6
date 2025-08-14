package com.example.hw3456m6.ui.model

import com.example.hw3456m6.data.dto.LocationResponse


data class LocationModel(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
)

fun LocationResponse.toLocationModel(): LocationModel {
    return LocationModel(
        id = this.id,
        name = this.name,
        type = this.type,
        dimension = this.dimension
    )
}