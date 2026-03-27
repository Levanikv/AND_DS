@file:Suppress("LongParameterList")

package com.accor.designsystem.compose.image

import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.allowHardware
import coil3.request.crossfade
import coil3.size.Size
import coil3.svg.SvgDecoder
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.DiningAndSpa
import com.accor.designsystem.core.compose.icons.Lock
import com.accor.designsystem.core.compose.icons.RoundedCheckSmall

@Composable
fun AccorImage(
    modifier: Modifier = Modifier,
    imageVector: ImageVector,
    contentDescription: String?,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: Float = DefaultAlpha,
    colorFilter: ColorFilter? = null,
    testTagComponent: String,
) {
    Image(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        imageVector = imageVector,
        contentDescription = contentDescription,
        alignment = alignment,
        contentScale = contentScale,
        alpha = alpha,
        colorFilter = colorFilter,
    )
}

@Composable
fun AccorImage(
    modifier: Modifier = Modifier,
    painter: Painter,
    contentDescription: String?,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: Float = DefaultAlpha,
    colorFilter: ColorFilter? = null,
    testTagComponent: String,
) {
    Image(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        painter = painter,
        contentDescription = contentDescription,
        alignment = alignment,
        contentScale = contentScale,
        alpha = alpha,
        colorFilter = colorFilter,
    )
}

@Composable
fun AccorImage(
    modifier: Modifier = Modifier,
    bitmap: ImageBitmap,
    contentDescription: String?,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: Float = DefaultAlpha,
    colorFilter: ColorFilter? = null,
    testTagComponent: String,
) {
    Image(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        bitmap = bitmap,
        contentDescription = contentDescription,
        alignment = alignment,
        contentScale = contentScale,
        alpha = alpha,
        colorFilter = colorFilter,
    )
}

@Composable
fun AccorImage(
    modifier: Modifier = Modifier,
    url: String?,
    placeholder: Painter = painterResource(R.drawable.placeholder_16_9),
    error: Painter? = placeholder,
    onSuccess: (() -> Unit)? = null,
    contentDescription: String?,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: Float = DefaultAlpha,
    colorFilter: ColorFilter? = null,
    testTagComponent: String,
) {
    AsyncImage(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        model = ImageRequest.Builder(LocalContext.current)
            .allowHardware(Build.VERSION.SDK_INT >= Build.VERSION_CODES.P)
            .data(url)
            .size(Size.ORIGINAL)
            .crossfade(true)
            .decoderFactory(SvgDecoder.Factory(useViewBoundsAsIntrinsicSize = false))
            .build(),
        placeholder = placeholder,
        error = error,
        onSuccess = { _ -> onSuccess?.invoke() },
        contentDescription = contentDescription,
        alignment = alignment,
        contentScale = contentScale,
        alpha = alpha,
        colorFilter = colorFilter,
    )
}

@Composable
fun AccorImage(
    modifier: Modifier = Modifier,
    primaryImageVector: ImageVector,
    primaryImageContentScale: ContentScale = ContentScale.Fit,
    primaryImageAlignment: Alignment = Alignment.Center,
    primaryImageColorFilter: ColorFilter? = null,
    secondaryImageVector: ImageVector? = null,
    secondaryIconBackgroundColor: Color? = null,
    secondaryIconColorFilter: Color = AccorColor.contentAccorColorFor(
        secondaryIconBackgroundColor ?: AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow),
    ),
    secondaryIconMode: AccorImageSecondaryIconMode = AccorImageSecondaryIconMode.BIG,
    secondaryIconBorderColor: Color? = AccorColor.NewColors.Surface,
    secondaryIconAlignment: Alignment = secondaryIconMode.alignment,
    contentDescription: String?,
    alpha: Float = DefaultAlpha,
    testTagComponent: String,
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Box {
            Image(
                modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
                imageVector = primaryImageVector,
                contentDescription = contentDescription,
                alignment = primaryImageAlignment,
                contentScale = primaryImageContentScale,
                alpha = alpha,
                colorFilter = primaryImageColorFilter,
            )
            if (secondaryImageVector != null || secondaryIconBackgroundColor != null) {
                Box(
                    modifier = Modifier
                        .align(secondaryIconAlignment)
                        .size(secondaryIconMode.size + secondaryIconMode.borderWidth + 1.dp)
                        .onlyIfNotNull(secondaryIconBorderColor) { borderColor ->
                            border(
                                width = secondaryIconMode.borderWidth,
                                color = borderColor,
                                shape = CircleShape,
                            )
                        }
                        .onlyIfNotNull(secondaryIconBackgroundColor) { backgroundColor ->
                            padding(1.dp)
                                .background(
                                    color = backgroundColor,
                                    shape = CircleShape,
                                )
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    if (secondaryImageVector != null) {
                        Image(
                            modifier = Modifier
                                .size(secondaryIconMode.size)
                                .accorTestTag(
                                    type = AccorTestTag.Type.Image,
                                    component = "${testTagComponent}SecondaryIcon",
                                ),
                            imageVector = secondaryImageVector,
                            contentDescription = null,
                            alpha = alpha,
                            colorFilter = ColorFilter.tint(secondaryIconColorFilter),
                        )
                    }
                }
            }
        }
    }
}

