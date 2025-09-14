package ru.homework_4.presentation.viewmodel

sealed class TaskAction {
    data class AddTask(val text: String) : TaskAction()
    data class DeleteTask(val taskId: Int) : TaskAction()
    data class CompleteTask(val taskId: Int) : TaskAction()
    data class UncompleteTask(val taskId: Int) : TaskAction()
}
