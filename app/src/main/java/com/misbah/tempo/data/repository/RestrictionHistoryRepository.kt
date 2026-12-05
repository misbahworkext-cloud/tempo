package com.misbah.tempo.data.repository

import com.misbah.tempo.data.local.dao.RestrictionEventDao
import com.misbah.tempo.data.local.entity.RestrictionEventEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RestrictionHistoryRepository @Inject constructor(
    private val dao: RestrictionEventDao,
) {

    fun observeAll(): Flow<List<RestrictionEventEntity>> = dao.observeAll()
    fun observeActiveCount(): Flow<Int> = dao.observeActiveCount()

    suspend fun recordStart(appPackage: String, restrictionType: String, reason: String, startedAt: Long): Long =
        dao.insert(
            RestrictionEventEntity(
                appPackage = appPackage,
                restrictionType = restrictionType,
                reason = reason,
                startedAt = startedAt,
            ),
        )

    suspend fun recordEnd(id: Long, endedAt: Long) = dao.close(id, endedAt)
}
