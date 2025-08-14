package com.example.hw3456m6.ui.screen.episodes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.hw3456m6.data.repository.EpisodesRepository

class EpisodesViewModel(private val repository: EpisodesRepository) : ViewModel() {
    val episodes = repository.getEpisodesPager()
        .flow
        .cachedIn(viewModelScope)
}