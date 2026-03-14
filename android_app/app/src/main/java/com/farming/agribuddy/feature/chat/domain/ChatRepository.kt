package com.farming.agribuddy.feature.chat.domain

import com.farming.agribuddy.feature.chat.data.model.ChatResponse

interface ChatRepository {
    suspend fun sendMessage(
        userId: String,
        message: String,
        locale: String? = "en"
    ): ChatResponse

}