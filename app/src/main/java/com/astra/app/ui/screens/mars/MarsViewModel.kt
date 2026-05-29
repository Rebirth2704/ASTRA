package com.astra.app.ui.screens.mars

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.app.data.repository.NasaRepository
import com.astra.app.domain.models.MarsPhotoModel
import com.astra.app.domain.models.MarsRover
import com.astra.app.domain.models.Result
import com.astra.app.domain.models.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarsViewModel @Inject constructor(
    private val repository: NasaRepository,
) : ViewModel() {

    private val _photosState = MutableStateFlow<UiState<List<MarsPhotoModel>>>(UiState.Loading)
    val photosState: StateFlow<UiState<List<MarsPhotoModel>>> = _photosState.asStateFlow()

    private val _selectedRover = MutableStateFlow(MarsRover.CURIOSITY)
    val selectedRover: StateFlow<MarsRover> = _selectedRover.asStateFlow()

    init {
        loadPhotos()
    }

    fun selectRover(rover: MarsRover) {
        if (_selectedRover.value == rover) return
        _selectedRover.value = rover
        loadPhotos()
    }

    fun loadPhotos() {
        viewModelScope.launch {
            _photosState.value = UiState.Loading
            _photosState.value = when (val result = repository.getMarsPhotos(_selectedRover.value.apiName)) {
                is Result.Success -> if (result.data.isEmpty()) UiState.Empty else UiState.Success(result.data)
                is Result.Error   -> UiState.Error(result.message)
            }
        }
    }

    fun toggleFavorite(photo: MarsPhotoModel) {
        viewModelScope.launch {
            // Actualiza UI inmediatamente
            val optimistic = photo.copy(isFavorite = !photo.isFavorite)
            val current = (_photosState.value as? UiState.Success)?.data ?: return@launch
            _photosState.value = UiState.Success(
                current.map { if (it.id == photo.id) optimistic else it }
            )
            // Confirma con la DB
            repository.toggleMarsPhotoFavorite(photo)
        }
    }
}
