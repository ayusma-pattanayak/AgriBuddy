package com.farming.agribuddy.feature.chat.domain

import com.farming.agribuddy.feature.chat.data.model.ChatMessage
import java.util.UUID
import javax.inject.Inject

class ChatUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(
        userId: String,
        userMessage: String,
        locale: String? = "en"
    ): ChatMessage {
        val botResponse = repository.sendMessage(userId, userMessage, locale)
        return ChatMessage(
            id = UUID.randomUUID().toString(),
            text = botResponse.reply,
            fromUser = false
        )

    }
}