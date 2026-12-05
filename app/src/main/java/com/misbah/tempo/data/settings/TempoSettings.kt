package com.misbah.tempo.data.settings

enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class TempoSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val notificationsEnabled: Boolean = true,
    val notificationSound: Boolean = true,
    val notificationVibration: Boolean = true,
    val restrictionChangeWaitMinutes: Int = 0,
)
