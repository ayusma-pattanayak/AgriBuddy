package com.farming.agribuddy.feature.soildetection.data.repository

import com.farming.agribuddy.feature.soildetection.data.model.SoilDetectionResponseDto
import com.farming.agribuddy.feature.soildetection.data.remote.SoilDetectionApiService
import com.farming.agribuddy.feature.soildetection.domain.SoilRepository
import okhttp3.MultipartBody
import javax.inject.Inject

class SoilRepositoryImpl @Inject constructor(var soilDetectionApiService : SoilDetectionApiService) : SoilRepository {
    override suspend fun analyzeSoil(image: MultipartBody.Part, text: String): SoilDetectionResponseDto {
        return soilDetectionApiService.analyzeSoil(image)
    }
}