package com.farming.agribuddy.feature.soildetection.domain

import javax.inject.Inject
import com.farming.agribuddy.feature.soildetection.data.model.SoilDetectionResponseDto
import okhttp3.MultipartBody

class SoilDetectionUseCase @Inject constructor(private val repository: SoilRepository) {
    suspend fun analyzeSoil(multipart: MultipartBody.Part, soildescription: String) : SoilDetectionResponseDto {
        return  repository.analyzeSoil(multipart, soildescription)
    }
}