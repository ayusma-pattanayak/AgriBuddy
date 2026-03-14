package com.farming.agribuddy.feature.chat.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farming.agribuddy.feature.chat.data.model.ChatMessage
import com.farming.agribuddy.feature.chat.domain.ChatUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatUseCase: ChatUseCase
) : ViewModel() {

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages

    fun sendMessage(userText: String) {
        val userMsg = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = userText,
            fromUser = true
        )

        _chatMessages.value += userMsg

        viewModelScope.launch {
            val botReply = chatUseCase("user1", userText)
            _chatMessages.value += botReply
        }
    }
}
