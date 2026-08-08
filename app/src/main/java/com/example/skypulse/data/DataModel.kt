//package com.example.skypulse
//
//import com.google.gson.annotations.SerializedName
//
//data class WeatherResponse(
//    val latitude: Double,
//    val longitude: Double,
//    val timezone: String,
//    val current: CurrentWeather?,
//    val hourly: HourlyData?,
//    val daily: DailyData
//)
//
//data class CurrentWeather(
//    val time: String,
//    val interval: Int,
//    val temperature_2m: Double,
//    val apparent_temperature: Double,
//    val weather_code: Int
//)
//
//data class HourlyData(
//    val time: List<String>,
//    val temperature_2m: List<Double>,
//    val weather_code: List<Int>
//)
//
//data class DailyData(
//    val time: List<String>,
//    val weather_code: List<Int>,
//    val temperature_2m_max: List<Double>,
//    val temperature_2m_min: List<Double>,
//    val sunrise: List<String>,
//    val sunset: List<String>
//)

package com.example.skypulse

import retrofit2.http.GET
import retrofit2.http.Query

// Weather Data Models
data class WeatherResponse(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeather?,
    val hourly: HourlyData?,
    val daily: DailyData
)

data class CurrentWeather(
    val time: String,
    val interval: Int,
    val temperature_2m: Double,
    val apparent_temperature: Double,
    val weather_code: Int
)

data class HourlyData(
    val time: List<String>,
    val temperature_2m: List<Double>,
    val weather_code: List<Int>
)

data class DailyData(
    val time: List<String>,
    val weather_code: List<Int>,
    val temperature_2m_max: List<Double>,
    val temperature_2m_min: List<Double>,
    val sunrise: List<String>,
    val sunset: List<String>
)

// Geocoding Models
data class GeocodingResponse(
    val results: List<LocationResult>?
)

data class LocationResult(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String?,
    val admin1: String?
)