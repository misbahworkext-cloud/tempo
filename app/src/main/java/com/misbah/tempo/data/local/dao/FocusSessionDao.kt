package com.misbah.tempo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.misbah.tempo.data.local.entity.FocusSessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FocusSessionDao {

    @Query("SELECT * FROM focus_sessions ORDER BY startedAt DESC")
    fun observeAll(): Flow<List<FocusSessionEntity>>

    @Query("SELECT COUNT(*) FROM focus_sessions WHERE endedAt IS NULL")
    fun observeActiveCount(): Flow<Int>

    @Insert
    suspend fun insert(session: FocusSessionEntity): Long

    @Query("UPDATE focus_sessions SET endedAt = :endedAt, completed = :completed WHERE id = :id AND endedAt IS NULL")
    suspend fun close(id: Long, endedAt: Long, completed: Boolean)
}
