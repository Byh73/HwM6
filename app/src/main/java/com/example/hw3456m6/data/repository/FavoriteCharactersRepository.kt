package com.example.hw3456m6.data.repository

import com.example.hw3456m6.data.db.dao.FavoriteCharacterDao
import com.example.hw3456m6.ui.model.CharacterModel

class FavoriteCharactersRepository(private val dao: FavoriteCharacterDao) {
    val favoriteCharacters = dao.getAllFavoriteCharacters()

    suspend fun addFavoriteCharacter(character: CharacterModel) {
        dao.addFavoriteCharacter(character)
    }

    suspend fun removeFavoriteCharacter(character: CharacterModel) {
        dao.removeFavoriteCharacter(character)
    }

    suspend fun isFavorite(id: Int): Boolean {
        return dao.getFavoriteCharacterById(id) != null
    }
}