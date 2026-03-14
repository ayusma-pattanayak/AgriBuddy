package com.farming.agribuddy.feature.soildetection.domain

import com.farming.agribuddy.feature.soildetection.data.model.SoilDetectionResponseDto
import okhttp3.MultipartBody

interface SoilRepository {
    suspend fun analyzeSoil(image: MultipartBody.Part, text: String): SoilDetectionResponseDto
}