package com.accor.designsystem.compose.modifier.devicegyroscope

import android.hardware.SensorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.location.DeviceOrientationListener
import com.google.android.gms.location.DeviceOrientationRequest
import com.google.android.gms.location.LocationServices
import java.util.concurrent.Executors

@Composable
fun rememberAccorDeviceGyroscope(maxAngleDegree: Float = 45F): AccorDeviceGyroscopeState {
    val context = LocalContext.current
    val deviceGyroscopeState = remember { AccorDeviceGyroscopeState() }

    DisposableEffect(context) {
        val client = LocationServices.getFusedOrientationProviderClient(context)
        val request = DeviceOrientationRequest.Builder(DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT).build()
        val executor = Executors.newSingleThreadExecutor()
        var initialPitch: Float? = null
        var initialRoll: Float? = null

        fun normalizeAngle(angle: Float): Float {
            var newAngle = angle
            while (newAngle > HALF_ROTATION) newAngle -= FULL_ROTATION
            while (newAngle <= -HALF_ROTATION) newAngle += FULL_ROTATION
            return newAngle
        }

        val listener = DeviceOrientationListener { deviceOrientation ->
            val rotationMatrix = FloatArray(ROTATION_MATRIX_SIZE)
            val angles = FloatArray(ANGLES_SIZE)
            SensorManager.getRotationMatrixFromVector(rotationMatrix, deviceOrientation.attitude)
            SensorManager.getOrientation(rotationMatrix, angles)
            val rawPitchDeg = Math.toDegrees(angles[1].toDouble()).toFloat()
            val rawRollDeg = Math.toDegrees(angles[2].toDouble()).toFloat()
            if (initialPitch == null || initialRoll == null) {
                initialPitch = rawPitchDeg
                initialRoll = rawRollDeg
            }
            val relativePitch = normalizeAngle(rawPitchDeg - initialPitch)
            val relativeRoll = normalizeAngle(rawRollDeg - initialRoll)
            val clampedPitch = relativePitch.coerceIn(-maxAngleDegree, maxAngleDegree)
            val clampedRoll = relativeRoll.coerceIn(-maxAngleDegree, maxAngleDegree)
            deviceGyroscopeState.pitch = clampedPitch
            deviceGyroscopeState.roll = clampedRoll
            deviceGyroscopeState.pitchRatio = clampedPitch / maxAngleDegree
            deviceGyroscopeState.rollRatio = clampedRoll / maxAngleDegree
        }

        client.requestOrientationUpdates(request, executor, listener)

        onDispose {
            client.removeOrientationUpdates(listener)
            executor.shutdown()
        }
    }

    return deviceGyroscopeState
}

private const val FULL_ROTATION = 360F
private const val HALF_ROTATION = FULL_ROTATION / 2F
private const val ROTATION_MATRIX_SIZE = 9
private const val ANGLES_SIZE = 3
