package com.accor.designsystem.dam

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.DpSize
import com.accor.designsystem.R
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.utils.roundToPx

@Composable
fun DynamicMediaSizeAccorImage(
    modifier: Modifier = Modifier,
    url: String?,
    /**
     * Set the size on the image
     * and for the dynamic media configuration
     */
    size: DpSize,
    configuration: DynamicMedia.Configuration = DynamicMedia.Configuration(),
    placeholder: Painter = painterResource(R.drawable.placeholder_16_9),
    error: Painter? = placeholder,
    contentDescription: String?,
    alignment: Alignment = Alignment.Center,
    contentScale: ContentScale = ContentScale.Fit,
    alpha: Float = DefaultAlpha,
    colorFilter: ColorFilter? = null,
    testTagComponent: String,
) {
    AccorImage(
        modifier = modifier
            .size(size),
        painter = dynamicMediaPainter(
            imageUrl = url,
            configuration = configuration.copy(
                width = size.width.roundToPx(),
                height = size.height.roundToPx(),
            ),
            placeholder = placeholder,
            error = error,
        ),
        contentDescription = contentDescription,
        alignment = alignment,
        contentScale = contentScale,
        alpha = alpha,
        colorFilter = colorFilter,
        testTagComponent = testTagComponent,
    )
}
