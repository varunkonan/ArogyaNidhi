package com.example.arogyanidhi.domain.model

data class SearchResponse(
    val items: List<SearchItem>? = null
)

data class SearchItem(
    val title: String,
    val snippet: String,
    val link: String,
    val displayLink: String? = null
)
