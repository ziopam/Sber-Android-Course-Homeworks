package ru.homework_4.presentation.viewmodel

import ru.homework_4.domain.entity.Task

sealed class TaskState {
    data object Loading : TaskState()
    data class Loaded(val tasks: List<Task>) : TaskState()
    data class Error(val message: String) : TaskState()
}
