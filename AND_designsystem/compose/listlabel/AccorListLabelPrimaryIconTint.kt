package com.accor.designsystem.compose.listlabel

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow

enum class AccorListLabelPrimaryIconTint {

    DEFAULT {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Primary

        @Composable
        override fun getBackgroundColor(): Color? = null
    },
    FOCUS {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Link

        @Composable
        override fun getBackgroundColor(): Color? = null
    },
    WARNING {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Warning

        @Composable
        override fun getBackgroundColor(): Color? = null
    },
    SUCCESS {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Success

        @Composable
        override fun getBackgroundColor(): Color? = null
    },
    DANGER {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Danger

        @Composable
        override fun getBackgroundColor(): Color? = null
    },
    INVERSE {

        @Composable
        override fun getColor(): Color = AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)

        @Composable
        override fun getBackgroundColor(): Color = AccorColor.getColor(
            light = AccorColor.NewColors.Primary,
            dark = AccorColor.NewColors.AllLoyalty,
        )
    },
    LOYALTY {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Loyalty

        @Composable
        override fun getBackgroundColor(): Color? = null
    },
    BRAND {

        @Composable
        override fun getColor(): Color = AccorColor.NewColors.Primary

        @Composable
        override fun getBackgroundColor(): Color = AccorColor.NewColors.SurfaceContainerMid
    },
    UNSPECIFIED {

        @Composable
        override fun getColor(): Color = Color.Unspecified

        @Composable
        override fun getBackgroundColor(): Color = AccorColor.NewColors.SurfaceContainerMid
    },
    ;

    @Composable
    abstract fun getColor(): Color

    @Composable
    abstract fun getBackgroundColor(): Color?
}

enum class AccorListLabelPrimaryIconMode(val size: DpSize) {
    DEFAULT_SMALL(DpSize(width = 24.dp, height = 24.dp)),
    DEFAULT_BIG(DpSize(width = 40.dp, height = 40.dp)),
    DEFAULT_BIG_LARGE(DpSize(width = Dp.Unspecified, height = 58.dp)),
    WITH_BACKGROUND(DpSize(width = 36.dp, height = 36.dp)),
}
