package com.example.arogyanidhi.di

import com.example.arogyanidhi.data.remote.GoogleSearchApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideGoogleSearchApi(): GoogleSearchApi {
        return Retrofit.Builder()
            .baseUrl(GoogleSearchApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GoogleSearchApi::class.java)
    }
}
