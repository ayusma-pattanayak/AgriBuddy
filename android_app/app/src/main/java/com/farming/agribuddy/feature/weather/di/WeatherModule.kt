package com.farming.agribuddy.feature.weather.di

import com.farming.agribuddy.feature.weather.data.remote.WeatherApiService
import com.farming.agribuddy.feature.weather.data.repository.WeatherRepositoryImp
import com.farming.agribuddy.feature.weather.domain.WeatherRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object WeatherModule {
    @Provides
    @Singleton
    fun provideChatRepository(
        api: WeatherApiService
    ): WeatherRepository {
        return WeatherRepositoryImp(api)
    }
}