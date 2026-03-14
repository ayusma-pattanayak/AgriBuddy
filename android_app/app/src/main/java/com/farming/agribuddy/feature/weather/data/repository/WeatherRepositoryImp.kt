package com.farming.agribuddy.feature.weather.data.repository

import com.farming.agribuddy.feature.weather.data.model.WeatherResponse
import com.farming.agribuddy.feature.weather.data.remote.WeatherApiService
import com.farming.agribuddy.feature.weather.domain.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImp @Inject constructor(private val api: WeatherApiService) :
    WeatherRepository {
    override suspend fun getWeatherInfo(): WeatherResponse {
        return api.getWeatherInfo()
    }
}