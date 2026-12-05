package com.misbah.tempo.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.misbah.tempo.data.local.TempoDatabase
import com.misbah.tempo.data.local.entity.TaskEntity
import com.misbah.tempo.domain.model.RecurrenceRule
import com.misbah.tempo.domain.model.TaskPriority
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class TaskDaoTest {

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
    fun insertAndObserve() = runTest {
        val dao = db.taskDao()
        dao.insert(TaskEntity(title = "A", priority = TaskPriority.HIGH, createdAt = 1, updatedAt = 1))
        dao.insert(TaskEntity(title = "B", priority = TaskPriority.LOW, createdAt = 2, updatedAt = 2))

        val all = dao.observeAll().first()
        assertEquals(2, all.size)
        assertEquals(2, dao.count())
    }

    @Test
    fun completedTasksSortAfterOpen() = runTest {
        val dao = db.taskDao()
        dao.insert(TaskEntity(title = "done", completed = true, createdAt = 1, updatedAt = 1))
        dao.insert(TaskEntity(title = "open", completed = false, createdAt = 2, updatedAt = 2))

        val titles = dao.observeAll().first().map { it.title }
        assertEquals(listOf("open", "done"), titles)
        assertEquals(1, dao.observeOpenCount().first())
        assertEquals(1, dao.observeCompletedCount().first())
    }

    @Test
    fun updateAndDelete() = runTest {
        val dao = db.taskDao()
        val id = dao.insert(TaskEntity(title = "A", recurrence = RecurrenceRule.DAILY, createdAt = 1, updatedAt = 1))

        val stored = dao.getById(id)
        assertTrue(stored != null && stored.recurrence == RecurrenceRule.DAILY)
        dao.update(stored!!.copy(completed = true, completedAt = 99))
        assertTrue(dao.getById(id)!!.completed)

        dao.deleteById(id)
        assertNull(dao.getById(id))
    }
}
