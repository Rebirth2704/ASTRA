package com.astra.app.data.remote.dto

import com.google.gson.annotations.SerializedName

// ─── APOD ─────────────────────────────────────────────────────────────────────

data class ApodDto(
    @SerializedName("date")        val date: String,
    @SerializedName("title")       val title: String,
    @SerializedName("explanation") val explanation: String,
    @SerializedName("url")         val url: String,
    @SerializedName("hdurl")       val hdUrl: String?,
    @SerializedName("media_type")  val mediaType: String,
    @SerializedName("copyright")   val copyright: String?,
)

// ─── Mars Rover Photos ────────────────────────────────────────────────────────

data class MarsPhotoResponseDto(
    @SerializedName("photos") val photos: List<MarsPhotoDto>,
)

data class MarsPhotoDto(
    @SerializedName("id")         val id: Int,
    @SerializedName("sol")        val sol: Int,
    @SerializedName("img_src")    val imgSrc: String,
    @SerializedName("earth_date") val earthDate: String,
    @SerializedName("rover")      val rover: RoverDto,
    @SerializedName("camera")     val camera: CameraDto,
)

data class RoverDto(
    @SerializedName("name")   val name: String,
    @SerializedName("status") val status: String,
)

data class CameraDto(
    @SerializedName("name")      val name: String,
    @SerializedName("full_name") val fullName: String,
)

// ─── Near Earth Objects ───────────────────────────────────────────────────────

data class NeoFeedResponseDto(
    @SerializedName("near_earth_objects") val nearEarthObjects: Map<String, List<NeoDto>>,
    @SerializedName("element_count")      val elementCount: Int,
)

data class NeoDto(
    @SerializedName("id")                                    val id: String,
    @SerializedName("name")                                  val name: String,
    @SerializedName("absolute_magnitude_h")                  val absoluteMagnitude: Double,
    @SerializedName("estimated_diameter")                    val estimatedDiameter: EstimatedDiameterDto,
    @SerializedName("is_potentially_hazardous_asteroid")     val isPotentiallyHazardous: Boolean,
    @SerializedName("close_approach_data")                   val closeApproachData: List<CloseApproachDto>,
)

data class EstimatedDiameterDto(
    @SerializedName("kilometers") val kilometers: DiameterRangeDto,
)

data class DiameterRangeDto(
    @SerializedName("estimated_diameter_min") val min: Double,
    @SerializedName("estimated_diameter_max") val max: Double,
)

data class CloseApproachDto(
    @SerializedName("close_approach_date")       val closeApproachDate: String,
    @SerializedName("relative_velocity")         val relativeVelocity: VelocityDto,
    @SerializedName("miss_distance")             val missDistance: MissDistanceDto,
    @SerializedName("orbiting_body")             val orbitingBody: String,
)

data class VelocityDto(
    @SerializedName("kilometers_per_hour") val kilometersPerHour: String,
)

data class MissDistanceDto(
    @SerializedName("kilometers") val kilometers: String,
)
