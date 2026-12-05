package com.misbah.tempo.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misbah.tempo.data.repository.TaskRepository
import com.misbah.tempo.domain.model.Task
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Clock
import javax.inject.Inject

data class TasksUiState(
    val tasks: List<Task> = emptyList(),
)

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val taskRepository: TaskRepository,
    private val clock: Clock,
) : ViewModel() {

    val uiState: StateFlow<TasksUiState> = taskRepository.observeAll()
        .map { TasksUiState(tasks = it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TasksUiState())

    fun toggleComplete(task: Task) {
        viewModelScope.launch {
            taskRepository.update(
                task.copy(
                    completed = !task.completed,
                    completedAt = if (!task.completed) clock.millis() else null,
                ),
            )
        }
    }

    fun delete(task: Task) {
        viewModelScope.launch { taskRepository.delete(task.id) }
    }
}
