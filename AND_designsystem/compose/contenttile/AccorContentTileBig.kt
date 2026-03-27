@file:Suppress("LongParameterList")

package com.accor.designsystem.compose.contenttile

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.aspectRatio.AccorAspectRatio
import com.accor.designsystem.compose.modifier.aspectRatio.accorAspectRatio
import com.accor.designsystem.compose.surface.AccorSurface
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.isDeviceMediumOrGreater

@Composable
fun AccorContentTileBig(
    modifier: Modifier = Modifier,
    mode: AccorContentTileBigMode,
    title: String,
    subtitle: String?,
    urlImageContent: String,
    testTagComponent: String,
    onClick: () -> Unit,
) {
    AccorTheme(isInDarkTheme = true) {
        AccorSurface(
            modifier = modifier.accorAspectRatio(
                ratio = if (isDeviceMediumOrGreater()) AccorAspectRatio.RATIO_16_9 else mode.imageRatio.ratio,
            ),
            shape = RoundedCornerShape(12.dp),
            elevation = 1.dp,
            onClick = onClick,
        ) {
            ImageContent(
                urlImageContent = urlImageContent,
                placeholder = painterResource(mode.imageRatio.placeholderResId),
                testTagComponent = testTagComponent,
            )
            Column(
                modifier = Modifier
                    .accorFillMaxSize()
                    .padding(16.dp),
            ) {
                if (mode is AccorContentTileBigMode.WithoutButton && mode.picto.isNotBlank()) {
                    IconContent(
                        urlPictoContent = mode.picto,
                        testTagComponent = testTagComponent,
                    )
                }
                Spacer(modifier = Modifier.weight(1F))

                if (!subtitle.isNullOrBlank()) {
                    AccorText(
                        text = AccorTextValue.String(
                            value = subtitle,
                            maxLines = 1,
                        ),
                        style = AccorTextStyle.Chip(
                            color = if (MaterialTheme.colors.isLight) AccorTextColor.OnInverse
                            else AccorTextColor.OnSurfaceHigh,
                        ),
                        testTagComponent = "${testTagComponent}Subtitle",
                    )
                }
                if (title.isNotBlank() && !subtitle.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                }
                if (title.isNotBlank()) {
                    AccorText(
                        text = AccorTextValue.String(
                            value = title,
                            maxLines = mode.titleMaxLines,
                        ),
                        style = AccorTextStyle.Title2,
                        testTagComponent = "${testTagComponent}Title",
                    )
                }
                mode.buttonText?.let { buttonText ->
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AccorText(
                            modifier = Modifier.alignByBaseline(),
                            text = AccorTextValue.String(buttonText),
                            style = AccorTextStyle.Cta(
                                color = AccorTextColor.OnSurfaceHigh,
                            ),
                            testTagComponent = "${testTagComponent}Button",
                        )
                        if (mode is AccorContentTileBigMode.WithButton) {
                            AccorIcon(
                                imageVector = Icons.Filled.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colors.onSurface,
                                testTagComponent = "${testTagComponent}Arrow",
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun IconContent(
    urlPictoContent: String,
    testTagComponent: String,
) {
    AccorImage(
        modifier = Modifier
            .size(70.dp, 40.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(Color.White),
        url = urlPictoContent,
        contentScale = ContentScale.Crop,
        contentDescription = null,
        testTagComponent = testTagComponent,
    )
}

@Composable
private fun ImageContent(
    urlImageContent: String,
    placeholder: Painter,
    testTagComponent: String,
) {
    val colorStart = Color.Black.copy(alpha = 0f)
    val colorEnd = Color.Black.copy(alpha = 0.6f)

    AccorImage(
        modifier = Modifier
            .accorFillMaxSize()
            .drawWithContent {
                drawContent()
                drawRect(Brush.verticalGradient(colors = listOf(colorStart, colorEnd)))
            },
        url = urlImageContent,
        placeholder = placeholder,
        contentScale = ContentScale.Crop,
        contentDescription = null,
        testTagComponent = testTagComponent,
    )
}

sealed class AccorContentTileBigMode(
    internal val imageRatio: ImageRatio,
    internal val titleMaxLines: Int,
    internal open val buttonText: String?,
    internal open val picto: String?,
) {

    enum class ImageRatio(
        val ratio: AccorAspectRatio,
        @DrawableRes
        val placeholderResId: Int,
    ) {

        RATIO_6_5(AccorAspectRatio.RATIO_6_5, R.drawable.placeholder_6_5),
        RATIO_3_2(AccorAspectRatio.RATIO_3_2, R.drawable.placeholder_3_2),
    }

    data class WithButton(override val buttonText: String) : AccorContentTileBigMode(
        imageRatio = ImageRatio.RATIO_6_5,
        titleMaxLines = 2,
        buttonText = buttonText,
        picto = null,
    )

    data class WithoutButton(override val picto: String) : AccorContentTileBigMode(
        imageRatio = ImageRatio.RATIO_3_2,
        titleMaxLines = 3,
        buttonText = null,
        picto = picto,
    )
}

@Preview(name = "AccorContentTileBig WithButton (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorContentTileBig WithButton (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorContentTileBigWithButtonPreview() {
    AccorTheme {
        AccorContentTileBig(
            title = "Ceci est un Titre",
            subtitle = "Ceci est un sous-titre",
            mode = AccorContentTileBigMode.WithButton(buttonText = "Button"),
            urlImageContent = "",
            testTagComponent = "",
            onClick = {},
        )
    }
}

@Preview(name = "AccorContentTileBig WithoutButton (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorContentTileBig WithoutButton (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorContentTileBigWithoutButtonPreview() {
    AccorTheme {
        AccorContentTileBig(
            title = "Ceci est un Titre",
            subtitle = "Ceci est un sous-titre",
            mode = AccorContentTileBigMode.WithoutButton(picto = ""),
            urlImageContent = "",
            testTagComponent = "",
            onClick = {},
        )
    }
}
