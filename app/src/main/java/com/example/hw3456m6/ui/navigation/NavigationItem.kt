package com.example.hw3456m6.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector

enum class NavigationItem(val route: String, val label: String, val icon: ImageVector) {
    Characters("characters", "Characters", Icons.Default.Person),
    Locations("locations", "Locations", Icons.Default.Place),
    Episodes("episodes", "Episodes", Icons.Default.List),
    FavoriteCharacters("favorite_characters", "FavoriteCharacters", Icons.Default.FavoriteBorder)
}