package ru.homework_4.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.homework_4.domain.entity.Task
import ru.homework_4.domain.repository.TaskRepository

class GetAllTasksUseCase(
    private val repository: TaskRepository,
) {
    operator fun invoke(): Flow<List<Task>> = repository.getAllTasks()
}
