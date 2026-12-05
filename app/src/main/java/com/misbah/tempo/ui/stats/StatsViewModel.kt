package com.misbah.tempo.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misbah.tempo.data.repository.EmergencyUnlockRepository
import com.misbah.tempo.data.repository.FocusSessionRepository
import com.misbah.tempo.data.repository.RestrictionHistoryRepository
import com.misbah.tempo.data.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class StatsUiState(
    val totalTasks: Int = 0,
    val completedTasks: Int = 0,
    val restrictionEvents: Int = 0,
    val focusSessions: Int = 0,
    val emergencyUnlocks: Int = 0,
)

@HiltViewModel
class StatsViewModel @Inject constructor(
    taskRepository: TaskRepository,
    restrictionRepository: RestrictionHistoryRepository,
    focusSessionRepository: FocusSessionRepository,
    emergencyUnlockRepository: EmergencyUnlockRepository,
) : ViewModel() {

    val uiState: StateFlow<StatsUiState> = combine(
        taskRepository.observeCompletedCount(),
        taskRepository.observeOpenCount(),
        restrictionRepository.observeAll(),
        focusSessionRepository.observeAll(),
        emergencyUnlockRepository.observeAll(),
    ) { completed, open, restrictions, focus, unlocks ->
        StatsUiState(
            totalTasks = completed + open,
            completedTasks = completed,
            restrictionEvents = restrictions.size,
            focusSessions = focus.size,
            emergencyUnlocks = unlocks.size,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatsUiState())
}
