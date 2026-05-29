package com.astra.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_apods")
data class FavoriteApodEntity(
    @PrimaryKey val date: String,
    val title: String,
    val explanation: String,
    val url: String,
    val hdUrl: String?,
    val mediaType: String,
    val copyright: String?,
    val savedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "favorite_mars_photos")
data class FavoriteMarsPhotoEntity(
    @PrimaryKey val id: Int,
    val sol: Int,
    val imageUrl: String,
    val earthDate: String,
    val rover: String,
    val camera: String,
    val cameraFullName: String,
    val savedAt: Long = System.currentTimeMillis(),
)
