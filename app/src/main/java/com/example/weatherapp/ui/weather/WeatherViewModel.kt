package com.example.weatherapp.ui.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.ForecastItem
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _weatherState = MutableStateFlow<WeatherResponse?>(null)
    val weatherState: StateFlow<WeatherResponse?> = _weatherState

    private val _forecastState = MutableStateFlow<List<ForecastItem>>(emptyList())
    val forecastState: StateFlow<List<ForecastItem>> = _forecastState

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            try {
                _weatherState.value = repository.getWeather(city)
            } catch (e: Exception) {
                _weatherState.value = null
            }
        }
    }

    fun fetchForecast(city: String) {
        viewModelScope.launch {
            try {
                _forecastState.value = repository
                    .getForecast(city)
                    .take(8) // ~ 24 giờ
            } catch (e: Exception) {
                _forecastState.value = emptyList()
            }
        }
    }
}
