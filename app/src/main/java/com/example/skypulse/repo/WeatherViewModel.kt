package com.example.skypulse

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skypulse.Network.LocationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val data: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    var isDarkMode by mutableStateOf(true)
        private set

    var searchSuggestions by mutableStateOf<List<LocationResult>>(emptyList())
        private set

    fun toggleDarkMode(bool: Boolean) {
        isDarkMode = !isDarkMode
    }

    fun searchWeather(cityName: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            try {
                val response = repository.fetchWeatherByCity(cityName)
                _uiState.value = WeatherUiState.Success(response)
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error(e.localizedMessage ?: "Something went wrong")
            }
        }
    }

    fun fetchLocationSuggestions(query: String) {
        viewModelScope.launch {
            try {
                val response = repository.searchLocations(query)
                searchSuggestions = response.results ?: emptyList()
            } catch (e: Exception) {
                searchSuggestions = emptyList()
            }
        }
    }
}