package com.example.weatherapp.ui.weather

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.CityWeatherItem
import com.example.weatherapp.data.model.ForecastItem
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.repository.WeatherRepository
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    /* ================= HOME SCREEN ================= */

    // Thời tiết hiện tại
    private val _weatherState = MutableStateFlow<WeatherResponse?>(null)
    val weatherState: StateFlow<WeatherResponse?> = _weatherState

    // Dự báo 24h
    private val _forecastState = MutableStateFlow<List<ForecastItem>>(emptyList())
    val forecastState: StateFlow<List<ForecastItem>> = _forecastState


    /* ================= DRAWER ================= */

    // Danh sách thành phố đã xem
    private val _cityWeatherList =
        MutableStateFlow<List<CityWeatherItem>>(emptyList())
    val cityWeatherList: StateFlow<List<CityWeatherItem>> = _cityWeatherList


    /* ================= LOCATION ================= */

    fun fetchWeatherByLocation(context: Context) {
        val fusedLocationClient =
            LocationServices.getFusedLocationProviderClient(context)

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            location?.let {
                viewModelScope.launch {
                    try {
                        val weather = repository.getWeatherByLocation(
                            lat = it.latitude,
                            lon = it.longitude
                        )

                        val forecast = repository.getForecastByLocation(
                            lat = it.latitude,
                            lon = it.longitude
                        )

                        _weatherState.value = weather
                        _forecastState.value = forecast.take(8)

                        addOrUpdateCity(
                            CityWeatherItem(
                                city = weather.name,
                                temp = weather.main.temp,
                                description = weather.weather[0].description
                            )
                        )

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
        }
    }


    /* ================= SEARCH BY CITY ================= */

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            try {
                val weather = repository.getWeather(city)
                val forecast = repository.getForecast(city)

                _weatherState.value = weather
                _forecastState.value = forecast.take(8)

                addOrUpdateCity(
                    CityWeatherItem(
                        city = weather.name,
                        temp = weather.main.temp,
                        description = weather.weather[0].description
                    )
                )

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    /* ================= DRAWER HELPER ================= */

    private fun addOrUpdateCity(city: CityWeatherItem) {
        val list = _cityWeatherList.value.toMutableList()
        val index = list.indexOfFirst {
            it.city.equals(city.city, ignoreCase = true)
        }

        if (index >= 0) {
            list[index] = city
        } else {
            list.add(0, city)
        }

        _cityWeatherList.value = list
    }
}
