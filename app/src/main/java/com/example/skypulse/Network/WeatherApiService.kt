import com.example.skypulse.GeocodingResponse
import com.example.skypulse.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

// 1. Weather API Interface
interface WeatherApiService {
    @GET("https://api.open-meteo.com/v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,apparent_temperature,weather_code",
        @Query("hourly") hourly: String = "temperature_2m,weather_code",
        @Query("daily") daily: String = "weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset"
    ): WeatherResponse
}

// 2. Geocoding API Interface (Count ko 10 kiya hai taaki list aaye)
interface GeocodingApiService {
    @GET("https://geocoding-api.open-meteo.com/v1/search")
    suspend fun searchLocation(
        @Query("name") name: String,
        @Query("count") count: Int = 10
    ): GeocodingResponse
}