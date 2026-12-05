package com.misbah.tempo.data.repository

import com.misbah.tempo.data.local.dao.TaskDao
import com.misbah.tempo.data.local.entity.TaskEntity
import com.misbah.tempo.domain.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(
    private val taskDao: TaskDao,
) {

    fun observeAll(): Flow<List<Task>> = taskDao.observeAll().map { list -> list.map { it.toDomain() } }

    fun observeOpenCount(): Flow<Int> = taskDao.observeOpenCount()
    fun observeCompletedCount(): Flow<Int> = taskDao.observeCompletedCount()

    suspend fun get(id: Long): Task? = taskDao.getById(id)?.toDomain()
    suspend fun count(): Int = taskDao.count()

    suspend fun add(task: Task): Long = taskDao.insert(task.toEntity())
    suspend fun update(task: Task) = taskDao.update(task.toEntity())
    suspend fun delete(id: Long) = taskDao.deleteById(id)
}

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    note = note,
    categoryName = categoryName,
    priority = priority,
    dueAt = dueAt,
    startAt = startAt,
    endAt = endAt,
    durationMinutes = durationMinutes,
    completed = completed,
    completedAt = completedAt,
    recurrence = recurrence,
    recurrenceDays = recurrenceDays,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    note = note,
    categoryName = categoryName,
    priority = priority,
    dueAt = dueAt,
    startAt = startAt,
    endAt = endAt,
    durationMinutes = durationMinutes,
    completed = completed,
    completedAt = completedAt,
    recurrence = recurrence,
    recurrenceDays = recurrenceDays,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
