package com.example.hw3456m6.data.serviceLocator

import com.example.hw3456m6.ui.screen.Location.LocationsViewModel
import com.example.hw3456m6.ui.screen.Location.detail.LocationDetailViewModel
import com.example.hw3456m6.ui.screen.character.CharactersViewModel
import com.example.hw3456m6.ui.screen.character.detail.CharacterDetailViewModel
import com.example.hw3456m6.ui.screen.episodes.EpisodesViewModel
import com.example.hw3456m6.ui.screen.episodes.detail.EpisodeDetailViewModel
import com.example.hw3456m6.ui.screen.favorite.FavoriteCharactersViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val uiModule = module {
    viewModel { CharactersViewModel(get()) }
    viewModel { LocationsViewModel(get()) }
    viewModel { EpisodesViewModel(get()) }
    viewModel { FavoriteCharactersViewModel(get()) }
    viewModel { CharacterDetailViewModel(get()) }
    viewModel { EpisodeDetailViewModel(get()) }
    viewModel { LocationDetailViewModel(get()) }
}