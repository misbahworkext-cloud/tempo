package com.misbah.tempo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "emergency_unlocks")
data class EmergencyUnlockEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val reason: String,
    val durationMinutes: Int,
    val startedAt: Long,
    val endedAt: Long? = null,
    val dateEpochDay: Long,
)
