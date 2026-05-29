package com.astra.app.data.local.dao

import androidx.room.*
import com.astra.app.data.local.entities.FavoriteApodEntity
import com.astra.app.data.local.entities.FavoriteMarsPhotoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ApodDao {
    @Query("SELECT * FROM favorite_apods ORDER BY savedAt DESC")
    fun getAllFavoriteApods(): Flow<List<FavoriteApodEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteApod(apod: FavoriteApodEntity)

    @Delete
    suspend fun deleteFavoriteApod(apod: FavoriteApodEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_apods WHERE date = :date)")
    suspend fun isFavorite(date: String): Boolean

    @Query("DELETE FROM favorite_apods WHERE date = :date")
    suspend fun deleteFavoriteByDate(date: String)
}

@Dao
interface MarsPhotoDao {
    @Query("SELECT * FROM favorite_mars_photos ORDER BY savedAt DESC")
    fun getAllFavoriteMarsPhotos(): Flow<List<FavoriteMarsPhotoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(photo: FavoriteMarsPhotoEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_mars_photos WHERE id = :id)")
    suspend fun isFavorite(id: Int): Boolean

    @Query("DELETE FROM favorite_mars_photos WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int)
}
