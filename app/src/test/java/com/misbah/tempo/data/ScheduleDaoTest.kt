package com.misbah.tempo.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.misbah.tempo.data.local.TempoDatabase
import com.misbah.tempo.data.local.entity.ScheduleEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.time.DayOfWeek

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ScheduleDaoTest {

    private lateinit var db: TempoDatabase

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            TempoDatabase::class.java,
        ).allowMainThreadQueries().build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insertAndFilterEnabled() = runTest {
        val dao = db.scheduleDao()
        dao.insert(
            ScheduleEntity(
                name = "Study block",
                startMinuteOfDay = 8 * 60,
                endMinuteOfDay = 10 * 60,
                days = setOf(DayOfWeek.MONDAY, DayOfWeek.TUESDAY),
                enabled = true,
                createdAt = 1,
            ),
        )
        dao.insert(
            ScheduleEntity(
                name = "Disabled",
                startMinuteOfDay = 20 * 60,
                endMinuteOfDay = 22 * 60,
                days = setOf(DayOfWeek.SUNDAY),
                enabled = false,
                createdAt = 2,
            ),
        )

        assertEquals(2, dao.observeAll().first().size)
        assertEquals(1, dao.getEnabled().size)
        assertEquals(1, dao.observeEnabledCount().first())
    }
}
