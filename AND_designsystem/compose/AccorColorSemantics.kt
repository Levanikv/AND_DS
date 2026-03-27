package com.accor.designsystem.compose

import androidx.compose.runtime.Composable
import com.accor.designsystem.compose.AccorColor.getColor

object AccorColorSemantics {

    val LoyaltyContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.RoyalBlue95, dark = AccorColorPrimitives.RoyalBlue45)
    val LoyaltyContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.RoyalBlue86, dark = AccorColorPrimitives.RoyalBlue86)
    val OnLoyaltyContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.RoyalBlue30, dark = AccorColorPrimitives.Grey100)
    val OnLoyaltyContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.RoyalBlue30, dark = AccorColorPrimitives.RoyalBlue30)
    val Loyalty
        @Composable
        get() = getColor(light = AccorColorPrimitives.RoyalBlue45, dark = AccorColorPrimitives.RoyalBlue75)
    val OnLoyalty
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.RoyalBlue5)
    val PrimaryContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Tropos98, dark = AccorColorPrimitives.Stratos2)
    val PrimaryContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Tropos94, dark = AccorColorPrimitives.Stratos13)
    val Primary
        @Composable
        get() = getColor(light = AccorColorPrimitives.Stratos2, dark = AccorColorPrimitives.Stratos96)
    val OnPrimary
        @Composable
        get() = getColor(light = AccorColorPrimitives.Tropos98, dark = AccorColorPrimitives.Stratos2)
    val OnPrimaryContainer
        @Composable
        get() = getColor(light = AccorColorPrimitives.Stratos13, dark = AccorColorPrimitives.Tropos94)
    val OutlinePrimaryHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Stratos2, dark = AccorColorPrimitives.Stratos96)
    val OutlinePrimaryLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Stratos75, dark = AccorColorPrimitives.Stratos60)
    val SecondaryContainer
        @Composable
        get() = getColor(light = AccorColorPrimitives.Tropos94, dark = AccorColorPrimitives.Tropos13)
    val OnSecondaryContainer
        @Composable
        get() = getColor(light = AccorColorPrimitives.Stratos13, dark = AccorColorPrimitives.Tropos98)
    val OutlineSecondary
        @Composable
        get() = getColor(light = AccorColorPrimitives.Tropos60, dark = AccorColorPrimitives.Tropos60)
    val AccentContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.ElectricBlue97, dark = AccorColorPrimitives.ElectricBlue10)
    val AccentContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.ElectricBlue85, dark = AccorColorPrimitives.ElectricBlue28)
    val OnAccentContainer
        @Composable
        get() = getColor(light = AccorColorPrimitives.ElectricBlue10, dark = AccorColorPrimitives.ElectricBlue97)
    val Accent
        @Composable
        get() = getColor(light = AccorColorPrimitives.ElectricBlue39, dark = AccorColorPrimitives.ElectricBlue70)
    val OnAccent
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.ElectricBlue10)
    val Surface
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.NavalGrey2)
    val SurfaceContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.NavalGrey8)
    val SurfaceContainerMid
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey98, dark = AccorColorPrimitives.NavalGrey14)
    val SurfaceContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey94, dark = AccorColorPrimitives.NavalGrey20)
    val OnSurfaceLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.NavalGrey40, dark = AccorColorPrimitives.Grey68)
    val OnSurfaceMid
        @Composable
        get() = getColor(light = AccorColorPrimitives.NavalGrey24, dark = AccorColorPrimitives.Grey80)
    val OnSurfaceHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.NavalGrey14, dark = AccorColorPrimitives.Grey98)
    val OutlineLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey87, dark = AccorColorPrimitives.NavalGrey40)
    val OutlineMid
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey72, dark = AccorColorPrimitives.NavalGrey60)
    val OutlineHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey58, dark = AccorColorPrimitives.NavalGrey96)
    val DangerContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Strawberry95, dark = AccorColorPrimitives.Raspberry12)
    val DangerContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Strawberry80, dark = AccorColorPrimitives.Raspberry39)
    val OnDangerContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Strawberry40, dark = AccorColorPrimitives.Raspberry95)
    val OnDangerContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Strawberry33, dark = AccorColorPrimitives.Raspberry82)
    val Danger
        @Composable
        get() = getColor(light = AccorColorPrimitives.Strawberry40, dark = AccorColorPrimitives.Strawberry40)
    val OnDanger
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.Strawberry95)
    val WarningContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Yellow97, dark = AccorColorPrimitives.Yellow97)
    val WarningContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Yellow90, dark = AccorColorPrimitives.Yellow90)
    val OnWarningContainer
        @Composable
        get() = getColor(light = AccorColorPrimitives.Yellow30, dark = AccorColorPrimitives.Yellow30)
    val Warning
        @Composable
        get() = getColor(light = AccorColorPrimitives.Yellow85, dark = AccorColorPrimitives.Yellow85)
    val OnWarning
        @Composable
        get() = getColor(light = AccorColorPrimitives.NavalGrey2, dark = AccorColorPrimitives.NavalGrey2)
    val SuccessContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.PeacockGreen96, dark = AccorColorPrimitives.DuckGreen10)
    val SuccessContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.PeacockGreen75, dark = AccorColorPrimitives.DuckGreen36)
    val OnSuccessContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.PeacockGreen39, dark = AccorColorPrimitives.DuckGreen96)
    val OnSuccessContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.PeacockGreen30, dark = AccorColorPrimitives.DuckGreen80)
    val Success
        @Composable
        get() = getColor(light = AccorColorPrimitives.PeacockGreen39, dark = AccorColorPrimitives.PeacockGreen39)
    val OnSuccess
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.Grey100)
    val OfferContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Fuchsia96, dark = AccorColorPrimitives.Fuchsia96)
    val OfferContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Fuchsia76, dark = AccorColorPrimitives.Fuchsia20)
    val OnOfferContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.Fuchsia40, dark = AccorColorPrimitives.Fuchsia40)
    val OnOfferContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.Fuchsia28, dark = AccorColorPrimitives.Grey100)
    val Offer
        @Composable
        get() = getColor(light = AccorColorPrimitives.Fuchsia40, dark = AccorColorPrimitives.Fuchsia76)
    val OnOffer
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.Fuchsia10)
    val EcoContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.LimeGreen95, dark = AccorColorPrimitives.LimeGreen95)
    val EcoContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.LimeGreen75, dark = AccorColorPrimitives.LimeGreen75)
    val OnEcoContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.LimeGreen45, dark = AccorColorPrimitives.LimeGreen45)
    val OnEcoContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.LimeGreen28, dark = AccorColorPrimitives.LimeGreen28)
    val Eco
        @Composable
        get() = getColor(light = AccorColorPrimitives.LimeGreen45, dark = AccorColorPrimitives.LimeGreen45)
    val OnEco
        @Composable
        get() = getColor(light = AccorColorPrimitives.Grey100, dark = AccorColorPrimitives.Grey100)
    val FamilyContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow98, dark = AccorColorPrimitives.PopYellow15)
    val FamilyContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow98, dark = AccorColorPrimitives.PopYellow98)
    val OnFamilyContainerLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow15, dark = AccorColorPrimitives.PopYellow98)
    val OnFamilyContainerHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow15, dark = AccorColorPrimitives.PopYellow15)
    val Family
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow97, dark = AccorColorPrimitives.PopYellow97)
    val OnFamily
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow15, dark = AccorColorPrimitives.PopYellow15)
    val OutlineFamily
        @Composable
        get() = getColor(light = AccorColorPrimitives.PopYellow15, dark = AccorColorPrimitives.PopYellow98)
    val Link
        @Composable
        get() = getColor(light = AccorColorPrimitives.Tropos36, dark = AccorColorPrimitives.Tropos74)
    val OverlayLow
        @Composable
        get() = getColor(light = AccorColorPrimitives.AlphaNavalGrey30, dark = AccorColorPrimitives.AlphaNavalGrey30)
    val OverlayMid
        @Composable
        get() = getColor(light = AccorColorPrimitives.AlphaNavalGrey54, dark = AccorColorPrimitives.AlphaNavalGrey54)
    val OverlayHigh
        @Composable
        get() = getColor(light = AccorColorPrimitives.AlphaNavalGrey70, dark = AccorColorPrimitives.AlphaNavalGrey70)
    val OverlayMax
        @Composable
        get() = getColor(light = AccorColorPrimitives.AlphaNavalGrey90, dark = AccorColorPrimitives.AlphaNavalGrey90)
    val Classic
        @Composable
        get() = getColor(light = AccorColorPrimitives.Stratos2, dark = AccorColorPrimitives.Stratos2)
    val Silver
        @Composable
        get() = getColor(light = AccorColorPrimitives.Silver50, dark = AccorColorPrimitives.Silver50)
    val Gold
        @Composable
        get() = getColor(light = AccorColorPrimitives.Gold61, dark = AccorColorPrimitives.Gold61)
    val Platinum
        @Composable
        get() = getColor(light = AccorColorPrimitives.Platinum27, dark = AccorColorPrimitives.Platinum27)
    val Diamond
        @Composable
        get() = getColor(light = AccorColorPrimitives.Diamond76, dark = AccorColorPrimitives.Diamond76)
    val Limitless
        @Composable
        get() = getColor(light = AccorColorPrimitives.Limitless0, dark = AccorColorPrimitives.Limitless0)
}
