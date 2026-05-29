package com.astra.app.data.repository

import com.astra.app.data.local.entities.FavoriteApodEntity
import com.astra.app.data.local.entities.FavoriteMarsPhotoEntity
import com.astra.app.data.remote.dto.ApodDto
import com.astra.app.data.remote.dto.MarsPhotoDto
import com.astra.app.data.remote.dto.NeoDto
import com.astra.app.domain.models.ApodModel
import com.astra.app.domain.models.AsteroidModel
import com.astra.app.domain.models.FavoriteItem
import com.astra.app.domain.models.FavoriteType
import com.astra.app.domain.models.MarsPhotoModel

fun ApodDto.toModel(isFavorite: Boolean = false) = ApodModel(
    date        = date,
    title       = title,
    explanation = explanation,
    url         = url,
    hdUrl       = hdUrl,
    mediaType   = mediaType,
    copyright   = copyright,
    isFavorite  = isFavorite,
)

fun ApodModel.toEntity() = FavoriteApodEntity(
    date        = date,
    title       = title,
    explanation = explanation,
    url         = url,
    hdUrl       = hdUrl,
    mediaType   = mediaType,
    copyright   = copyright,
)

fun FavoriteApodEntity.toModel() = ApodModel(
    date        = date,
    title       = title,
    explanation = explanation,
    url         = url,
    hdUrl       = hdUrl,
    mediaType   = mediaType,
    copyright   = copyright,
    isFavorite  = true,
)

fun MarsPhotoDto.toModel(isFavorite: Boolean = false) = MarsPhotoModel(
    id             = id,
    sol            = sol,
    imageUrl       = imgSrc,
    earthDate      = earthDate,
    rover          = rover.name,
    camera         = camera.name,
    cameraFullName = camera.fullName,
    isFavorite     = isFavorite,
)

fun MarsPhotoModel.toEntity() = FavoriteMarsPhotoEntity(
    id             = id,
    sol            = sol,
    imageUrl       = imageUrl,
    earthDate      = earthDate,
    rover          = rover,
    camera         = camera,
    cameraFullName = cameraFullName,
)

fun FavoriteMarsPhotoEntity.toModel() = MarsPhotoModel(
    id             = id,
    sol            = sol,
    imageUrl       = imageUrl,
    earthDate      = earthDate,
    rover          = rover,
    camera         = camera,
    cameraFullName = cameraFullName,
    isFavorite     = true,
)

fun NeoDto.toModel(): AsteroidModel {
    val approach = closeApproachData.firstOrNull()
    return AsteroidModel(
        id                       = id,
        name                     = name.removePrefix("(").removeSuffix(")").trim(),
        absoluteMagnitude        = absoluteMagnitude,
        estimatedDiameterMinKm   = estimatedDiameter.kilometers.min,
        estimatedDiameterMaxKm   = estimatedDiameter.kilometers.max,
        isPotentiallyHazardous   = isPotentiallyHazardous,
        closeApproachDate        = approach?.closeApproachDate ?: "N/A",
        relativeVelocityKmH      = approach?.relativeVelocity?.kilometersPerHour?.toDoubleOrNull() ?: 0.0,
        missDistanceKm           = approach?.missDistance?.kilometers?.toDoubleOrNull() ?: 0.0,
        orbitingBody             = approach?.orbitingBody ?: "N/A",
    )
}

fun ApodModel.toFavoriteItem() = FavoriteItem(
    id       = date,
    type     = FavoriteType.APOD,
    imageUrl = hdUrl ?: url,
    title    = title,
    subtitle = "Astronomy Picture",
    date     = date,
)

fun MarsPhotoModel.toFavoriteItem() = FavoriteItem(
    id       = id.toString(),
    type     = FavoriteType.MARS,
    imageUrl = imageUrl,
    title    = "$rover — $camera",
    subtitle = "Mars Rover Photo",
    date     = earthDate,
)
