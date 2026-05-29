package com.astra.app.data.remote.api

import com.astra.app.data.remote.dto.ApodDto
import com.astra.app.data.remote.dto.MarsPhotoResponseDto
import com.astra.app.data.remote.dto.NeoFeedResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface NasaApiService {

    // ─── APOD ─────────────────────────────────────────────────────────────────

    @GET("planetary/apod")
    suspend fun getApod(
        @Query("api_key") apiKey: String,
        @Query("date") date: String? = null,
    ): ApodDto

    @GET("planetary/apod")
    suspend fun getApodRange(
        @Query("api_key") apiKey: String,
        @Query("start_date") startDate: String,
        @Query("end_date") endDate: String,
    ): List<ApodDto>

    // ─── Mars Rover Photos ────────────────────────────────────────────────────

    @GET("mars-photos/api/v1/rovers/{rover}/photos")
    suspend fun getMarsPhotos(
        @Path("rover")    rover: String,
        @Query("sol")     sol: Int = 1000,
        @Query("page")    page: Int = 1,
        @Query("api_key") apiKey: String,
    ): MarsPhotoResponseDto

    @GET("mars-photos/api/v1/rovers/{rover}/photos")
    suspend fun getMarsPhotosByDate(
        @Path("rover")       rover: String,
        @Query("earth_date") earthDate: String,
        @Query("page")       page: Int = 1,
        @Query("api_key")    apiKey: String,
    ): MarsPhotoResponseDto

    // ─── Near Earth Objects ───────────────────────────────────────────────────

    @GET("neo/rest/v1/feed")
    suspend fun getNeoFeed(
        @Query("start_date") startDate: String,
        @Query("end_date")   endDate: String,
        @Query("api_key")    apiKey: String,
    ): NeoFeedResponseDto
}
