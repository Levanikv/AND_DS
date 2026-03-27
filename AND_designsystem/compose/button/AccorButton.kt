@file:Suppress("LongParameterList", "LongMethod", "TooManyFunctions")

package com.accor.designsystem.compose.button

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.IconSize
import androidx.compose.material3.ButtonDefaults.IconSpacing
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.OnSafeClick
import com.accor.designsystem.compose.utils.getBottom
import com.accor.designsystem.compose.utils.getEnd
import com.accor.designsystem.compose.utils.getStart
import com.accor.designsystem.compose.utils.getTop
import com.accor.designsystem.compose.utils.isInPreviewMode
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import com.accor.translations.R

@Composable
internal fun AccorButton(
    modifier: Modifier,
    minWidth: Dp,
    minHeight: Dp,
    contentPadding: PaddingValues,
    text: String,
    textStyle: TextStyle,
    icon: ImageVector?,
    iconSize: Dp,
    iconSpacing: Dp,
    isEnabled: Boolean,
    isLoading: Boolean = false,
    loadingColor: Color,
    colors: ButtonColors,
    backgroundColor: Color?,
    border: BorderStroke? = null,
    maxLines: Int,
    contentDescription: String,
    testTagComponent: String,
    interactionSource: MutableInteractionSource,
    onClick: () -> Unit,
) {
    val onSafeClick = remember { OnSafeClick() }
    val buttonBorder: BorderStroke?
    if (isLoading) {
        val transition = rememberInfiniteTransition(label = "LoadingBorderTransition")
        val loadingBorderColorFraction by transition.animateFloat(
            initialValue = 1F,
            targetValue = 0F,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1400, delayMillis = 600),
                repeatMode = RepeatMode.Restart,
            ),
            label = "LoadingBorderColorFraction",
        )
        val loadingBorderCenter by transition.animateFloat(
            initialValue = 1500F,
            targetValue = -1500F,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2000),
                repeatMode = RepeatMode.Restart,
            ),
            label = "LoadingBorderCenter",
        )
        buttonBorder = if (backgroundColor == null) {
            BorderStroke(
                width = 1.dp,
                brush = Brush.sweepGradient(
                    center = Offset(x = loadingBorderCenter, y = 0F),
                    colors = listOf(
                        lerp(loadingColor.copy(alpha = 0F), loadingColor, loadingBorderColorFraction),
                        lerp(loadingColor, loadingColor.copy(alpha = 0F), loadingBorderColorFraction),
                        lerp(loadingColor.copy(alpha = 0F), loadingColor, loadingBorderColorFraction),
                    ),
                ),
            )
        } else {
            null
        }
    } else {
        buttonBorder = border
    }

    Button(
        modifier = modifier
            .defaultMinSize(minWidth = minWidth, minHeight = minHeight)
            .accorTestTag(type = AccorTestTag.Type.Button, component = testTagComponent),
        enabled = isEnabled,
        shape = AccorShapes.button,
        colors = colors,
        border = buttonBorder,
        elevation = ButtonDefaults.buttonElevation(),
        contentPadding = contentPadding,
        interactionSource = interactionSource,
        onClick = { onSafeClick.onClick(onClick) },
    ) {
        Content(
            text = text,
            contentDescription = contentDescription,
            testTagComponent = testTagComponent,
            icon = icon,
            iconSize = iconSize,
            iconSpacing = iconSpacing,
            textStyle = textStyle,
            isLoading = isLoading,
            loadingColor = loadingColor,
            loadingStartPadding = (contentPadding.getEnd() - contentPadding.getStart()).coerceAtLeast(0.dp),
            maxLines = maxLines,
        )
    }
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    text: String,
    contentDescription: String,
    testTagComponent: String,
    icon: ImageVector?,
    iconSize: Dp,
    iconSpacing: Dp,
    textStyle: TextStyle,
    isLoading: Boolean,
    loadingColor: Color,
    loadingStartPadding: Dp,
    maxLines: Int = Int.MAX_VALUE,
) {
    val context = LocalContext.current
    val alpha by animateFloatAsState(targetValue = if (isLoading) 0F else 1F, label = "Alpha")

    Box(
        modifier = modifier.accorClearAndSetSemantics {
            this.liveRegion = LiveRegionMode.Assertive
            this.contentDescription = if (isLoading) context.getString(R.string.common_loading_accessibility)
            else contentDescription
        },
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier.graphicsLayer { this.alpha = alpha },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(iconSpacing),
        ) {
            if (icon != null) {
                Icon(
                    modifier = Modifier.size(iconSize),
                    imageVector = icon,
                    contentDescription = null,
                )
            }
            AccorText(
                text = AccorTextValue.String(value = text, textAlign = TextAlign.Center, maxLines = maxLines),
                style = AccorTextStyle.Custom(
                    textStyle.copy(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                ),
                testTagComponent = testTagComponent,
            )
        }
        AnimatedVisibility(visible = isLoading) {
            Row {
                if (icon != null) Spacer(modifier = Modifier.width(loadingStartPadding))

                if (isInPreviewMode()) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(iconSize)
                            .padding(2.dp),
                        color = loadingColor,
                        strokeWidth = 1.dp,
                        progress = { 0.66f },
                    )
                } else {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(iconSize)
                            .padding(2.dp),
                        color = loadingColor,
                        strokeWidth = 1.dp,
                    )
                }
            }
        }
    }
}

enum class AccorButtonSizeMode(
    val minWidth: Dp,
    val minHeight: Dp,
    val iconSize: Dp,
    val iconSpacing: Dp,
) {

    DEFAULT(
        minWidth = ButtonDefaults.MinWidth,
        minHeight = ButtonDefaults.MinHeight,
        iconSize = IconSize,
        iconSpacing = IconSpacing,
    ),
    SMALL(
        minWidth = 36.dp,
        minHeight = 28.dp,
        iconSize = 16.dp,
        iconSpacing = 4.dp,
    );

    @Composable
    fun getContentPadding(hasIcon: Boolean): PaddingValues = when (this) {
        DEFAULT -> PaddingValues(
            start = if (hasIcon) 16.dp else ButtonDefaults.ContentPadding.getStart(),
            top = ButtonDefaults.ContentPadding.getTop(),
            end = ButtonDefaults.ContentPadding.getEnd(),
            bottom = ButtonDefaults.ContentPadding.getBottom(),
        )

        SMALL -> PaddingValues(
            start = if (hasIcon) 8.dp else 12.dp,
            top = 6.dp,
            end = 12.dp,
            bottom = 6.dp,
        )
    }
}

enum class AccorButtonTextLinkSizeMode(
    val minWidth: Dp,
    val minHeight: Dp,
    val iconSize: Dp,
    val iconSpacing: Dp,
) {

    DEFAULT(
        minWidth = 48.dp,
        minHeight = 36.dp,
        iconSize = IconSize,
        iconSpacing = IconSpacing,
    ),
    SMALL(
        minWidth = 36.dp,
        minHeight = 28.dp,
        iconSize = 16.dp,
        iconSpacing = 4.dp,
    );

    @Composable
    fun getContentPadding(hasIcon: Boolean): PaddingValues = when (this) {
        DEFAULT -> PaddingValues(
            start = if (hasIcon) 8.dp else 12.dp,
            top = ButtonDefaults.ContentPadding.getTop(),
            end = 12.dp,
            bottom = ButtonDefaults.ContentPadding.getBottom(),
        )

        SMALL -> PaddingValues(
            start = if (hasIcon) 4.dp else 8.dp,
            top = 6.dp,
            end = 8.dp,
            bottom = 6.dp,
        )
    }
}
