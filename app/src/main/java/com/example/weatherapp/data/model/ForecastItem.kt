package com.example.weatherapp.data.model

data class ForecastItem(
    val dt: Long,
    val main: Main,
    val weather: List<Weather>,
    val dt_txt: String
)
data class Main(
    val temp: Double,
    val humidity: Int
)