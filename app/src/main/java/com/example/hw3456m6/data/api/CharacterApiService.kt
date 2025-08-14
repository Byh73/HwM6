package com.example.hw3456m6.data.api

import com.example.hw3456m6.data.dto.CharactersResultResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApiService {

    @GET("api/character")
    suspend fun getAllCharacters(
        @Query("page") page: Int
    ): CharactersResultResponse
}