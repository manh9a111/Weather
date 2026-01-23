package com.example.weatherapp.data.repository

import com.example.weatherapp.data.model.ForecastItem
import com.example.weatherapp.data.model.ForecastResponse
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance

class WeatherRepository {

    private val api = RetrofitInstance.api
    private val apiKey = "f7dbba20ef83f4e20d09aeb40dd42a66"

    suspend fun getWeather(city: String): WeatherResponse {
        return api.getCurrentWeather(
            city = city,
            apiKey = apiKey
        )
    }

    suspend fun getForecast(city: String): List<ForecastItem> {
        return api.getForecast(
            city = city,
            apiKey = apiKey
        ).list
    }
    suspend fun getWeatherByLocation(
        lat: Double,
        lon: Double
    ): WeatherResponse {
        return api.getCurrentWeatherByLocation(
            lat = lat,
            lon = lon,
            apiKey = apiKey
        )
    }
    suspend fun getForecastByLocation(
        lat: Double,
        lon: Double
    ): List<ForecastItem> {
        return api.getForecastByLocation(
            lat = lat,
            lon = lon,
            apiKey = apiKey
        ).list
    }


}
