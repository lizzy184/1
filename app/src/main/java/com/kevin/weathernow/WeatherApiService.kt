package com.kevin.weathernow

import retrofit2.http.GET
import retrofit2.http.Query

data class WeatherResponse(
    val list: List<ForecastItem>
)

data class ForecastItem(
    val dt_txt: String,
    val main: MainData,
    val weather: List<WeatherData>
)

data class MainData(
    val temp: Double,
    val humidity: Int
)

data class WeatherData(
    val description: String,
    val icon: String
)

interface WeatherApiService {

    @GET("forecast")
    suspend fun getWeatherForecast(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}
