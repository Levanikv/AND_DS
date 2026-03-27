package com.accor.designsystem.compose.contexthelper

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.chevron.AccorChevron
import com.accor.designsystem.compose.chevron.AccorChevronMode
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.loyalty.StatusPointsUnknown
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import com.accor.translations.R
import kotlin.math.pow
import kotlin.math.sqrt

@Composable
fun AccorContextHelper(
    modifier: Modifier = Modifier,
    message: String,
    messageStyle: AccorTextStyle = AccorTextStyle.CaptionStrong(color = AccorTextColor.OnInverse),
    accorContextHelperImageMode: AccorContextHelperImageMode?,
    configuration: AccorContextHelperConfiguration = AccorContextHelperConfiguration(),
    testTagComponent: String,
    onClick: () -> Unit,
) {
    AccorTheme(isInDarkTheme = false) {
        val infiniteTransition = rememberInfiniteTransition(label = "infiniteTransition")
        val rotationOnlyOne by rememberAnimatable(0f)
        val rotationInfinite by infiniteTransition.animateFloat(
            initialValue = 0F,
            targetValue = 360F,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = configuration.rotationDuration,
                    easing = LinearEasing,
                ),
                repeatMode = RepeatMode.Restart,
            ),
            label = "rotation"
        )
        val brush = Brush.sweepGradient(configuration.colors)
        val shape = RoundedCornerShape(
            topEnd = configuration.cornerRadius,
            bottomStart = configuration.cornerRadius,
            bottomEnd = configuration.cornerRadius,
        )

        LaunchedEffect(true) {
            rotationOnlyOne.snapTo(0F)
            rotationOnlyOne.accorAnimateTo(
                targetValue = 360F,
                animationSpec = tween(
                    durationMillis = configuration.rotationDuration,
                    delayMillis = 500,
                    easing = LinearEasing,
                ),
            )
        }

        Box(
            modifier = modifier
                .accorTestTag(type = AccorTestTag.Type.View, component = testTagComponent)
                .accorFillMaxWidth()
                .wrapContentSize()
                .clip(shape)
                .accorAnimateBehind(
                    rotation = if (configuration.infiniteColorAnimation) rotationInfinite else rotationOnlyOne.value,
                    brush = brush,
                )
                .padding(configuration.borderWidth),
        ) {
            Row(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .clip(
                        RoundedCornerShape(
                            topEnd = configuration.cornerRadius - 1.dp,
                            bottomStart = configuration.cornerRadius - 1.dp,
                            bottomEnd = configuration.cornerRadius - 1.dp,
                        )
                    )
                    .clickable { onClick() }
                    .background(color = AccorColor.NewColors.Primary)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                accorContextHelperImageMode?.let {
                    val imageModifier = when (val background = accorContextHelperImageMode.background) {
                        AccorContextHelperImageMode.Custom.BackgroundMode.PRIMARY -> Modifier.background(
                            color = background.getBackgroundColor(),
                            shape = background.getBackgroundShape(),
                        )

                        null -> Modifier
                    }.padding(12.dp)

                    AccorImage(
                        modifier = imageModifier,
                        imageVector = it.icon,
                        colorFilter = accorContextHelperImageMode.colorMode?.let { color ->
                            ColorFilter.tint(color.getIconTint())
                        },
                        contentDescription = null,
                        testTagComponent = "${testTagComponent}Logo",
                    )
                }
                AccorText(
                    modifier = Modifier.weight(1F),
                    text = AccorTextValue.String(message),
                    style = messageStyle,
                    testTagComponent = "${testTagComponent}Message"
                )
                AccorChevron(
                    mode = AccorChevronMode.ALPHA,
                    testTagComponent = "${testTagComponent}Chevron",
                )
            }
        }
    }
}

private fun Modifier.accorAnimateBehind(rotation: Float, brush: Brush): Modifier =
    this
        .drawBehind {
            rotate(
                degrees = rotation
            ) {
                val diagonale = sqrt(
                    size.width
                        .toDouble()
                        .pow(2.0)
                        + size.height
                        .toDouble()
                        .pow(2.0)
                ).toFloat()
                drawRect(
                    brush = brush,
                    size = Size(
                        width = diagonale,
                        height = diagonale
                    ),
                    topLeft = Offset(
                        x = -(diagonale - size.width) / 2,
                        y = -(diagonale - size.height) / 2,
                    )
                )
            }
        }

data class AccorContextHelperConfiguration(
    val colors: List<Color> = listOf(
        Color(COLOR1),
        Color(COLOR2),
        Color(COLOR3),
        Color(COLOR4),
        Color(COLOR1),
    ),
    val rotationDuration: Int = ROTATION_DURATION,
    val borderWidth: Dp = BORDER_SIZE.dp,
    val cornerRadius: Dp = ROUND_CORNER.dp,
    val infiniteColorAnimation: Boolean = true,
)

private const val COLOR1 = 0xFFF19778
private const val COLOR2 = 0xFFED5A8A
private const val COLOR3 = 0xFFF4DB6D
private const val COLOR4 = 0xFFFAFC5A
private const val ROTATION_DURATION = 2000
private const val BORDER_SIZE = 2
private const val ROUND_CORNER = 16

sealed class AccorContextHelperImageMode(
    open val icon: ImageVector,
    open val background: Custom.BackgroundMode?,
    open val colorMode: Custom.ColorMode?,
) {

    data class Default(
        override val icon: ImageVector,
    ) : AccorContextHelperImageMode(icon, null, null)

    data class Custom(
        override val icon: ImageVector,
        override val background: BackgroundMode?,
        override val colorMode: ColorMode?,
    ) : AccorContextHelperImageMode(
        icon = icon,
        background = background,
        colorMode = colorMode,
    ) {
        enum class ColorMode {
            INVERSE;

            @Composable
            fun getIconTint() = when (this) {
                INVERSE -> AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
            }
        }

        enum class BackgroundMode {
            PRIMARY;

            @Composable
            fun getBackgroundColor() = when (this) {
                PRIMARY -> AccorColor.Raw.Stratos24
            }

            fun getBackgroundShape() = when (this) {
                PRIMARY -> CircleShape
            }
        }
    }
}

@Composable
@AccorPreviews
private fun Preview() {
    AccorTheme {
        AccorContextHelper(
            message = stringResource(R.string.dashboard_expiration_alerting_progression_title, "Manu", "Gold"),
            accorContextHelperImageMode = AccorContextHelperImageMode.Default(AccorIcons.StatusPointsUnknown),
            testTagComponent = "",
            onClick = {},
        )
    }
}
