package com.misbah.tempo.data.repository

import com.misbah.tempo.data.local.dao.EmergencyUnlockDao
import com.misbah.tempo.data.local.entity.EmergencyUnlockEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EmergencyUnlockRepository @Inject constructor(
    private val dao: EmergencyUnlockDao,
) {

    fun observeAll(): Flow<List<EmergencyUnlockEntity>> = dao.observeAll()

    suspend fun getByDay(day: Long): List<EmergencyUnlockEntity> = dao.getByDay(day)

    suspend fun start(reason: String, durationMinutes: Int, startedAt: Long, dateEpochDay: Long): Long =
        dao.insert(
            EmergencyUnlockEntity(
                reason = reason,
                durationMinutes = durationMinutes,
                startedAt = startedAt,
                dateEpochDay = dateEpochDay,
            ),
        )

    suspend fun end(id: Long, endedAt: Long) = dao.close(id, endedAt)
}
