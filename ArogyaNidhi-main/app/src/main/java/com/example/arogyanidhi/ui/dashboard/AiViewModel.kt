package com.example.arogyanidhi.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arogyanidhi.domain.model.SearchItem
import com.example.arogyanidhi.domain.repository.SearchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class VoiceResult(
    val query: String,
    val response: String
)

@HiltViewModel
class AiViewModel @Inject constructor(
    private val searchRepository: SearchRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<SearchItem>>(emptyList())
    val searchResults: StateFlow<List<SearchItem>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _voiceResult = MutableStateFlow<VoiceResult?>(null)
    val voiceResult: StateFlow<VoiceResult?> = _voiceResult.asStateFlow()

    fun performSearch(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            searchRepository.searchWeb(query).collect { result ->
                _isLoading.value = false
                result.onSuccess {
                    _searchResults.value = it
                    if (it.isEmpty()) _searchResults.value = getLocalFallback(query)
                }.onFailure {
                    _searchResults.value = getLocalFallback(query)
                }
            }
        }
    }

    fun processVoiceQuery(query: String) {
        val response = when {
            query.lowercase().contains("water") -> "Drinking water helps maintain the balance of body fluids, energizes muscles, and keeps skin looking good. Aim for 8 glasses a day."
            query.lowercase().contains("fever") -> "Fever is your body's way of fighting infections. Rest, stay hydrated, and consult a doctor if it exceeds 103°F (39.4°C)."
            query.lowercase().contains("headache") -> "For mild headaches, rest in a dark room, stay hydrated, and try simple relaxation techniques. See a doctor if it's sudden and severe."
            query.lowercase().contains("diabetes") -> "Diabetes affects how your body uses blood sugar. Management involves a healthy diet, exercise, and regular monitoring."
            else -> "That's an interesting question about health. I recommend checking our health articles for more detailed information on $query."
        }
        _voiceResult.value = VoiceResult(query, response)
    }

    fun getSymptomSuggestions(symptoms: String): String {
        val s = symptoms.lowercase()
        return when {
            s.contains("fever") && s.contains("headache") -> "You might be experiencing common viral symptoms. Ensure complete rest and monitor your temperature."
            s.contains("cold") || s.contains("cough") -> "Focus on warm fluids, steam inhalation, and throat lozenges. If symptoms persist, check for allergies or infections."
            s.contains("stomach") || s.contains("pain") -> "Avoid spicy food. Stay hydrated. If the pain is sharp or persistent, medical attention is required."
            else -> "Based on your symptoms, we suggest staying hydrated and resting. Please monitor your condition closely."
        }
    }

    private fun getLocalFallback(query: String): List<SearchItem> {
        return listOf(
            SearchItem(
                "Health Insights for $query",
                "General information suggests maintaining a healthy lifestyle. For specific advice on $query, please consult with a healthcare professional.",
                "https://www.healthline.com",
                "healthline.com"
            )
        )
    }

    fun clearVoiceResult() {
        _voiceResult.value = null
    }

    fun clearResults() {
        _searchResults.value = emptyList()
        _error.value = null
    }
}
