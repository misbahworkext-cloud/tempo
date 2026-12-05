package com.misbah.tempo.data.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {

    private object Keys {
        val THEME = stringPreferencesKey("theme_mode")
        val NOTIFICATIONS = booleanPreferencesKey("notifications_enabled")
        val SOUND = booleanPreferencesKey("notification_sound")
        val VIBRATION = booleanPreferencesKey("notification_vibration")
        val WAIT_MINUTES = intPreferencesKey("restriction_change_wait_minutes")
    }

    val settings: Flow<TempoSettings> = dataStore.data
        .catch { throwable ->
            if (throwable is IOException) emit(emptyPreferences()) else throw throwable
        }
        .map { prefs ->
            TempoSettings(
                themeMode = prefs[Keys.THEME]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() }
                    ?: ThemeMode.SYSTEM,
                notificationsEnabled = prefs[Keys.NOTIFICATIONS] ?: true,
                notificationSound = prefs[Keys.SOUND] ?: true,
                notificationVibration = prefs[Keys.VIBRATION] ?: true,
                restrictionChangeWaitMinutes = prefs[Keys.WAIT_MINUTES] ?: 0,
            )
        }

    suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { it[Keys.THEME] = mode.name }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { it[Keys.NOTIFICATIONS] = enabled }
    }

    suspend fun setNotificationSound(enabled: Boolean) {
        dataStore.edit { it[Keys.SOUND] = enabled }
    }

    suspend fun setNotificationVibration(enabled: Boolean) {
        dataStore.edit { it[Keys.VIBRATION] = enabled }
    }

    suspend fun setRestrictionChangeWaitMinutes(minutes: Int) {
        dataStore.edit { it[Keys.WAIT_MINUTES] = minutes.coerceIn(0, 120) }
    }
}
