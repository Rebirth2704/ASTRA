package com.astra.app.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.app.data.repository.NasaRepository
import com.astra.app.domain.models.ApodModel
import com.astra.app.domain.models.FavoriteItem
import com.astra.app.domain.models.FavoriteType
import com.astra.app.domain.models.MarsPhotoModel
import com.astra.app.data.repository.toFavoriteItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: NasaRepository,
) : ViewModel() {

    val favoriteApods: StateFlow<List<ApodModel>> = repository.getFavoriteApods()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteMarsPhotos: StateFlow<List<MarsPhotoModel>> = repository.getFavoriteMarsPhotos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun removeApod(apod: ApodModel) {
        viewModelScope.launch { repository.toggleApodFavorite(apod) }
    }

    fun removeMarsPhoto(photo: MarsPhotoModel) {
        viewModelScope.launch { repository.toggleMarsPhotoFavorite(photo) }
    }
}
