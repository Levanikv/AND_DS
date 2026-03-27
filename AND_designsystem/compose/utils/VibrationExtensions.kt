package com.accor.designsystem.compose.utils

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.annotation.RequiresPermission

private const val DISABLE_REPEATING = -1

@RequiresPermission(android.Manifest.permission.VIBRATE)
fun Context.vibrate(type: VibrationType) {
    val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        (getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
    } else {
        getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    }

    if (vibrator?.hasVibrator() == true) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createWaveform(type.pattern, type.amplitudes, DISABLE_REPEATING))
        } else {
            vibrator.vibrate(type.pattern, DISABLE_REPEATING)
        }
    }
}

@Suppress("MagicNumber")
sealed class VibrationType(val pattern: LongArray, val amplitudes: IntArray) {

    data object Success : VibrationType(
        pattern = longArrayOf(0L, 200L),
        amplitudes = intArrayOf(0, 100),
    )

    data object Error : VibrationType(
        pattern = longArrayOf(0L, 75L, 150L, 75L),
        amplitudes = intArrayOf(0, 200, 0, 200),
    )

    data object Warning : VibrationType(
        pattern = longArrayOf(0L, 300L),
        amplitudes = intArrayOf(0, 180),
    )

    data object Interaction : VibrationType(
        pattern = longArrayOf(0L, 50L),
        amplitudes = intArrayOf(0, 50),
    )
}
