package com.example.hw3456m6.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.hw3456m6.data.db.dao.FavoriteCharacterDao
import com.example.hw3456m6.ui.model.CharacterModel

@Database(entities = [CharacterModel::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteCharacterDao(): FavoriteCharacterDao
}