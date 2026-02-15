package ru.test.task.domain.model

data class ChatMessage(
    val id: String,
    val isMy: Boolean,
    val text: String,
    val timestamp: Long
)
