//package com.example.thoitiet.data.model

package com.example.weatherapp.data.model

data class WeatherResponse(
    val name: String,
    val main: CurrentMain,
    val weather: List<Weather>
)

data class CurrentMain(
    val temp: Double,
    val humidity: Int
)

data class Weather(
    val description: String,
    val icon: String
)
