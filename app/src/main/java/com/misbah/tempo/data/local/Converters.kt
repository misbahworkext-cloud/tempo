package com.misbah.tempo.data.local

import androidx.room.TypeConverter
import java.time.DayOfWeek

object Converters {

    @TypeConverter
    fun daysToString(days: Set<DayOfWeek>): String =
        days.joinToString(",") { it.name }

    @TypeConverter
    fun stringToDays(value: String): Set<DayOfWeek> =
        if (value.isBlank()) emptySet()
        else value.split(",").map { DayOfWeek.valueOf(it.trim()) }.toSet()
}
