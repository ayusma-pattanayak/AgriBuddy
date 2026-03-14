package com.farming.agribuddy.feature.weather.data.remote


import com.farming.agribuddy.feature.weather.data.model.WeatherResponse
import retrofit2.http.GET

interface WeatherApiService {
    @GET("weather")
    suspend fun getWeatherInfo(): WeatherResponse
}