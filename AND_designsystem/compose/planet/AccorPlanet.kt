@file:Suppress("MagicNumber")

package com.accor.designsystem.compose.planet

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.tooling.preview.Preview
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.utils.accorFillMaxSize
import kotlinx.coroutines.delay
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun AccorPlanet(
    modifier: Modifier = Modifier,
    dotColor: Color = Color.White,
    isSmall: Boolean = false,
) {
    val angleX by remember { mutableFloatStateOf(0f) }
    var angleY by remember { mutableFloatStateOf(0f) }
    val angleZ by remember { mutableFloatStateOf(-20f) }
    val points = remember { generateSpherePoints(isSmall = isSmall) }

    LaunchedEffect(Unit) {
        while (true) {
            angleY += 0.1f
            angleY %= 360
            delay(32L)
        }
    }

    Canvas(
        modifier = modifier,
    ) {
        val radius = min(size.width / 2, size.height / 2)
        val center = Offset(size.width / 2, size.height / 2)

        translate(
            left = center.x,
            top = center.y,
        ) {
            drawSphere(
                radius = radius,
                rotationX = angleX,
                rotationY = angleY,
                rotationZ = angleZ,
                points = points,
                dotColor = dotColor,
            )
        }
    }
}

@Suppress("LongParameterList")
private fun DrawScope.drawSphere(
    radius: Float,
    rotationX: Float,
    rotationY: Float,
    rotationZ: Float,
    points: List<SpherePoint>,
    dotColor: Color,
) {
    for (point in points) {
        val x = cos(point.latitude) * cos(point.longitude)
        val y = cos(point.latitude) * sin(point.longitude)
        val z = sin(point.latitude)
        // X rotation
        val tempY1 = y * cos(rotationX.toRadians()) - z * sin(rotationX.toRadians())
        val tempZ1 = y * sin(rotationX.toRadians()) + z * cos(rotationX.toRadians())
        // Y rotation
        val tempX2 = x * cos(rotationY.toRadians()) + tempZ1 * sin(rotationY.toRadians())
        // Z rotation
        val tempX3 = tempX2 * cos(rotationZ.toRadians()) - tempY1 * sin(rotationZ.toRadians())
        val tempY3 = tempX2 * sin(rotationZ.toRadians()) + tempY1 * cos(rotationZ.toRadians())
        val tempZ3 = tempZ1 * cos(rotationY.toRadians()) - x * sin(rotationY.toRadians())
        val opacity = (tempZ3 + 1) / 2
        val screenX = tempX3 * radius
        val screenY = tempY3 * radius

        drawCircle(
            color = dotColor.copy(alpha = minOf(1f, ((opacity + 0.05f) * 1.5f).toFloat())),
            radius = point.size / 2,
            center = Offset(screenX.toFloat(), screenY.toFloat()),
        )
    }
}

data class SpherePoint(
    val latitude: Double,
    val longitude: Double,
    val size: Float,
)

private fun generateSpherePoints(
    pointCount: Int = 2000,
    isSmall: Boolean,
): List<SpherePoint> {
    val points = mutableListOf<SpherePoint>()
    val goldenRatio = (1 + sqrt(5.0)) / 2
    val sizes = if (isSmall) listOf(2f, 3f, 3.5f) else listOf(5f, 7f, 8.5f)

    for (i in 0 until pointCount) {
        val latitude = asin(-1.0 + 2.0 * i / pointCount)
        val longitude = 2 * Math.PI * i / goldenRatio
        val size = sizes.random()

        points.add(SpherePoint(latitude, longitude, size))
    }
    return points
}

private fun Float.toRadians() = this * Math.PI / 180f

@Composable
@Preview
private fun Preview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
        ) {
            AccorPlanet(
                modifier = Modifier.accorFillMaxSize(),
                dotColor = Color.Blue,
            )
        }
    }
}
