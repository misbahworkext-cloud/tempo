package com.misbah.tempo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.misbah.tempo.data.local.entity.EmergencyUnlockEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EmergencyUnlockDao {

    @Query("SELECT * FROM emergency_unlocks ORDER BY startedAt DESC")
    fun observeAll(): Flow<List<EmergencyUnlockEntity>>

    @Query("SELECT * FROM emergency_unlocks WHERE dateEpochDay = :day")
    suspend fun getByDay(day: Long): List<EmergencyUnlockEntity>

    @Insert
    suspend fun insert(unlock: EmergencyUnlockEntity): Long

    @Query("UPDATE emergency_unlocks SET endedAt = :endedAt WHERE id = :id AND endedAt IS NULL")
    suspend fun close(id: Long, endedAt: Long)
}
