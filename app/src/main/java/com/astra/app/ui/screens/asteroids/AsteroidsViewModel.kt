package com.astra.app.ui.screens.asteroids

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.app.data.repository.NasaRepository
import com.astra.app.domain.models.AsteroidModel
import com.astra.app.domain.models.Result
import com.astra.app.domain.models.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AsteroidsViewModel @Inject constructor(
    private val repository: NasaRepository,
) : ViewModel() {

    private val _asteroidsState = MutableStateFlow<UiState<List<AsteroidModel>>>(UiState.Loading)
    val asteroidsState: StateFlow<UiState<List<AsteroidModel>>> = _asteroidsState.asStateFlow()

    init { load() }

    fun load() {
        viewModelScope.launch {
            _asteroidsState.value = UiState.Loading
            _asteroidsState.value = when (val result = repository.getNearEarthObjects()) {
                is Result.Success -> if (result.data.isEmpty()) UiState.Empty else UiState.Success(result.data)
                is Result.Error   -> UiState.Error(result.message)
            }
        }
    }
}
