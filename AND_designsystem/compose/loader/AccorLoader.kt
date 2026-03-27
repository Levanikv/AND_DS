package com.accor.designsystem.compose.loader

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.isInPreviewMode
import com.accor.designsystem.compose.utils.preview.ThemePreviews

@Composable
fun AccorLoader(
    modifier: Modifier = Modifier,
    strokeWidth: Dp = ProgressIndicatorDefaults.CircularStrokeWidth,
) {
    if (isInPreviewMode()) {
        CircularProgressIndicator(
            modifier = modifier,
            color = Primary,
            strokeWidth = strokeWidth,
            progress = { 0.7F },
        )
    } else {
        CircularProgressIndicator(
            modifier = modifier,
            color = Primary,
            strokeWidth = strokeWidth,
        )
    }
}

@ThemePreviews
@Composable
private fun Preview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background)
        ) {
            AccorLoader(
                modifier = Modifier
                    .accorFillMaxSize()
                    .wrapContentSize(),
            )
        }
    }
}
