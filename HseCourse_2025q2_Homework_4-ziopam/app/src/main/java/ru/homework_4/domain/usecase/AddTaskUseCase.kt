package ru.homework_4.domain.usecase

import ru.homework_4.domain.repository.TaskRepository

class AddTaskUseCase(
    private val repository: TaskRepository,
) {
    suspend operator fun invoke(text: String) {
        if (text.isNotBlank()) {
            repository.addTask(text.trim())
        }
    }
}
