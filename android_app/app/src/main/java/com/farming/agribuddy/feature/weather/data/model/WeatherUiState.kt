package com.farming.agribuddy.feature.weather.data.model

data class WeatherUiState(
    val temperature: String = "--",
    val windSpeed: String = "--",
    val humidity: String = "--",
    val rainChance: String = "--",
    val description: String = "N/A"
)
