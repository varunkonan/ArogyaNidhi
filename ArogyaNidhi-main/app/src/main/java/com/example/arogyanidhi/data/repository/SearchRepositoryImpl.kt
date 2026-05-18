package com.example.arogyanidhi.data.repository

import com.example.arogyanidhi.data.remote.GoogleSearchApi
import com.example.arogyanidhi.domain.model.SearchItem
import com.example.arogyanidhi.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val api: GoogleSearchApi
) : SearchRepository {

    // IMPORTANT: Users must provide their own API Key and CX (Search Engine ID)
    private val API_KEY = "YOUR_GOOGLE_API_KEY"
    private val SEARCH_ENGINE_ID = "YOUR_SEARCH_ENGINE_ID"

    override suspend fun searchWeb(query: String): Flow<Result<List<SearchItem>>> = flow {
        try {
            val response = api.search(API_KEY, SEARCH_ENGINE_ID, query)
            emit(Result.success(response.items ?: emptyList()))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}
