package com.accor.designsystem.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Unspecified
import com.accor.designsystem.compose.AccorColor.NewColors.AllLoyalty
import com.accor.designsystem.compose.AccorColor.NewColors.Loyalty
import com.accor.designsystem.compose.AccorColor.NewColors.Offer

enum class PriceColorWrapper {
    BRAND {

        @Composable
        override fun getRatePriceColor(): Color = AllLoyalty

        @Composable
        override fun getPriceTextColor(): Color = AllLoyalty
    },

    OFFER {

        @Composable
        override fun getRatePriceColor(): Color = Offer

        @Composable
        override fun getPriceTextColor(): Color = Offer
    },

    MARKETING {

        @Composable
        override fun getRatePriceColor(): Color = Loyalty

        @Composable
        override fun getPriceTextColor(): Color = Loyalty
    },

    UNSPECIFIED {

        @Composable
        override fun getRatePriceColor(): Color = Unspecified

        @Composable
        override fun getPriceTextColor(): Color = Unspecified
    };

    @Composable
    abstract fun getRatePriceColor(): Color

    @Composable
    abstract fun getPriceTextColor(): Color
}
