package com.misbah.tempo.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misbah.tempo.data.repository.FocusSessionRepository
import com.misbah.tempo.data.repository.RestrictionHistoryRepository
import com.misbah.tempo.data.repository.ScheduleRepository
import com.misbah.tempo.data.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class HomeUiState(
    val openTasks: Int = 0,
    val completedTasks: Int = 0,
    val enabledSchedules: Int = 0,
    val activeRestrictions: Int = 0,
    val activeFocusSessions: Int = 0,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    taskRepository: TaskRepository,
    scheduleRepository: ScheduleRepository,
    restrictionRepository: RestrictionHistoryRepository,
    focusSessionRepository: FocusSessionRepository,
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        taskRepository.observeOpenCount(),
        taskRepository.observeCompletedCount(),
        scheduleRepository.observeEnabledCount(),
        restrictionRepository.observeActiveCount(),
        focusSessionRepository.observeActiveCount(),
    ) { openTasks, completedTasks, enabledSchedules, activeRestrictions, activeFocus ->
        HomeUiState(
            openTasks = openTasks,
            completedTasks = completedTasks,
            enabledSchedules = enabledSchedules,
            activeRestrictions = activeRestrictions,
            activeFocusSessions = activeFocus,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}
