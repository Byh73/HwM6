package com.example.hw3456m6.data.api

import com.example.hw3456m6.data.dto.LocationsResultResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface LocationApiService {

    @GET("api/location")
    suspend fun getAllLocations(
        @Query("page") page: Int
    ): LocationsResultResponse
}