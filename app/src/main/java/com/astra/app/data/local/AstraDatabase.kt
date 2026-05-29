package com.astra.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.astra.app.data.local.dao.ApodDao
import com.astra.app.data.local.dao.MarsPhotoDao
import com.astra.app.data.local.entities.FavoriteApodEntity
import com.astra.app.data.local.entities.FavoriteMarsPhotoEntity

@Database(
    entities = [FavoriteApodEntity::class, FavoriteMarsPhotoEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AstraDatabase : RoomDatabase() {
    abstract fun apodDao(): ApodDao
    abstract fun marsPhotoDao(): MarsPhotoDao
}
