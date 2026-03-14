package com.farming.agribuddy.feature.chat.di

import com.farming.agribuddy.feature.chat.data.remote.ChatApiService
import com.farming.agribuddy.feature.chat.data.repository.ChatRepositoryImp
import com.farming.agribuddy.feature.chat.domain.ChatRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ChatModule {
    @Provides
    @Singleton
    fun provideChatRepository(
        api: ChatApiService
    ): ChatRepository {
        return ChatRepositoryImp(api)
    }
}