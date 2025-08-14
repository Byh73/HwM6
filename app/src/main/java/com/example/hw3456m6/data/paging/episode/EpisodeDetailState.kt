package com.example.hw3456m6.data.paging.episode

import com.example.hw3456m6.ui.model.EpisodeModel

sealed class EpisodeDetailState {
    object Loading : EpisodeDetailState()
    data class Success(val episode: EpisodeModel) : EpisodeDetailState()
    data class Error(val message: String) : EpisodeDetailState()
}