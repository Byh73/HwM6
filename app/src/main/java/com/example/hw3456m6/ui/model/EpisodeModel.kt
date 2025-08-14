package com.example.hw3456m6.ui.model

import com.example.hw3456m6.data.dto.EpisodeResponse

data class EpisodeModel(
    val id: Int,
    val name: String,
    val airDate: String,
    val episode: String,
)

fun EpisodeResponse.toEpisodeModel(): EpisodeModel {
    return EpisodeModel(
        id = this.id,
        name = this.name,
        airDate = this.airDate,
        episode = this.episode
    )
}