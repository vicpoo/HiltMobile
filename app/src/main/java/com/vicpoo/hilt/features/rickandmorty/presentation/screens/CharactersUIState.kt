//CharactersUIState.kt
package com.vicpoo.hilt.features.rickandmorty.presentation.screens

import com.vicpoo.hilt.features.rickandmorty.domain.entities.Character

data class CharactersUIState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val currentPage: Int = 1,
    val hasMorePages: Boolean = true,
    val isLoadingMore: Boolean = false
)