package com.kevin.weathernow

class WeatherRepository {

    private val apiService = RetrofitClient.weatherApiService

    suspend fun getWeatherForecast(city: String): List<WeatherForecast> {
        val response = apiService.getWeatherForecast(city, apiKey = "YOUR_API_KEY", units = "metric")
        return response.list.map { item ->
            WeatherForecast(
                dateTime = item.dt_txt,
                temperature = item.main.temp,
                description = item.weather.firstOrNull()?.description ?: "Unknown",
                humidity = item.main.humidity,
                iconCode = item.weather.firstOrNull()?.icon ?: "01d"
            )
        }
    }
}
