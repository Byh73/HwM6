package com.example.hw3456m6.data.api

import com.example.hw3456m6.data.dto.EpisodesResultResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface EpisodeApiService {

    @GET("api/episode")
    suspend fun getAllEpisodes(
        @Query("page") page: Int
    ): EpisodesResultResponse
}