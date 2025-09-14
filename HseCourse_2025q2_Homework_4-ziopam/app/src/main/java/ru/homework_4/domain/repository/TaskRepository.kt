package ru.homework_4.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.homework_4.domain.entity.Task

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    suspend fun addTask(text: String)
    suspend fun completeTask(taskId: Int)
    suspend fun incompleteTask(taskId: Int)
    suspend fun deleteTask(taskId: Int)
}
