package com.kevin.weathernow

data class WeatherForecast(
    val dateTime: String,
    val temperature: Double,
    val description: String,
    val humidity: Int,
    val iconCode: String
)
