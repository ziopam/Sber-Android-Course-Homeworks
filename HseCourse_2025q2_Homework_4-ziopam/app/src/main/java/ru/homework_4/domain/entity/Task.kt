package ru.homework_4.domain.entity

data class Task(
    val id: Int = 0,
    val text: String,
    val isDone: Boolean = false,
    val completedAt: Long? = null
)
