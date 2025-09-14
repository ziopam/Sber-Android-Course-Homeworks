package ru.homework_4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.homework_4.domain.usecase.AddTaskUseCase
import ru.homework_4.domain.usecase.CompleteTaskUseCase
import ru.homework_4.domain.usecase.DeleteTaskUseCase
import ru.homework_4.domain.usecase.GetAllTasksUseCase
import ru.homework_4.domain.usecase.IncompleteTaskUseCase

class TaskViewModel(
    private val addTaskUseCase: AddTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val getAllTasksUseCase: GetAllTasksUseCase,
    private val completeTaskUseCase: CompleteTaskUseCase,
    private val incompleteTaskUseCase: IncompleteTaskUseCase,
    private val ioDispatcher: CoroutineDispatcher,
) : ViewModel() {
    private val _state = MutableStateFlow<TaskState>(TaskState.Loading)
    val state: StateFlow<TaskState> = _state.asStateFlow()

    private val deletionJobs = mutableMapOf<Int, Job>()

    init {
        loadTasks()
    }

    fun reduce(action: TaskAction) {
        when (action) {
            is TaskAction.AddTask -> {
                viewModelScope.launch {
                    withContext(ioDispatcher) {
                        addTaskUseCase(action.text)
                    }
                }
            }
            is TaskAction.DeleteTask -> {
                viewModelScope.launch {
                    withContext(ioDispatcher) {
                        deleteTaskUseCase(action.taskId)
                    }
                }
                deletionJobs[action.taskId]?.cancel()
                deletionJobs.remove(action.taskId)
            }
            is TaskAction.CompleteTask -> {
                viewModelScope.launch {
                    withContext(ioDispatcher) {
                        completeTaskUseCase(action.taskId)
                    }
                }
                deletionJobs[action.taskId] = viewModelScope.launch {
                    delay(5000)
                    withContext(ioDispatcher) {
                        deleteTaskUseCase(action.taskId)
                    }
                    deletionJobs.remove(action.taskId)
                }
            }
            is TaskAction.UncompleteTask -> {
                viewModelScope.launch {
                    withContext(ioDispatcher) {
                        incompleteTaskUseCase(action.taskId)
                    }
                }
                deletionJobs[action.taskId]?.cancel()
                deletionJobs.remove(action.taskId)
            }
        }
    }

    private fun loadTasks() {
        viewModelScope.launch {
            withContext(ioDispatcher) {
                getAllTasksUseCase()
                    .distinctUntilChanged()
                    .onStart { _state.value = TaskState.Loading }
                    .catch { e -> _state.value = TaskState.Error(e.message ?: "Error of uploading") }
                    .collect { tasks -> 
                        _state.value = TaskState.Loaded(tasks)
                        tasks.filter { it.isDone }.forEach { task ->
                            task.completedAt?.let { completedTime ->
                                val timeElapsed = System.currentTimeMillis() - completedTime
                                val remainingTime = 5000 - timeElapsed
                                if (remainingTime > 0 && !deletionJobs.containsKey(task.id)) {
                                    deletionJobs[task.id] = viewModelScope.launch {
                                        delay(remainingTime)
                                        withContext(ioDispatcher) {
                                            deleteTaskUseCase(task.id)
                                        }
                                        deletionJobs.remove(task.id)
                                    }
                                } else if (remainingTime <= 0) {
                                    withContext(ioDispatcher) {
                                        deleteTaskUseCase(task.id)
                                    }
                                    deletionJobs.remove(task.id)
                                }
                            }
                        }
                    }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        deletionJobs.values.forEach { it.cancel() }
        deletionJobs.clear()
    }
}
