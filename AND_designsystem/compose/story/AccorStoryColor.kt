package com.accor.designsystem.compose.story

import androidx.compose.runtime.Composable
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow

object AccorStoryColor {

    val Stepper
        @Composable
        get() = AccorColor.getColor(light = AccorColor.Raw.Stratos2, dark = OnLoyaltyContainerLow)
    val LogoOutline
        @Composable
        get() = AccorColor.Raw.NavalGrey96
    val LogoBackground
        @Composable
        get() = AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
    val BackgroundTint
        @Composable
        get() = AccorColor.getColor(light = AccorColor.Raw.NavalGrey96, dark = AccorColor.Raw.NavalGrey24)
}
