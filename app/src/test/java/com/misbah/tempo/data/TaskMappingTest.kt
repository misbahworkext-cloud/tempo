package com.misbah.tempo.data

import com.misbah.tempo.data.local.entity.TaskEntity
import com.misbah.tempo.data.repository.toDomain
import com.misbah.tempo.data.repository.toEntity
import com.misbah.tempo.domain.model.RecurrenceRule
import com.misbah.tempo.domain.model.Task
import com.misbah.tempo.domain.model.TaskPriority
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.DayOfWeek

class TaskMappingTest {

    @Test
    fun `entity to domain round trip preserves all fields`() {
        val entity = TaskEntity(
            id = 7,
            title = "Revise maths",
            note = "Chapter 4",
            categoryName = "Study",
            priority = TaskPriority.HIGH,
            dueAt = 1_700_000_000_000,
            startAt = 1_699_990_000_000,
            endAt = 1_700_000_600_000,
            durationMinutes = 45,
            completed = true,
            completedAt = 1_700_000_500_000,
            recurrence = RecurrenceRule.WEEKLY,
            recurrenceDays = setOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY),
            createdAt = 1_699_900_000_000,
            updatedAt = 1_699_900_000_000,
        )

        assertEquals(entity, entity.toDomain().toEntity())
    }

    @Test
    fun `defaults survive round trip`() {
        val task = Task(title = "Read paper", createdAt = 100, updatedAt = 100)
        assertEquals(task, task.toEntity().toDomain())
    }
}
