package com.farming.agribuddy.feature.chat.data.repository

import com.farming.agribuddy.feature.chat.data.model.ChatRequest
import com.farming.agribuddy.feature.chat.data.model.ChatResponse
import com.farming.agribuddy.feature.chat.data.remote.ChatApiService
import com.farming.agribuddy.feature.chat.domain.ChatRepository
import javax.inject.Inject

class ChatRepositoryImp @Inject constructor(
    private val api: ChatApiService
) : ChatRepository {

    override suspend fun sendMessage(
        userId: String,
        message: String,
        locale: String?
    ): ChatResponse {
        return api.chat(ChatRequest(userId, message, locale))
    }
}