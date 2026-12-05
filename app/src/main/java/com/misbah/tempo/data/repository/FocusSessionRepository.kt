package com.misbah.tempo.data.repository

import com.misbah.tempo.data.local.dao.FocusSessionDao
import com.misbah.tempo.data.local.entity.FocusMode
import com.misbah.tempo.data.local.entity.FocusSessionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FocusSessionRepository @Inject constructor(
    private val dao: FocusSessionDao,
) {

    fun observeAll(): Flow<List<FocusSessionEntity>> = dao.observeAll()
    fun observeActiveCount(): Flow<Int> = dao.observeActiveCount()

    suspend fun start(startedAt: Long, mode: FocusMode): Long =
        dao.insert(FocusSessionEntity(startedAt = startedAt, mode = mode))

    suspend fun end(id: Long, endedAt: Long, completed: Boolean) =
        dao.close(id, endedAt, completed)
}
