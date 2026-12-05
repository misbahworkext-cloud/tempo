package com.misbah.tempo.domain.model

import java.time.DayOfWeek

enum class TaskPriority { HIGH, MEDIUM, LOW }

enum class RecurrenceRule { NONE, DAILY, WEEKLY, MONTHLY }

data class Task(
    val id: Long = 0,
    val title: String,
    val note: String = "",
    val categoryName: String? = null,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val dueAt: Long? = null,
    val startAt: Long? = null,
    val endAt: Long? = null,
    val durationMinutes: Int? = null,
    val completed: Boolean = false,
    val completedAt: Long? = null,
    val recurrence: RecurrenceRule = RecurrenceRule.NONE,
    val recurrenceDays: Set<DayOfWeek> = emptySet(),
    val createdAt: Long,
    val updatedAt: Long,
)
