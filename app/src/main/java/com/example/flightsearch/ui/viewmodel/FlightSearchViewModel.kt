package com.example.flightsearch.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flightsearch.data.Favorite
import com.example.flightsearch.data.FlightSearchRepository
import com.example.flightsearch.data.datastore.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FlightSearchViewModel(
    private val repository: FlightSearchRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FlightSearchUiState())
    val uiState: StateFlow<FlightSearchUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.populateDatabaseIfEmpty()
            preferencesRepository.lastSearchQuery.collect { savedQuery ->
                _uiState.value = _uiState.value.copy(searchQuery = savedQuery)
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        viewModelScope.launch {
            preferencesRepository.saveLastSearchQuery(query)
        }
    }

    fun addFavorite(departureCode: String, destinationCode: String) {
        viewModelScope.launch {
            repository.addFavorite(departureCode, destinationCode)
        }
    }

    fun removeFavorite(favorite: Favorite) {
        viewModelScope.launch {
            repository.removeFavorite(favorite)
        }
    }
}

data class FlightSearchUiState(
    val searchQuery: String = ""
)