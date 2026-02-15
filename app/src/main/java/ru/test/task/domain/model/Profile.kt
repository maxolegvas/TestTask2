package ru.test.task.domain.model

import java.time.LocalDateTime

data class Profile(
    val id: String,
    val name: String,
    val avatarUrl: String?,
    val lastTimeOnline: LocalDateTime
)
