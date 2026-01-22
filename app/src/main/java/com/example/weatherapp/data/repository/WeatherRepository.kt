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
}
