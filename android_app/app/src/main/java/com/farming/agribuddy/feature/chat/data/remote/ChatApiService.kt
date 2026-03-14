package com.farming.agribuddy.feature.chat.data.remote

import com.farming.agribuddy.feature.chat.data.model.ChatRequest
import com.farming.agribuddy.feature.chat.data.model.ChatResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ChatApiService {
    @POST("chat")
    suspend fun chat(@Body req: ChatRequest): ChatResponse

}