package com.example.weatherapp.data.model
import com.example.weatherapp.data.model.ForecastItem

//package com.example.weatherapp.data.model

data class ForecastResponse(
    val name: String,
    val main: Main,
    val list: List<ForecastItem>
)

data class ForecastMain(
    val temp: Double,
    val humidity: Int
)


