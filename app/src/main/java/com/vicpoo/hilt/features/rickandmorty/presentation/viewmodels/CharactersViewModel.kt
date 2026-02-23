//CharactersViewModel.kt
package com.vicpoo.hilt.features.rickandmorty.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vicpoo.hilt.features.rickandmorty.domain.usecase.GetCharactersUseCase
import com.vicpoo.hilt.features.rickandmorty.presentation.screens.CharactersUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharactersUIState())
    val uiState = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        _uiState.update {
            it.copy(isLoading = true, isRefreshing = true, error = null)
        }

        viewModelScope.launch {
            val result = getCharactersUseCase(page = 1)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { list ->
                        currentState.copy(
                            isLoading = false,
                            isRefreshing = false,
                            characters = list,
                            currentPage = 1,
                            hasMorePages = list.isNotEmpty(),
                            error = null
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            isRefreshing = false,
                            error = error.message
                        )
                    }
                )
            }
        }
    }

    fun loadMoreCharacters() {
        if (_uiState.value.isLoadingMore || !_uiState.value.hasMorePages) return

        _uiState.update { it.copy(isLoadingMore = true) }

        viewModelScope.launch {
            val nextPage = _uiState.value.currentPage + 1
            val result = getCharactersUseCase(page = nextPage)

            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { newCharacters ->
                        currentState.copy(
                            isLoadingMore = false,
                            characters = currentState.characters + newCharacters,
                            currentPage = nextPage,
                            hasMorePages = newCharacters.isNotEmpty(),
                            error = null
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoadingMore = false,
                            error = error.message
                        )
                    }
                )
            }
        }
    }

    fun refreshCharacters() {
        loadCharacters()
    }
}