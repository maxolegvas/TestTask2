package ru.test.task.domain.repository

import ru.test.task.domain.model.ChatMessage
import ru.test.task.domain.model.Profile

interface ChatMessageRepository {
    suspend fun getProfile(): Profile
    suspend fun getMessages(): List<ChatMessage>
}
