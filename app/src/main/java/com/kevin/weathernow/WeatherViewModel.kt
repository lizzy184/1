package com.kevin.weathernow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _weatherData = MutableLiveData<List<WeatherForecast>>()
    val weatherData: LiveData<List<WeatherForecast>> = _weatherData

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    fun fetchWeather(city: String) {
        _isLoading.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            try {
                val result = repository.getWeatherForecast(city)
                _weatherData.value = result
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load weather: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
