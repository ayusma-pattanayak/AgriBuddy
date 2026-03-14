package com.farming.agribuddy.feature.soildetection.di

import com.farming.agribuddy.feature.soildetection.data.remote.SoilDetectionApiService
import com.farming.agribuddy.feature.soildetection.data.repository.SoilRepositoryImpl
import com.farming.agribuddy.feature.soildetection.domain.SoilRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SoilModule {
    @Provides
    @Singleton
    fun provideSoilRepository(apiService: SoilDetectionApiService): SoilRepository {
        return SoilRepositoryImpl(apiService)
    }
}