package com.farming.agribuddy.feature.soildetection.data.remote

import com.farming.agribuddy.feature.soildetection.data.model.SoilDetectionResponseDto
import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface SoilDetectionApiService {
    @Multipart
    @POST("soil-detect")
    suspend fun analyzeSoil(
        @Part file: MultipartBody.Part
    ): SoilDetectionResponseDto
}