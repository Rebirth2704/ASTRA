package com.astra.app.data.repository

import com.astra.app.data.local.dao.ApodDao
import com.astra.app.data.local.dao.MarsPhotoDao
import com.astra.app.data.remote.api.NasaApiService
import com.astra.app.domain.models.ApodModel
import com.astra.app.domain.models.AsteroidModel
import com.astra.app.domain.models.FavoriteItem
import com.astra.app.domain.models.MarsPhotoModel
import com.astra.app.domain.models.Result
import com.astra.app.domain.models.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NasaRepository @Inject constructor(
    private val api: NasaApiService,
    private val apodDao: ApodDao,
    private val marsPhotoDao: MarsPhotoDao,
) {
    private val apiKey = "VtmII81iBgdkeghVvznxoJbqbl8LTdkHsqvF30iu"

    suspend fun getTodayApod(): Result<ApodModel> = safeApiCall {
        val dto = api.getApod(apiKey)
        val isFav = apodDao.isFavorite(dto.date)
        dto.toModel(isFav)
    }

    suspend fun getApodForDate(date: String): Result<ApodModel> = safeApiCall {
        val dto = api.getApod(apiKey, date)
        val isFav = apodDao.isFavorite(dto.date)
        dto.toModel(isFav)
    }

    suspend fun getRecentApods(days: Int = 7): Result<List<ApodModel>> = safeApiCall {
        val today = LocalDate.now()
        val startDate = today.minusDays(days.toLong()).toString()
        val dtos = api.getApodRange(apiKey, startDate, today.toString())
        dtos.map { dto ->
            val isFav = apodDao.isFavorite(dto.date)
            dto.toModel(isFav)
        }.reversed()
    }

    suspend fun toggleApodFavorite(apod: ApodModel): Boolean {
        return if (apodDao.isFavorite(apod.date)) {
            apodDao.deleteFavoriteByDate(apod.date)
            false
        } else {
            apodDao.insertFavoriteApod(apod.toEntity())
            true
        }
    }

    fun getFavoriteApods(): Flow<List<ApodModel>> =
        apodDao.getAllFavoriteApods().map { list -> list.map { it.toModel() } }

    suspend fun getMarsPhotos(rover: String, page: Int = 1): Result<List<MarsPhotoModel>> = safeApiCall {
        val response = if (rover.lowercase() == "opportunity") {
            api.getMarsPhotosByDate(rover, earthDate = "2018-06-10", page = page, apiKey = apiKey)
        } else {
            val sol = when (rover.lowercase()) {
                "curiosity"    -> 1000
                "perseverance" -> 100
                else           -> 1000
            }
            api.getMarsPhotos(rover, sol = sol, page = page, apiKey = apiKey)
        }
        response.photos.map { dto ->
            val isFav = marsPhotoDao.isFavorite(dto.id)
            dto.toModel(isFav)
        }
    }

    suspend fun toggleMarsPhotoFavorite(photo: MarsPhotoModel): Boolean {
        return if (marsPhotoDao.isFavorite(photo.id)) {
            marsPhotoDao.deleteFavoriteById(photo.id)
            false
        } else {
            marsPhotoDao.insertFavorite(photo.toEntity())
            true
        }
    }

    fun getFavoriteMarsPhotos(): Flow<List<MarsPhotoModel>> =
        marsPhotoDao.getAllFavoriteMarsPhotos().map { list -> list.map { it.toModel() } }

    fun getAllFavorites(): Flow<List<FavoriteItem>> =
        getFavoriteApods().map { apods ->
            apods.map { it.toFavoriteItem() }
        }

    suspend fun getNearEarthObjects(): Result<List<AsteroidModel>> = safeApiCall {
        val today = LocalDate.now()
        val endDate = today.toString()
        val startDate = today.minusDays(7).toString()
        val response = api.getNeoFeed(startDate, endDate, apiKey)
        response.nearEarthObjects.values.flatten().map { it.toModel() }
            .sortedByDescending { it.isPotentiallyHazardous }
    }
}