package ru.test.task.data

import kotlinx.coroutines.delay

import ru.test.task.domain.model.ChatMessage
import ru.test.task.domain.model.Profile
import ru.test.task.domain.repository.ChatMessageRepository

import java.io.IOException
import java.time.LocalDateTime
import java.util.UUID

import kotlin.random.Random

class ChatRepository(
    private val minDelay: Long = 200,
    private val maxDelay: Long = 3000,
    private val errorProbability: Int = 10
) : ChatMessageRepository {

    private val random = Random(System.currentTimeMillis())

    private val myMessages = listOf(
        "Привет!",
        "Как дела?",
        "Что делаешь?",
        "Пойдем гулять?",
        "Я сегодня занят",
        "Ок",
        "Спокойной ночи",
        "Доброе утро",
        "Спасибо!",
        "Отлично!",
        "Пока",
        "Увидимся позже",
        "Интересно",
        "Согласен",
        "Не понял"
    )

    private val theirMessages = listOf(
        "Здравствуй",
        "Нормально, у тебя?",
        "Работаю",
        "Давай завтра",
        "Я тоже",
        "Хорошо",
        "Привет",
        "Как сам?",
        "Не за что",
        "Супер",
        "До встречи",
        "Пока",
        "Согласна",
        "Объясни подробнее",
        "Отлично"
    )

    private val fakeProfile = Profile(
        id = "user_123",
        name = "John Doe",
        avatarUrl = "https://example.com/avatars/john.jpg",
        lastTimeOnline = LocalDateTime.now().minusSeconds(random.nextLong(0, 7 * 24 * 60 * 60))
    )

    private suspend fun simulateNetwork() {
        val delayTime = random.nextLong(minDelay, maxDelay + 1)
        delay(delayTime)
        if (random.nextInt(100) < errorProbability) {
            throw IOException("Simulated network error (probability $errorProbability%)")
        }
    }

    override suspend fun getProfile(): Profile {
        simulateNetwork()
        return fakeProfile
    }

    override suspend fun getMessages(): List<ChatMessage> {
        simulateNetwork()

        val count = random.nextInt(0, 16) // от 0 до 15 включительно
        val messages = mutableListOf<ChatMessage>()
        val now = System.currentTimeMillis()

        for (i in 0 until count) {
            val isMy = random.nextBoolean()
            val text = if (isMy) myMessages.random(random) else theirMessages.random(random)
            val timestamp = now - random.nextLong(0, 7 * 24 * 60 * 60 * 1000) // до 7 дней назад
            messages.add(ChatMessage(UUID.randomUUID().toString(), isMy, text, timestamp))
        }

        return messages.sortedByDescending { it.timestamp } // сортируем от новых к старым
    }
}
