package com.astra.app.di

import android.content.Context
import androidx.room.Room
import com.astra.app.BuildConfig
import com.astra.app.data.local.AstraDatabase
import com.astra.app.data.local.dao.ApodDao
import com.astra.app.data.local.dao.MarsPhotoDao
import com.astra.app.data.remote.api.NasaApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
                    else HttpLoggingInterceptor.Level.NONE
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BuildConfig.NASA_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideNasaApiService(retrofit: Retrofit): NasaApiService {
        return retrofit.create(NasaApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideAstraDatabase(@ApplicationContext context: Context): AstraDatabase {
        return Room.databaseBuilder(
            context,
            AstraDatabase::class.java,
            "astra_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideApodDao(db: AstraDatabase): ApodDao = db.apodDao()

    @Provides
    @Singleton
    fun provideMarsPhotoDao(db: AstraDatabase): MarsPhotoDao = db.marsPhotoDao()
}
