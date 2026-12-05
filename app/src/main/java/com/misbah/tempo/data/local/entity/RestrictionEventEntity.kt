package com.misbah.tempo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "restriction_events")
data class RestrictionEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val appPackage: String,
    val restrictionType: String,
    val reason: String,
    val startedAt: Long,
    val endedAt: Long? = null,
)
