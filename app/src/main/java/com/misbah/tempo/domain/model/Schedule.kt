package com.misbah.tempo.domain.model

import java.time.DayOfWeek

data class Schedule(
    val id: Long = 0,
    val name: String,
    val startMinuteOfDay: Int,
    val endMinuteOfDay: Int,
    val days: Set<DayOfWeek>,
    val enabled: Boolean = true,
    val createdAt: Long,
)
