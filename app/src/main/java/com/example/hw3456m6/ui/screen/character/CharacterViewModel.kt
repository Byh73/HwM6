package com.example.hw3456m6.ui.screen.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.hw3456m6.data.repository.CharactersRepository

class CharactersViewModel(private val repository: CharactersRepository) : ViewModel() {
    val characters = repository.getCharactersPager()
        .flow
        .cachedIn(viewModelScope)
}