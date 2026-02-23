package com.vicpoo.hilt.core.presentation.navigation

sealed class AppDestinations(val route: String) {
    object JsonPlaceholder : AppDestinations("jsonplaceholder")
    object RickAndMorty : AppDestinations("rickandmorty")
}