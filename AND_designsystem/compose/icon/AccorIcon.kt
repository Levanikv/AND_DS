@file:Suppress("LongParameterList")

package com.accor.designsystem.compose.icon

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.preview.ThemePreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.DiningAndSpa

@Composable
fun AccorIcon(
    modifier: Modifier = Modifier,
    imageVector: ImageVector,
    contentDescription: String?,
    tint: Color = LocalContentColor.current,
    testTagComponent: String,
) {
    Icon(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        imageVector = imageVector,
        contentDescription = contentDescription,
        tint = tint,
    )
}

@Composable
fun AccorIcon(
    modifier: Modifier = Modifier,
    painter: Painter,
    contentDescription: String?,
    tint: Color = LocalContentColor.current,
    testTagComponent: String,
) {
    Icon(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        painter = painter,
        contentDescription = contentDescription,
        tint = tint,
    )
}

@Composable
fun AccorIcon(
    modifier: Modifier = Modifier,
    bitmap: ImageBitmap,
    contentDescription: String?,
    tint: Color = LocalContentColor.current,
    testTagComponent: String,
) {
    Icon(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent),
        bitmap = bitmap,
        contentDescription = contentDescription,
        tint = tint,
    )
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
            AccorIcon(
                modifier = Modifier
                    .background(AccorColor.NewColors.SurfaceContainerHigh, shape = CircleShape)
                    .padding(all = 8.dp),
                imageVector = AccorIcons.DiningAndSpa,
                contentDescription = null,
                tint = AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(16.dp))
            AccorIcon(
                modifier = Modifier
                    .background(AccorColor.NewColors.SurfaceContainerHigh, shape = CircleShape)
                    .padding(all = 8.dp),
                painter = painterResource(R.drawable.ic_view_360),
                contentDescription = null,
                tint = AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow),
                testTagComponent = "",
            )
        }
    }
}
