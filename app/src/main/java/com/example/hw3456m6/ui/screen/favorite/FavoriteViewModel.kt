package com.example.hw3456m6.ui.screen.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hw3456m6.data.repository.FavoriteCharactersRepository
import com.example.hw3456m6.ui.model.CharacterModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class FavoriteCharactersViewModel(private val repository: FavoriteCharactersRepository) :
    ViewModel() {
    val favoriteCharacters: Flow<List<CharacterModel>> = repository.favoriteCharacters

    fun addFavoriteCharacter(character: CharacterModel) {
        viewModelScope.launch {
            repository.addFavoriteCharacter(character)
        }
    }

    fun removeFavoriteCharacter(character: CharacterModel) {
        viewModelScope.launch {
            repository.removeFavoriteCharacter(character)
        }
    }

    fun isFavorite(id: Int, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            callback(repository.isFavorite(id))
        }
    }
}