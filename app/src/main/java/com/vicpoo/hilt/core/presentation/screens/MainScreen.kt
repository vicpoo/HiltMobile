//MainScreen.kt
package com.vicpoo.hilt.core.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vicpoo.hilt.core.presentation.navigation.AppDestinations
import com.vicpoo.hilt.core.presentation.viewmodels.MainViewModel
import com.vicpoo.hilt.features.jsonplaceholder.presentation.screens.PostsScreen
import com.vicpoo.hilt.features.rickandmorty.presentation.screens.CharactersScreen

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = hiltViewModel()
) {
    val currentDestination by viewModel.currentDestination.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        when (currentDestination) {
            is AppDestinations.JsonPlaceholder -> {
                PostsScreen(
                    onNavigateToRickAndMorty = {
                        viewModel.navigateTo(AppDestinations.RickAndMorty)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
            is AppDestinations.RickAndMorty -> {
                CharactersScreen(
                    onNavigateBack = {
                        viewModel.navigateTo(AppDestinations.JsonPlaceholder)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}