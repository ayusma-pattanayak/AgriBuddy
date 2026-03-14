package com.farming.agribuddy.feature.chat.data.model

data class ChatRequest( val userId: String,
                        val message: String,
                        val locale: String? = "en")
