package com.misbah.tempo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.misbah.tempo.data.local.entity.RestrictionEventEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RestrictionEventDao {

    @Query("SELECT * FROM restriction_events ORDER BY startedAt DESC")
    fun observeAll(): Flow<List<RestrictionEventEntity>>

    @Query("SELECT COUNT(*) FROM restriction_events WHERE endedAt IS NULL")
    fun observeActiveCount(): Flow<Int>

    @Insert
    suspend fun insert(event: RestrictionEventEntity): Long

    @Query("UPDATE restriction_events SET endedAt = :endedAt WHERE id = :id AND endedAt IS NULL")
    suspend fun close(id: Long, endedAt: Long)
}
