package com.example.hw3456m6.data.paging.character

import com.example.hw3456m6.ui.model.CharacterModel

sealed class CharacterDetailState {
    object Loading : CharacterDetailState()
    data class Success(val character: CharacterModel) : CharacterDetailState()
    data class Error(val message: String) : CharacterDetailState()
}