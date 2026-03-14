package com.farming.agribuddy.feature.weather.domain

import com.farming.agribuddy.feature.weather.data.model.WeatherResponse

interface WeatherRepository {
    suspend fun getWeatherInfo(): WeatherResponse
}