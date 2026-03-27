@file:Suppress("MagicNumber")

package com.accor.designsystem.compose.konfetti

import android.graphics.drawable.Drawable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import com.accor.designsystem.compose.AccorColor
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import nl.dionsegijn.konfetti.compose.KonfettiView
import nl.dionsegijn.konfetti.compose.OnParticleSystemUpdateListener
import nl.dionsegijn.konfetti.core.Angle
import nl.dionsegijn.konfetti.core.Party
import nl.dionsegijn.konfetti.core.PartySystem
import nl.dionsegijn.konfetti.core.Position
import nl.dionsegijn.konfetti.core.Rotation
import nl.dionsegijn.konfetti.core.Spread
import nl.dionsegijn.konfetti.core.emitter.Emitter
import nl.dionsegijn.konfetti.core.models.Shape
import nl.dionsegijn.konfetti.core.models.Size
import nl.dionsegijn.konfetti.xml.image.DrawableImage
import java.util.concurrent.TimeUnit

@Composable
fun AccorConfetti(
    modifier: Modifier = Modifier,
    explosionMode: AccorConfettiExplosionMode = AccorConfettiExplosionMode.Festive(),
    onAnimationCompleted: () -> Unit = {},
) {
    KonfettiView(
        modifier = modifier,
        parties = explosionMode.parties,
        updateListener = object : OnParticleSystemUpdateListener {
            override fun onParticleSystemEnded(system: PartySystem, activeSystems: Int) {
                onAnimationCompleted()
            }
        },
    )
}

sealed class AccorConfettiExplosionMode(val parties: ImmutableList<Party>) {

    data class Star(
        val colorMode: ColorMode = ColorMode.ACCOR,
        val drawable: Drawable,
    ) : AccorConfettiExplosionMode(
        parties = run {
            val party = Party(
                speed = 0f,
                maxSpeed = 30f,
                damping = 0.9f,
                angle = Angle.BOTTOM,
                spread = Spread.WIDE,
                colors = colorMode.colors,
                emitter = Emitter(duration = 3, TimeUnit.SECONDS).perSecond(40),
                position = Position.Relative(0.0, 0.0).between(Position.Relative(1.0, 0.0)),
                shapes = listOf(
                    Shape.DrawableShape(
                        image = DrawableImage(
                            drawable = drawable,
                            width = drawable.minimumWidth,
                            height = drawable.minimumHeight,
                        ),
                        tint = true,
                        applyAlpha = true,
                    )
                ),
                size = listOf(
                    Size.MEDIUM,
                    Size.LARGE,
                    Size(
                        sizeInDp = 20,
                        mass = 10f,
                        massVariance = 0.4f,
                    )
                )
            )
            listOf(
                party,
            ).toImmutableList()
        }
    )

    data class Festive(
        val colorMode: ColorMode = ColorMode.ACCOR,
    ) : AccorConfettiExplosionMode(
        parties = run {
            val party = Party(
                speed = 20f,
                maxSpeed = 50f,
                damping = 0.9f,
                angle = Angle.TOP,
                spread = 45,
                size = listOf(Size.SMALL, Size.LARGE),
                timeToLive = 10000L,
                rotation = Rotation(),
                colors = colorMode.colors,
                emitter = Emitter(duration = 1000, TimeUnit.MILLISECONDS).max(100),
                position = Position.Relative(0.5, 1.0),
            )

            listOf(
                party,
                party.copy(
                    speed = 55f,
                    maxSpeed = 65f,
                    spread = 10,
                    emitter = Emitter(duration = 1000, TimeUnit.MILLISECONDS).max(120),
                ),
                party.copy(
                    speed = 50f,
                    maxSpeed = 60f,
                    spread = 120,
                    emitter = Emitter(duration = 1000, TimeUnit.MILLISECONDS).max(80),
                ),
                party.copy(
                    speed = 65f,
                    maxSpeed = 80f,
                    spread = 10,
                )
            ).toImmutableList()
        }
    )

    data class Explode(
        val colorMode: ColorMode = ColorMode.ACCOR,
    ) : AccorConfettiExplosionMode(
        parties = listOf(
            Party(
                speed = 0f,
                maxSpeed = 30f,
                damping = 0.9f,
                spread = 360,
                colors = colorMode.colors,
                emitter = Emitter(duration = 100, TimeUnit.MILLISECONDS).max(100),
                position = Position.Relative(0.5, 0.3),
            )
        ).toImmutableList()
    )

    data class Parade(
        val colorMode: ColorMode = ColorMode.ACCOR,
    ) : AccorConfettiExplosionMode(
        parties = run {
            val party = Party(
                speed = 10f,
                maxSpeed = 30f,
                damping = 0.9f,
                angle = Angle.RIGHT - 45,
                spread = Spread.SMALL,
                colors = colorMode.colors,
                emitter = Emitter(duration = 5, TimeUnit.SECONDS).perSecond(30),
                position = Position.Relative(0.0, 0.5),
            )

            listOf(
                party,
                party.copy(
                    angle = party.angle - 90, // flip angle from right to left
                    position = Position.Relative(1.0, 0.5),
                ),
            ).toImmutableList()
        }
    )

    data class Rain(
        val colorMode: ColorMode = ColorMode.ACCOR,
    ) : AccorConfettiExplosionMode(
        parties = listOf(
            Party(
                speed = 0f,
                maxSpeed = 30f,
                damping = 0.9f,
                angle = Angle.BOTTOM,
                spread = Spread.WIDE,
                colors = colorMode.colors,
                emitter = Emitter(duration = 3, TimeUnit.SECONDS).perSecond(40),
                position = Position.Relative(0.0, 0.0).between(Position.Relative(1.0, 0.0)),
            ),
        ).toImmutableList()
    )

    enum class ColorMode(val colors: List<Int>) {

        ACCOR(
            colors = listOf(
                0xFFAECE,
                0xA5F1E5,
                0xB7CB1D,
                0xFCFF5A,
                AccorColor.Raw.Gold61.toArgb(),
                0xDDB969,
            )
        ),
        GOLD(
            listOf(
                AccorColor.Raw.Gold61.toArgb(),
                0xDDB969,
                AccorColor.Raw.Yellow90.toArgb(),
                AccorColor.Raw.Yellow85.toArgb(),
            )
        ),
    }
}
