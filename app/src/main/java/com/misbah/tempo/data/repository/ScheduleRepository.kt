package com.misbah.tempo.data.repository

import com.misbah.tempo.data.local.dao.ScheduleDao
import com.misbah.tempo.data.local.entity.ScheduleEntity
import com.misbah.tempo.domain.model.Schedule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScheduleRepository @Inject constructor(
    private val scheduleDao: ScheduleDao,
) {

    fun observeAll(): Flow<List<Schedule>> =
        scheduleDao.observeAll().map { list -> list.map { it.toDomain() } }

    fun observeEnabledCount(): Flow<Int> = scheduleDao.observeEnabledCount()

    suspend fun getEnabled(): List<Schedule> = scheduleDao.getEnabled().map { it.toDomain() }

    suspend fun add(schedule: Schedule): Long = scheduleDao.insert(schedule.toEntity())
    suspend fun update(schedule: Schedule) = scheduleDao.update(schedule.toEntity())
    suspend fun delete(id: Long) = scheduleDao.deleteById(id)
}

fun ScheduleEntity.toDomain(): Schedule = Schedule(
    id = id,
    name = name,
    startMinuteOfDay = startMinuteOfDay,
    endMinuteOfDay = endMinuteOfDay,
    days = days,
    enabled = enabled,
    createdAt = createdAt,
)

fun Schedule.toEntity(): ScheduleEntity = ScheduleEntity(
    id = id,
    name = name,
    startMinuteOfDay = startMinuteOfDay,
    endMinuteOfDay = endMinuteOfDay,
    days = days,
    enabled = enabled,
    createdAt = createdAt,
)
