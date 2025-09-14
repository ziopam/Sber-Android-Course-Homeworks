package ru.homework_4.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.homework_4.data.local.TaskDao
import ru.homework_4.data.local.TaskEntity
import ru.homework_4.data.local.toDomain
import ru.homework_4.domain.entity.Task
import ru.homework_4.domain.repository.TaskRepository

class TaskRepositoryImpl(private val taskDao: TaskDao) : TaskRepository {
    
    override fun getAllTasks(): Flow<List<Task>> = 
        taskDao.getAllTasks().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun addTask(text: String) {
        taskDao.addTask(TaskEntity(text = text))
    }

    override suspend fun completeTask(taskId: Int) {
        val currentTime = System.currentTimeMillis()
        taskDao.updateTaskStatus(taskId, true, currentTime)
    }

    override suspend fun incompleteTask(taskId: Int) {
        taskDao.updateTaskStatus(taskId, false, null)
    }

    override suspend fun deleteTask(taskId: Int) {
        taskDao.deleteTask(taskId)
    }
}
