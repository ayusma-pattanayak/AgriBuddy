package com.farming.agribuddy.feature.weather.domain

import com.farming.agribuddy.feature.weather.data.model.WeatherUiState
import javax.inject.Inject

class WeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
   suspend fun invokeWeatherDetails() : WeatherUiState {
       var weatherdata = repository.getWeatherInfo()
       //buisness logic if any

       return WeatherUiState(
           temperature = weatherdata.temperature.toString(),
           windSpeed = weatherdata.windspeed.toString(),
           humidity = weatherdata.humidity.toString(),
           rainChance = weatherdata.rainChance.toString()
       )
   }
}