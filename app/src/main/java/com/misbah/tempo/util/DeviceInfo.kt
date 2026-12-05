package com.misbah.tempo.util

import android.os.Build

data class DeviceInfo(
    val manufacturer: String,
    val model: String,
    val androidRelease: String,
    val sdkInt: Int,
) {
    companion object {
        fun create(
            manufacturer: String,
            model: String,
            androidRelease: String,
            sdkInt: Int,
        ): DeviceInfo = DeviceInfo(
            manufacturer = manufacturer.replaceFirstChar { it.uppercase() },
            model = model,
            androidRelease = androidRelease,
            sdkInt = sdkInt,
        )
    }
}

object DeviceInfoProvider {
    fun current(): DeviceInfo = DeviceInfo.create(
        manufacturer = Build.MANUFACTURER,
        model = Build.MODEL,
        androidRelease = Build.VERSION.RELEASE,
        sdkInt = Build.VERSION.SDK_INT,
    )

    fun manufacturerGuidance(info: DeviceInfo): String = when {
        info.manufacturer.equals("Xiaomi", ignoreCase = true) ->
            "MIUI/HyperOS: enable Autostart and set Battery saver to \"No restrictions\" for Tempo."
        info.manufacturer.equals("Samsung", ignoreCase = true) ->
            "One UI: remove Tempo from \"Sleeping apps\" and disable \"Put unused apps to sleep\"."
        info.manufacturer.equals("OnePlus", ignoreCase = true) ||
            info.manufacturer.equals("Oppo", ignoreCase = true) ||
            info.manufacturer.equals("Realme", ignoreCase = true) ->
            "ColorOS/OxygenOS: allow Auto-launch and disable battery optimization for Tempo."
        else ->
            "Stock Android: disable battery optimization for Tempo for reliable background monitoring."
    }
}
