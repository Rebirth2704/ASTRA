package com.astra.app.domain.models

// ─── APOD ─────────────────────────────────────────────────────────────────────

data class ApodModel(
    val date: String,
    val title: String,
    val explanation: String,
    val url: String,
    val hdUrl: String?,
    val mediaType: String,
    val copyright: String?,
    val isFavorite: Boolean = false,
)

// ─── Mars Rover ───────────────────────────────────────────────────────────────

data class MarsPhotoModel(
    val id: Int,
    val sol: Int,
    val imageUrl: String,
    val earthDate: String,
    val rover: String,
    val camera: String,
    val cameraFullName: String,
    val isFavorite: Boolean = false,
)

enum class MarsRover(val displayName: String, val apiName: String) {
    CURIOSITY("Curiosity", "curiosity"),
    PERSEVERANCE("Perseverance", "perseverance"),
    OPPORTUNITY("Opportunity", "opportunity"),
}

// ─── Near Earth Objects ───────────────────────────────────────────────────────

data class AsteroidModel(
    val id: String,
    val name: String,
    val absoluteMagnitude: Double,
    val estimatedDiameterMinKm: Double,
    val estimatedDiameterMaxKm: Double,
    val isPotentiallyHazardous: Boolean,
    val closeApproachDate: String,
    val relativeVelocityKmH: Double,
    val missDistanceKm: Double,
    val orbitingBody: String,
)

// ─── Favorites ────────────────────────────────────────────────────────────────

data class FavoriteItem(
    val id: String,
    val type: FavoriteType,
    val imageUrl: String,
    val title: String,
    val subtitle: String,
    val date: String,
)

enum class FavoriteType { APOD, MARS }
