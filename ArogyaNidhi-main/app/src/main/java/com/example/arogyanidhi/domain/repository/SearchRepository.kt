package com.example.arogyanidhi.domain.repository

import com.example.arogyanidhi.domain.model.SearchItem
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    suspend fun searchWeb(query: String): Flow<Result<List<SearchItem>>>
}
