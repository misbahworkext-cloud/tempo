package com.misbah.tempo.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DeviceInfoTest {

    @Test
    fun `xiaomi guidance mentions MIUI and autostart`() {
        val info = DeviceInfo("Xiaomi", "Redmi Note 7", "11", 30)
        val guidance = DeviceInfoProvider.manufacturerGuidance(info)
        assertTrue(guidance.contains("MIUI"))
        assertTrue(guidance.contains("Autostart", ignoreCase = true))
    }

    @Test
    fun `samsung guidance mentions sleeping apps`() {
        val info = DeviceInfo("samsung", "Galaxy S23", "14", 34)
        val guidance = DeviceInfoProvider.manufacturerGuidance(info)
        assertTrue(guidance.contains("Sleeping apps", ignoreCase = true))
    }

    @Test
    fun `unknown manufacturer gets stock android guidance`() {
        val info = DeviceInfo("Nokia", "G22", "13", 33)
        val guidance = DeviceInfoProvider.manufacturerGuidance(info)
        assertTrue(guidance.contains("Stock Android"))
    }

    @Test
    fun `manufacturer names are normalised`() {
        val info = DeviceInfo.create("xiaomi", "Redmi Note 7", "11", 30)
        assertEquals("Xiaomi", info.manufacturer)
    }
}
