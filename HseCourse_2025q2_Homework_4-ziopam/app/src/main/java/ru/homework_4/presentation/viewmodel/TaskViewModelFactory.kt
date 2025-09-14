package ru.homework_4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.Dispatchers
import ru.homework_4.App
import ru.homework_4.data.local.TaskDatabase
import ru.homework_4.data.repository.TaskRepositoryImpl
import ru.homework_4.domain.usecase.AddTaskUseCase
import ru.homework_4.domain.usecase.CompleteTaskUseCase
import ru.homework_4.domain.usecase.DeleteTaskUseCase
import ru.homework_4.domain.usecase.GetAllTasksUseCase
import ru.homework_4.domain.usecase.IncompleteTaskUseCase

class TaskViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val taskDao = TaskDatabase.getInstance(App.context).taskDao()
        val repository = TaskRepositoryImpl(taskDao)
        val addTaskUseCase = AddTaskUseCase(repository)
        val deleteTaskUseCase = DeleteTaskUseCase(repository)
        val completeTaskUseCase = CompleteTaskUseCase(repository)
        val incompleteTaskUseCase = IncompleteTaskUseCase(repository)
        val getAllTasksUseCase = GetAllTasksUseCase(repository)
        val ioDispatcher = Dispatchers.IO
        return TaskViewModel(
            addTaskUseCase,
            deleteTaskUseCase,
            getAllTasksUseCase,
            completeTaskUseCase,
            incompleteTaskUseCase,
            ioDispatcher,
        ) as T
    }
}
