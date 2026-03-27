package com.accor.designsystem.utils

import android.app.ActivityManager
import android.content.Context

fun Context.hasEnoughMemory(): Boolean {
    val activityManager = (getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager) ?: return true
    return !activityManager.isLowRamDevice && !ActivityManager.MemoryInfo().also { memoryInfo ->
        activityManager.getMemoryInfo(memoryInfo)
    }.lowMemory
}
