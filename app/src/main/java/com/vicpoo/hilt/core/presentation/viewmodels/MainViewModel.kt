package com.vicpoo.hilt.core.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vicpoo.hilt.core.presentation.navigation.AppDestinations
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _currentDestination = MutableStateFlow<AppDestinations>(AppDestinations.JsonPlaceholder)
    val currentDestination = _currentDestination.asStateFlow()

    fun navigateTo(destination: AppDestinations) {
        _currentDestination.update { destination }
    }
}