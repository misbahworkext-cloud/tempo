package com.misbah.tempo.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.misbah.tempo.data.local.dao.EmergencyUnlockDao
import com.misbah.tempo.data.local.dao.FocusSessionDao
import com.misbah.tempo.data.local.dao.RestrictionEventDao
import com.misbah.tempo.data.local.dao.ScheduleDao
import com.misbah.tempo.data.local.dao.TaskDao
import com.misbah.tempo.data.local.entity.EmergencyUnlockEntity
import com.misbah.tempo.data.local.entity.FocusSessionEntity
import com.misbah.tempo.data.local.entity.RestrictionEventEntity
import com.misbah.tempo.data.local.entity.ScheduleEntity
import com.misbah.tempo.data.local.entity.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
        ScheduleEntity::class,
        RestrictionEventEntity::class,
        EmergencyUnlockEntity::class,
        FocusSessionEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class TempoDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun scheduleDao(): ScheduleDao
    abstract fun restrictionEventDao(): RestrictionEventDao
    abstract fun emergencyUnlockDao(): EmergencyUnlockDao
    abstract fun focusSessionDao(): FocusSessionDao

    companion object {
        const val NAME = "tempo.db"
    }
}
