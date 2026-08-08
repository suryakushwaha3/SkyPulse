package com.example.skypulse

import com.example.skypulse.Network.LocationResponse
import com.example.skypulse.Network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository {
    private val weatherApi = RetrofitClient.weatherApi
    private val geoApi = RetrofitClient.geocodingApi

    // Sirf India ke location suggestions filter karke dene ke liye
    suspend fun searchLocations(query: String): LocationResponse {
        return withContext(Dispatchers.IO) {
            val response = geoApi.searchLocation(name = query, count = 10)
            val indiaOnlyResults = response.results?.filter {
                it.country.equals("India", ignoreCase = true)
            } ?: emptyList()

            LocationResponse(results = indiaOnlyResults)
        }
    }

    // City name se weather fetch karne ke liye (India priority)
    suspend fun fetchWeatherByCity(cityName: String): WeatherResponse {
        return withContext(Dispatchers.IO) {
            val geoResponse = geoApi.searchLocation(name = cityName, count = 5)
            val location = geoResponse.results?.firstOrNull {
                it.country.equals("India", ignoreCase = true)
            } ?: geoResponse.results?.firstOrNull()
            ?: throw Exception("Location not found in India: $cityName")

            weatherApi.getWeather(
                lat = location.latitude,
                lon = location.longitude
            )
        }
    }
}