package com.accor.designsystem.compose.chevron

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.utils.flipHorizontallyIfRtl
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorChevron(
    modifier: Modifier = Modifier,
    mode: AccorChevronMode = AccorChevronMode.DEFAULT,
    testTagComponent: String,
) {
    AccorIcon(
        modifier = modifier
            .size(16.dp)
            .then(mode.background())
            .flipHorizontallyIfRtl(),
        imageVector = Icons.Filled.ChevronRight,
        tint = mode.tintColor(),
        contentDescription = null,
        testTagComponent = testTagComponent,
    )
}

enum class AccorChevronMode(
    val background: @Composable () -> Modifier,
    val tintColor: @Composable () -> Color,
) {

    DEFAULT(
        background = {
            Modifier.background(
                color = AccorColor.NewColors.SurfaceContainerHigh,
                shape = CircleShape,
            )
        },
        tintColor = {
            AccorColor.NewColors.OnSurfaceLow
        },
    ),
    ALPHA(
        background = {
            Modifier
                .background(
                    color = Color.White.copy(alpha = 0.5f),
                    shape = CircleShape,
                )
                .background(
                    color = Color.Black.copy(alpha = 0.2f),
                    shape = CircleShape,
                )
        },
        tintColor = {
            AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
        },
    ),
    PRIMARY(
        background = {
            Modifier
                .background(
                    color = AccorColor.NewColors.PrimaryContainerHigh,
                    shape = CircleShape,
                )
        },
        tintColor = {
            AccorColor.NewColors.OnPrimaryContainer
        },
    ),
    ACCENT(
        background = {
            Modifier
                .background(
                    color = AccorColor.NewColors.AccentContainerHigh,
                    shape = CircleShape,
                )
        },
        tintColor = {
            AccorColor.NewColors.OnAccentContainer
        },
    )
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            AccorChevron(
                mode = AccorChevronMode.ALPHA,
                testTagComponent = "",
            )
            AccorChevron(
                mode = AccorChevronMode.DEFAULT,
                testTagComponent = "",
            )
            AccorChevron(
                mode = AccorChevronMode.PRIMARY,
                testTagComponent = "",
            )
            AccorChevron(
                mode = AccorChevronMode.ACCENT,
                testTagComponent = "",
            )
        }
    }
}