enum class AccorImageSecondaryIconMode(
    val size: Dp,
    val alignment: Alignment,
    val borderWidth: Dp,
) {

    EXTRA_SMALL(
        size = 8.dp,
        alignment = BiasAlignment(horizontalBias = 1.5f, verticalBias = -1.2f),
        borderWidth = 1.5.dp,
    ),
    SMALL(
        size = 12.dp,
        alignment = BiasAlignment(horizontalBias = 1.2f, verticalBias = -1f),
        borderWidth = 1.5.dp,
    ),
    BIG(
        size = 24.dp,
        alignment = BiasAlignment(horizontalBias = 2f, verticalBias = -1.15f),
        borderWidth = 1.5.dp,
    ),
}

@ThemePreviews
@Composable
fun Preview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(all = 16.dp)
        ) {
            AccorImage(
                modifier = Modifier
                    .size(48.dp)
                    .background(AccorColor.NewColors.SurfaceContainerHigh, shape = CircleShape)
                    .padding(all = 8.dp),
                primaryImageVector = AccorIcons.DiningAndSpa,
                primaryImageColorFilter = ColorFilter.tint(
                    AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
                ),
                contentDescription = null,
                secondaryImageVector = AccorIcons.Lock,
                secondaryIconMode = AccorImageSecondaryIconMode.BIG,
                secondaryIconBackgroundColor = AccorColor.NewColors.Primary,
                secondaryIconColorFilter = Color.White,
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(4.dp))
            AccorImage(
                modifier = Modifier
                    .size(48.dp)
                    .background(AccorColor.NewColors.Loyalty, shape = CircleShape)
                    .padding(all = 8.dp),
                primaryImageVector = AccorIcons.DiningAndSpa,
                primaryImageColorFilter = ColorFilter.tint(
                    AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
                ),
                contentDescription = null,
                secondaryIconMode = AccorImageSecondaryIconMode.SMALL,
                secondaryIconBackgroundColor = AccorColor.NewColors.Danger,
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(4.dp))
            AccorImage(
                modifier = Modifier
                    .size(48.dp)
                    .background(AccorColor.NewColors.SurfaceContainerHigh, shape = CircleShape)
                    .padding(all = 8.dp),
                primaryImageVector = AccorIcons.DiningAndSpa,
                primaryImageColorFilter = ColorFilter.tint(
                    AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
                ),
                contentDescription = null,
                secondaryImageVector = AccorIcons.RoundedCheckSmall,
                secondaryIconMode = AccorImageSecondaryIconMode.SMALL,
                secondaryIconBackgroundColor = AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow),
                secondaryIconColorFilter = Color.Green,
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(4.dp))
            AccorImage(
                modifier = Modifier
                    .size(24.dp)
                    .background(AccorColor.NewColors.SurfaceContainerMid, shape = CircleShape)
                    .padding(all = 4.dp),
                primaryImageVector = AccorIcons.DiningAndSpa,
                primaryImageColorFilter = ColorFilter.tint(OnInverse),
                contentDescription = null,
                secondaryImageVector = AccorIcons.RoundedCheckSmall,
                secondaryIconMode = AccorImageSecondaryIconMode.EXTRA_SMALL,
                secondaryIconBackgroundColor = OnInverse,
                secondaryIconColorFilter = Color.Green,
                testTagComponent = "",
            )
        }
    }
}
