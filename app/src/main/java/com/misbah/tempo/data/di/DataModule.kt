package com.misbah.tempo.data.di

import android.content.Context
import androidx.room.Room
import com.misbah.tempo.data.local.TempoDatabase
import com.misbah.tempo.data.local.dao.EmergencyUnlockDao
import com.misbah.tempo.data.local.dao.FocusSessionDao
import com.misbah.tempo.data.local.dao.RestrictionEventDao
import com.misbah.tempo.data.local.dao.ScheduleDao
import com.misbah.tempo.data.local.dao.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.time.Clock
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TempoDatabase =
        Room.databaseBuilder(context, TempoDatabase::class.java, TempoDatabase.NAME)
            .build()

    @Provides fun provideTaskDao(db: TempoDatabase): TaskDao = db.taskDao()
    @Provides fun provideScheduleDao(db: TempoDatabase): ScheduleDao = db.scheduleDao()
    @Provides fun provideRestrictionEventDao(db: TempoDatabase): RestrictionEventDao = db.restrictionEventDao()
    @Provides fun provideEmergencyUnlockDao(db: TempoDatabase): EmergencyUnlockDao = db.emergencyUnlockDao()
    @Provides fun provideFocusSessionDao(db: TempoDatabase): FocusSessionDao = db.focusSessionDao()

    @Provides
    @Singleton
    fun provideClock(): Clock = Clock.systemDefaultZone()
}
