package com.astra.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.app.data.repository.NasaRepository
import com.astra.app.domain.models.ApodModel
import com.astra.app.domain.models.Result
import com.astra.app.domain.models.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NasaRepository,
) : ViewModel() {

    private val _apodState = MutableStateFlow<UiState<ApodModel>>(UiState.Loading)
    val apodState: StateFlow<UiState<ApodModel>> = _apodState.asStateFlow()

    private val _recentApods = MutableStateFlow<UiState<List<ApodModel>>>(UiState.Loading)
    val recentApods: StateFlow<UiState<List<ApodModel>>> = _recentApods.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        loadTodayApod()
        loadRecentApods()
    }

    private fun loadTodayApod() {
        viewModelScope.launch {
            _apodState.value = UiState.Loading
            _apodState.value = when (val result = repository.getTodayApod()) {
                is Result.Success -> UiState.Success(result.data)
                is Result.Error   -> UiState.Error(result.message)
            }
        }
    }

    private fun loadRecentApods() {
        viewModelScope.launch {
            _recentApods.value = UiState.Loading
            _recentApods.value = when (val result = repository.getRecentApods(6)) {
                is Result.Success -> if (result.data.isEmpty()) UiState.Empty else UiState.Success(result.data)
                is Result.Error   -> UiState.Error(result.message)
            }
        }
    }

    fun toggleFavorite(apod: ApodModel) {
        viewModelScope.launch {
            // Actualiza UI inmediatamente antes de esperar la DB
            val optimistic = apod.copy(isFavorite = !apod.isFavorite)
            updateApodInState(optimistic)
            val recentList = (_recentApods.value as? UiState.Success)?.data
            if (recentList != null) {
                _recentApods.value = UiState.Success(
                    recentList.map { if (it.date == apod.date) optimistic else it }
                )
            }
            // Confirma con la DB
            repository.toggleApodFavorite(apod)
        }
    }

    private fun updateApodInState(apod: ApodModel) {
        if ((_apodState.value as? UiState.Success)?.data?.date == apod.date) {
            _apodState.value = UiState.Success(apod)
        }
    }
}
