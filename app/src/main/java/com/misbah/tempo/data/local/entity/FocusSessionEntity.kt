package com.misbah.tempo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class FocusMode { WORK, SHORT_BREAK, LONG_BREAK }

@Entity(tableName = "focus_sessions")
data class FocusSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startedAt: Long,
    val endedAt: Long? = null,
    val mode: FocusMode = FocusMode.WORK,
    val completed: Boolean = false,
)
