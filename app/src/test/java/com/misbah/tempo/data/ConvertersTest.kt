package com.misbah.tempo.data

import com.misbah.tempo.data.local.Converters
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.DayOfWeek

class ConvertersTest {

    @Test
    fun `days set round trips`() {
        val days = setOf(DayOfWeek.MONDAY, DayOfWeek.FRIDAY, DayOfWeek.SUNDAY)
        assertEquals(days, Converters.stringToDays(Converters.daysToString(days)))
    }

    @Test
    fun `empty set round trips`() {
        assertEquals(emptySet<DayOfWeek>(), Converters.stringToDays(Converters.daysToString(emptySet())))
    }

    @Test
    fun `blank string decodes to empty set`() {
        assertEquals(emptySet<DayOfWeek>(), Converters.stringToDays(""))
    }
}
