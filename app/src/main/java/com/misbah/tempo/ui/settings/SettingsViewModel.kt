package com.misbah.tempo.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misbah.tempo.data.settings.SettingsRepository
import com.misbah.tempo.data.settings.TempoSettings
import com.misbah.tempo.data.settings.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    val themeMode: StateFlow<ThemeMode> = settingsRepository.settings
        .map { it.themeMode }
        .stateIn(viewModelScope, SharingStarted.Eagerly, ThemeMode.SYSTEM)

    val settings: StateFlow<TempoSettings> = settingsRepository.settings
        .map { it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TempoSettings())

    fun setThemeMode(mode: ThemeMode) = viewModelScope.launch { settingsRepository.setThemeMode(mode) }
    fun setNotifications(enabled: Boolean) = viewModelScope.launch { settingsRepository.setNotificationsEnabled(enabled) }
    fun setSound(enabled: Boolean) = viewModelScope.launch { settingsRepository.setNotificationSound(enabled) }
    fun setVibration(enabled: Boolean) = viewModelScope.launch { settingsRepository.setNotificationVibration(enabled) }
    fun setWaitMinutes(minutes: Int) = viewModelScope.launch { settingsRepository.setRestrictionChangeWaitMinutes(minutes) }
}
