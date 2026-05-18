package com.example.arogyanidhi.data.remote

import com.example.arogyanidhi.domain.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GoogleSearchApi {
    @GET("customsearch/v1")
    suspend fun search(
        @Query("key") apiKey: String,
        @Query("cx") searchEngineId: String,
        @Query("q") query: String
    ): SearchResponse

    companion object {
        const val BASE_URL = "https://www.googleapis.com/"
    }
}
