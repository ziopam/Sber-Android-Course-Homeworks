package ru.homework_4.domain.usecase

import ru.homework_4.domain.repository.TaskRepository

class IncompleteTaskUseCase(
    private val repository: TaskRepository,
) {
    suspend operator fun invoke(taskId: Int) {
        repository.incompleteTask(taskId)
    }
}
