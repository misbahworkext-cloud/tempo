package com.misbah.tempo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.misbah.tempo.domain.model.RecurrenceRule
import com.misbah.tempo.domain.model.TaskPriority
import java.time.DayOfWeek

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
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
