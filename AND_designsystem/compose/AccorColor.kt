package com.accor.designsystem.compose

import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.accor.designsystem.compose.AccorColor.NewColors.AccentContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.LoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OfferContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceHigh
import com.accor.designsystem.compose.AccorColor.NewColors.SuccessContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.Surface
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerHigh
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorColor.NewColors.WarningContainerLow
import com.accor.designsystem.compose.AccorColor.Raw.AlphaNavalGrey30
import com.accor.designsystem.compose.AccorColor.Raw.AlphaNavalGrey5
import com.accor.designsystem.compose.AccorColor.Raw.AlphaNavalGrey54
import com.accor.designsystem.compose.AccorColor.Raw.AlphaNavalGrey70
import com.accor.designsystem.compose.AccorColor.Raw.AlphaNavalGrey90
import com.accor.designsystem.compose.AccorColor.Raw.Diamond76
import com.accor.designsystem.compose.AccorColor.Raw.DuckGreen10
import com.accor.designsystem.compose.AccorColor.Raw.DuckGreen36
import com.accor.designsystem.compose.AccorColor.Raw.DuckGreen70
import com.accor.designsystem.compose.AccorColor.Raw.DuckGreen80
import com.accor.designsystem.compose.AccorColor.Raw.DuckGreen96
import com.accor.designsystem.compose.AccorColor.Raw.ElectricBlue10
import com.accor.designsystem.compose.AccorColor.Raw.ElectricBlue28
import com.accor.designsystem.compose.AccorColor.Raw.ElectricBlue39
import com.accor.designsystem.compose.AccorColor.Raw.ElectricBlue70
import com.accor.designsystem.compose.AccorColor.Raw.ElectricBlue85
import com.accor.designsystem.compose.AccorColor.Raw.ElectricBlue97
import com.accor.designsystem.compose.AccorColor.Raw.Fuchsia10
import com.accor.designsystem.compose.AccorColor.Raw.Fuchsia20
import com.accor.designsystem.compose.AccorColor.Raw.Fuchsia28
import com.accor.designsystem.compose.AccorColor.Raw.Fuchsia40
import com.accor.designsystem.compose.AccorColor.Raw.Fuchsia76
import com.accor.designsystem.compose.AccorColor.Raw.Fuchsia96
import com.accor.designsystem.compose.AccorColor.Raw.Gold61
import com.accor.designsystem.compose.AccorColor.Raw.Grey100
import com.accor.designsystem.compose.AccorColor.Raw.Grey47
import com.accor.designsystem.compose.AccorColor.Raw.Grey58
import com.accor.designsystem.compose.AccorColor.Raw.Grey68
import com.accor.designsystem.compose.AccorColor.Raw.Grey72
import com.accor.designsystem.compose.AccorColor.Raw.Grey80
import com.accor.designsystem.compose.AccorColor.Raw.Grey87
import com.accor.designsystem.compose.AccorColor.Raw.Grey94
import com.accor.designsystem.compose.AccorColor.Raw.Grey98
import com.accor.designsystem.compose.AccorColor.Raw.LimeGreen28
import com.accor.designsystem.compose.AccorColor.Raw.LimeGreen45
import com.accor.designsystem.compose.AccorColor.Raw.LimeGreen75
import com.accor.designsystem.compose.AccorColor.Raw.LimeGreen95
import com.accor.designsystem.compose.AccorColor.Raw.Limitless0
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey14
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey2
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey20
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey24
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey40
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey60
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey8
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey96
import com.accor.designsystem.compose.AccorColor.Raw.PeacockGreen30
import com.accor.designsystem.compose.AccorColor.Raw.PeacockGreen39
import com.accor.designsystem.compose.AccorColor.Raw.PeacockGreen75
import com.accor.designsystem.compose.AccorColor.Raw.PeacockGreen96
import com.accor.designsystem.compose.AccorColor.Raw.Platinum27
import com.accor.designsystem.compose.AccorColor.Raw.PopYellow15
import com.accor.designsystem.compose.AccorColor.Raw.PopYellow97
import com.accor.designsystem.compose.AccorColor.Raw.PopYellow98
import com.accor.designsystem.compose.AccorColor.Raw.Raspberry12
import com.accor.designsystem.compose.AccorColor.Raw.Raspberry39
import com.accor.designsystem.compose.AccorColor.Raw.Raspberry82
import com.accor.designsystem.compose.AccorColor.Raw.Raspberry95
import com.accor.designsystem.compose.AccorColor.Raw.RoyalBlue30
import com.accor.designsystem.compose.AccorColor.Raw.RoyalBlue45
import com.accor.designsystem.compose.AccorColor.Raw.RoyalBlue5
import com.accor.designsystem.compose.AccorColor.Raw.RoyalBlue75
import com.accor.designsystem.compose.AccorColor.Raw.RoyalBlue86
import com.accor.designsystem.compose.AccorColor.Raw.RoyalBlue95
import com.accor.designsystem.compose.AccorColor.Raw.Silver50
import com.accor.designsystem.compose.AccorColor.Raw.Stratos13
import com.accor.designsystem.compose.AccorColor.Raw.Stratos2
import com.accor.designsystem.compose.AccorColor.Raw.Stratos24
import com.accor.designsystem.compose.AccorColor.Raw.Stratos60
import com.accor.designsystem.compose.AccorColor.Raw.Stratos75
import com.accor.designsystem.compose.AccorColor.Raw.Stratos96
import com.accor.designsystem.compose.AccorColor.Raw.Strawberry33
import com.accor.designsystem.compose.AccorColor.Raw.Strawberry40
import com.accor.designsystem.compose.AccorColor.Raw.Strawberry80
import com.accor.designsystem.compose.AccorColor.Raw.Strawberry95
import com.accor.designsystem.compose.AccorColor.Raw.Tropos13
import com.accor.designsystem.compose.AccorColor.Raw.Tropos36
import com.accor.designsystem.compose.AccorColor.Raw.Tropos60
import com.accor.designsystem.compose.AccorColor.Raw.Tropos74
import com.accor.designsystem.compose.AccorColor.Raw.Tropos94
import com.accor.designsystem.compose.AccorColor.Raw.Tropos98
import com.accor.designsystem.compose.AccorColor.Raw.Yellow30
import com.accor.designsystem.compose.AccorColor.Raw.Yellow85
import com.accor.designsystem.compose.AccorColor.Raw.Yellow90
import com.accor.designsystem.compose.AccorColor.Raw.Yellow97

@Suppress("MagicNumber")
object AccorColor {

    object NewColors {

        val AllLoyalty
            @Composable
            get() = getColor(light = Stratos13, dark = Stratos13)
        val Inverse
            @Composable
            get() = getColor(light = Grey47, dark = Grey87)
        val OnInverse
            @Composable
            get() = getColor(light = Grey100, dark = NavalGrey14)
        val OnInversePrimary
            @Composable
            get() = getColor(light = Stratos96, dark = Stratos24)
        val Primary
            @Composable
            get() = getColor(light = Stratos2, dark = Stratos96)
        val OnPrimary
            @Composable
            get() = getColor(light = Tropos98, dark = Stratos2)
        val PrimaryContainerLow
            @Composable
            get() = getColor(light = Tropos98, dark = Stratos2)
        val PrimaryContainerHigh
            @Composable
            get() = getColor(light = Tropos94, dark = Stratos13)
        val OnPrimaryContainer
            @Composable
            get() = getColor(light = Stratos13, dark = Tropos94)
        val SecondaryContainer
            @Composable
            get() = getColor(light = Tropos94, dark = Tropos13)
        val OnSecondaryContainer
            @Composable
            get() = getColor(light = Stratos13, dark = Tropos98)
        val Accent
            @Composable
            get() = getColor(light = ElectricBlue39, dark = ElectricBlue70)
        val OnAccent
            @Composable
            get() = getColor(light = Grey100, dark = ElectricBlue10)
        val AccentContainerLow
            @Composable
            get() = getColor(light = ElectricBlue97, dark = ElectricBlue10)
        val AccentContainerHigh
            @Composable
            get() = getColor(light = ElectricBlue85, dark = ElectricBlue28)
        val OnAccentContainer
            @Composable
            get() = getColor(light = ElectricBlue10, dark = ElectricBlue97)
        val Loyalty
            @Composable
            get() = getColor(light = RoyalBlue45, dark = RoyalBlue75)
        val OnLoyalty
            @Composable
            get() = getColor(light = Grey100, dark = RoyalBlue5)
        val LoyaltyContainerLow
            @Composable
            get() = getColor(light = RoyalBlue95, dark = RoyalBlue45)
        val OnLoyaltyContainerLow
            @Composable
            get() = getColor(light = RoyalBlue30, dark = Grey100)
        val LoyaltyContainerHigh
            @Composable
            get() = getColor(light = RoyalBlue86, dark = RoyalBlue86)
        val OnLoyaltyContainerHigh
            @Composable
            get() = getColor(light = RoyalBlue30, dark = RoyalBlue30)
        val Offer
            @Composable
            get() = getColor(light = Fuchsia40, dark = Fuchsia76)
        val OnOffer
            @Composable
            get() = getColor(light = Grey100, dark = Fuchsia10)
        val OfferContainerLow
            @Composable
            get() = getColor(light = Fuchsia96, dark = Fuchsia96)
        val OnOfferContainerLow
            @Composable
            get() = getColor(light = Fuchsia40, dark = Fuchsia40)
        val OfferContainerHigh
            @Composable
            get() = getColor(light = Fuchsia76, dark = Fuchsia20)
        val OnOfferContainerHigh
            @Composable
            get() = getColor(light = Fuchsia28, dark = Grey100)
        val Link
            @Composable
            get() = getColor(light = Tropos36, dark = Tropos74)
        val OnLink
            @Composable
            get() = getColor(light = Grey100, dark = ElectricBlue10)
        val Artwork
            @Composable
            get() = getColor(light = AlphaNavalGrey5, dark = AlphaNavalGrey5)
        val Danger
            @Composable
            get() = getColor(light = Strawberry40, dark = Strawberry40)
        val OnDanger
            @Composable
            get() = getColor(light = Grey100, dark = Strawberry95)
        val DangerContainerLow
            @Composable
            get() = getColor(light = Strawberry95, dark = Raspberry12)
        val OnDangerContainerLow
            @Composable
            get() = getColor(light = Strawberry40, dark = Raspberry95)
        val DangerContainerHigh
            @Composable
            get() = getColor(light = Strawberry80, dark = Raspberry39)
        val OnDangerContainerHigh
            @Composable
            get() = getColor(light = Strawberry33, dark = Raspberry82)
        val Success
            @Composable
            get() = getColor(light = PeacockGreen39, dark = PeacockGreen39)
        val OnSuccess
            @Composable
            get() = getColor(light = Grey100, dark = Grey100)
        val SuccessContainerLow
            @Composable
            get() = getColor(light = PeacockGreen96, dark = DuckGreen10)
        val OnSuccessContainerLow
            @Composable
            get() = getColor(light = PeacockGreen39, dark = DuckGreen96)
        val SuccessContainerHigh
            @Composable
            get() = getColor(light = PeacockGreen75, dark = DuckGreen36)
        val OnSuccessContainerHigh
            @Composable
            get() = getColor(light = PeacockGreen30, dark = DuckGreen80)
        val Warning
            @Composable
            get() = getColor(light = Yellow85, dark = Yellow85)
        val OnWarning
            @Composable
            get() = getColor(light = NavalGrey2, dark = NavalGrey2)
        val WarningContainerLow
            @Composable
            get() = getColor(light = Yellow97, dark = Yellow97)
        val WarningContainerHigh
            @Composable
            get() = getColor(light = Yellow90, dark = Yellow90)
        val OnWarningContainer
            @Composable
            get() = getColor(light = Yellow30, dark = Yellow30)
        val OutlineLow
            @Composable
            get() = getColor(light = Grey87, dark = NavalGrey40)
        val OutlineMid
            @Composable
            get() = getColor(light = Grey72, dark = NavalGrey60)
        val OutlineHigh
            @Composable
            get() = getColor(light = Grey58, dark = NavalGrey96)
        val OutlinePrimaryLow
            @Composable
            get() = getColor(light = Stratos75, dark = Stratos60)
        val OutlinePrimaryHigh
            @Composable
            get() = getColor(light = Stratos2, dark = Stratos96)
        val OutlineSecondary
            @Composable
            get() = getColor(light = Tropos60, dark = Tropos60)
        val OutlineFamily
            @Composable
            get() = getColor(light = PopYellow15, dark = PopYellow98)
        val OverlayLow
            @Composable
            get() = getColor(light = AlphaNavalGrey30, dark = AlphaNavalGrey30)
        val OverlayMid
            @Composable
            get() = getColor(light = AlphaNavalGrey54, dark = AlphaNavalGrey54)
        val OverlayHigh
            @Composable
            get() = getColor(light = AlphaNavalGrey70, dark = AlphaNavalGrey70)
        val OverlayMax
            @Composable
            get() = getColor(light = AlphaNavalGrey90, dark = AlphaNavalGrey90)
        val Surface
            @Composable
            get() = getColor(light = Grey100, dark = NavalGrey2)
        val OnSurfaceLow
            @Composable
            get() = getColor(light = NavalGrey40, dark = Grey68)
        val OnSurfaceMid
            @Composable
            get() = getColor(light = NavalGrey24, dark = Grey80)
        val OnSurfaceHigh
            @Composable
            get() = getColor(light = NavalGrey14, dark = Grey98)
        val SurfaceContainerLow
            @Composable
            get() = getColor(light = Grey100, dark = NavalGrey8)
        val SurfaceContainerMid
            @Composable
            get() = getColor(light = Grey98, dark = NavalGrey14)
        val SurfaceContainerHigh
            @Composable
            get() = getColor(light = Grey94, dark = NavalGrey20)
        val Eco
            @Composable
            get() = getColor(light = LimeGreen45, dark = LimeGreen45)
        val OnEco
            @Composable
            get() = getColor(light = Grey100, dark = Grey100)
        val EcoContainerLow
            @Composable
            get() = getColor(light = LimeGreen95, dark = LimeGreen95)
        val OnEcoContainerLow
            @Composable
            get() = getColor(light = LimeGreen45, dark = LimeGreen45)
        val EcoContainerHigh
            @Composable
            get() = getColor(light = LimeGreen75, dark = LimeGreen75)
        val OnEcoContainerHigh
            @Composable
            get() = getColor(light = LimeGreen28, dark = LimeGreen28)
        val Family
            @Composable
            get() = getColor(light = PopYellow97, dark = PopYellow97)
        val OnFamily
            @Composable
            get() = getColor(light = PopYellow15, dark = PopYellow15)
        val FamilyContainerLow
            @Composable
            get() = getColor(light = PopYellow98, dark = PopYellow15)
        val OnFamilyContainerLow
            @Composable
            get() = getColor(light = PopYellow15, dark = PopYellow98)
        val FamilyContainerHigh
            @Composable
            get() = getColor(light = PopYellow98, dark = PopYellow98)
        val OnFamilyContainerHigh
            @Composable
            get() = getColor(light = PopYellow15, dark = PopYellow15)
        val Classic
            @Composable
            get() = getColor(light = Stratos2, dark = Stratos2)
        val ClassicGradient
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(Stratos2, Color(0xFF37335C)),
                start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
                end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
            )
        val Silver
            @Composable
            get() = getColor(light = Silver50, dark = Silver50)
        val SilverGradient
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(Silver50, Color(0xFF919295)),
                start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
                end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
            )
        val Gold
            @Composable
            get() = getColor(light = Gold61, dark = Gold61)
        val GoldGradient
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(Gold61, Color(0xFFDDB969)),
                start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
                end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
            )
        val Platinum
            @Composable
            get() = getColor(light = Platinum27, dark = Platinum27)
        val PlatinumGradient
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(Platinum27, Color(0xFF6A6F76)),
                start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
                end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
            )
        val Diamond
            @Composable
            get() = getColor(light = Diamond76, dark = Diamond76)
        val DiamondGradient
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(Diamond76, Color(0xFFC8C8C8)),
                start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
                end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
            )
        val Limitless
            @Composable
            get() = getColor(light = Limitless0, dark = Limitless0)
        val LimitlessGradient
            @Composable
            get() = Brush.linearGradient(
                colors = listOf(Limitless0, Color(0xFF3B2F28)),
                start = Offset(x = 0F, y = Float.POSITIVE_INFINITY),
                end = Offset(x = Float.POSITIVE_INFINITY, y = 0F),
            )
    }

    object Palette {

        val lightMaterialColor by lazy {
            lightColors(
                primary = Stratos2,
                primaryVariant = Stratos13,
                onPrimary = Grey100,
                secondary = DuckGreen36,
                secondaryVariant = RoyalBlue30,
                onSecondary = Grey100,
                background = Grey100,
                onBackground = NavalGrey14,
                surface = Grey100,
                onSurface = NavalGrey14,
                error = Raspberry95,
                onError = NavalGrey14,
            )
        }
        val darkMaterialColor by lazy {
            darkColors(
                primary = Stratos2,
                primaryVariant = Stratos13,
                onPrimary = Grey100,
                secondary = DuckGreen70,
                secondaryVariant = RoyalBlue30,
                onSecondary = Grey100,
                background = NavalGrey2,
                onBackground = Grey98,
                surface = NavalGrey8,
                onSurface = Grey100,
                error = Raspberry95,
                onError = NavalGrey14,
            )
        }
    }

    internal object Raw {

        val AlphaElectricBlue12 = Color(0x1e2d4cd5)
        val AlphaElectricBlue8 = Color(0x132d4cd5)
        val AlphaNavalGrey0 = Color(0x00070518)
        val AlphaNavalGrey100 = Color(0xFF070518)
        val AlphaNavalGrey20 = Color(0x32070518)
        val AlphaNavalGrey30 = Color(0x4c070518)
        val AlphaNavalGrey5 = Color(0x0c070518)
        val AlphaNavalGrey54 = Color(0x89070518)
        val AlphaNavalGrey70 = Color(0xb2070518)
        val AlphaNavalGrey90 = Color(0xe5070518)
        val AlphaWhite0 = Color(0x00FFFFFF)
        val AlphaWhite10 = Color(0x19ffffff)
        val AlphaWhite100 = Color(0xFFffffff)
        val AlphaWhite5 = Color(0x0cffffff)
        val AlphaWhite80 = Color(0xccffffff)
        val AlphaWhite90 = Color(0xe5ffffff)
        val Diamond76 = Color(0xFFBABABA)
        val Diamond81 = Color(0xFFCACACA)
        val Diamond87 = Color(0xFFD9D9D9)
        val DuckGreen10 = Color(0xFF002020)
        val DuckGreen36 = Color(0xFF005f5f)
        val DuckGreen70 = Color(0xFF26bebe)
        val DuckGreen80 = Color(0xFF50DAD9)
        val DuckGreen96 = Color(0xFFc1fffe)
        val ElectricBlue10 = Color(0xFF001159)
        val ElectricBlue28 = Color(0xFF002eb9)
        val ElectricBlue30 = Color(0xFF0733c0)
        val ElectricBlue33 = Color(0xFF183cc7)
        val ElectricBlue39 = Color(0xFF2d4cd5)
        val ElectricBlue47 = Color(0xFF4662EA)
        val ElectricBlue53 = Color(0xFF5672fb)
        val ElectricBlue60 = Color(0xFF7087ff)
        val ElectricBlue70 = Color(0xFF95a6ff)
        val ElectricBlue76 = Color(0xFFABB7FF)
        val ElectricBlue82 = Color(0xFFC1C9FF)
        val ElectricBlue85 = Color(0xFFccd2ff)
        val ElectricBlue97 = Color(0xFFf7f5ff)
        val Fuchsia10 = Color(0xFF3d0025)
        val Fuchsia20 = Color(0xFF63003E)
        val Fuchsia28 = Color(0xFF830054)
        val Fuchsia33 = Color(0xFF980062)
        val Fuchsia40 = Color(0xFFb40875)
        val Fuchsia76 = Color(0xFFf0a8c8)
        val Fuchsia89 = Color(0xFFFFD4EA)
        val Fuchsia96 = Color(0xFFfff0f4)
        val Gold61 = Color(0xFFAF913A)
        val Gold70 = Color(0xFFC4A963)
        val Gold78 = Color(0xFFD7BF7A)
        val Grey0 = Color(0xFF000000)
        val Grey100 = Color(0xFFffffff)
        val Grey37 = Color(0xFF54585a)
        val Grey47 = Color(0xFF6d7072)
        val Grey58 = Color(0xFF898c8e)
        val Grey68 = Color(0xFFa4a6a8)
        val Grey72 = Color(0xFFafb1b3)
        val Grey80 = Color(0xFFc4c7c9)
        val Grey87 = Color(0xFFd9dadc)
        val Grey92 = Color(0xFFe6e8ea)
        val Grey94 = Color(0xFFeceef0)
        val Grey96 = Color(0xFFf2f4f6)
        val Grey98 = Color(0xFFf7f9fb)
        val LimeGreen15 = Color(0xFF072d00)
        val LimeGreen28 = Color(0xFF124d00)
        val LimeGreen33 = Color(0xFF175a00)
        val LimeGreen45 = Color(0xFF237b00)
        val LimeGreen75 = Color(0xFF5ed138)
        val LimeGreen95 = Color(0xFFccffb3)
        val Limitless0 = Color(0xFF000000)
        val Limitless21 = Color(0xFF323234)
        val Limitless31 = Color(0xFF49494B)
        val NavalGrey14 = Color(0xFF232136)
        val NavalGrey2 = Color(0xFF070518)
        val NavalGrey20 = Color(0xFF302e44)
        val NavalGrey24 = Color(0xFF38364d)
        val NavalGrey40 = Color(0xFF5e5b73)
        val NavalGrey60 = Color(0xFF918ea8)
        val NavalGrey8 = Color(0xFF17152a)
        val NavalGrey96 = Color(0xFFf6f1ff)
        val NavalGrey98 = Color(0xFFfdf8ff)
        val PeacockGreen30 = Color(0xFF00513F)
        val PeacockGreen39 = Color(0xFF006a53)
        val PeacockGreen75 = Color(0xFF4ecda8)
        val PeacockGreen96 = Color(0xFFcaffea)
        val Platinum27 = Color(0xFF394049)
        val Platinum36 = Color(0xFF4F565E)
        val Platinum45 = Color(0xFF656B73)
        val PopGreen25 = Color(0xFF00443e)
        val PopGreen90 = Color(0xFFa8f0e5)
        val PopYellow15 = Color(0xFF272700)
        val PopYellow97 = Color(0xFFfbff20)
        val PopYellow98 = Color(0xFFFEFF9B)
        val Raspberry12 = Color(0xFF47001a)
        val Raspberry39 = Color(0xFFb31751)
        val Raspberry70 = Color(0xFFff85a2)
        val Raspberry76 = Color(0xFFffa0b4)
        val Raspberry82 = Color(0xFFffbac7)
        val Raspberry95 = Color(0xFFffecee)
        val RoyalBlue30 = Color(0xFF3a34ab)
        val RoyalBlue45 = Color(0xFF5F5BD2)
        val RoyalBlue5 = Color(0xFF0b005e)
        val RoyalBlue75 = Color(0xFFb3b1ff)
        val RoyalBlue86 = Color(0xFFD6D3FF)
        val RoyalBlue92 = Color(0xFFE9E5FF)
        val RoyalBlue95 = Color(0xFFf3efff)
        val Silver31 = Color(0xFF49494B)
        val Silver41 = Color(0xFF5F6063)
        val Silver50 = Color(0xFF76777A)
        val Stratos13 = Color(0xFF1f1b4b)
        val Stratos2 = Color(0xFF050033)
        val Stratos24 = Color(0xFF363363)
        val Stratos36 = Color(0xFF524f81)
        val Stratos60 = Color(0xFF8E8BC1)
        val Stratos75 = Color(0xFFB7B3EC)
        val Stratos84 = Color(0xFFD1CCFF)
        val Stratos90 = Color(0xFFE3DFFF)
        val Stratos93 = Color(0xFFEDE8FF)
        val Stratos96 = Color(0xFFf6f2ff)
        val Strawberry28 = Color(0xFF890029)
        val Strawberry33 = Color(0xFF9e0031)
        val Strawberry40 = Color(0xFFbe003c)
        val Strawberry80 = Color(0xFFffb2b8)
        val Strawberry95 = Color(0xFFffedec)
        val Tropos13 = Color(0xFF00204C)
        val Tropos24 = Color(0xFF003779)
        val Tropos36 = Color(0xFF0051AE)
        val Tropos49 = Color(0xFF2a71db)
        val Tropos60 = Color(0xFF508FFA)
        val Tropos64 = Color(0xFF629AFF)
        val Tropos74 = Color(0xFF92B6FF)
        val Tropos84 = Color(0xFFBED2FF)
        val Tropos94 = Color(0xFFe8edff)
        val Tropos98 = Color(0xFFf9f9ff)
        val Yellow30 = Color(0xFF564500)
        val Yellow85 = Color(0xFFF2D166)
        val Yellow90 = Color(0xFFFFE7A0)
        val Yellow97 = Color(0xFFFFF6E4)

        // Legacy
        val LegAlphaAqua16 = Color(0x28068484)
        val LegAlphaAqua8 = Color(0x13068484)
        val LegAlphaBlack0 = Color(0x00000000)
        val LegAlphaBlack100 = Color(0xFF000000)
        val LegAlphaBlack20 = Color(0x32000000)
        val LegAlphaBlack30 = Color(0x4c000000)
        val LegAlphaBlack5 = Color(0x0c000000)
        val LegAlphaBlack54 = Color(0x89000000)
        val LegAlphaBlack60 = Color(0x99000000)
        val LegAlphaBlack70 = Color(0xb2000000)
        val LegAlphaBlack90 = Color(0xe5000000)
        val LegAlphaWhite0 = Color(0x00ffffff)
        val LegAlphaWhite10 = Color(0x19ffffff)
        val LegAlphaWhite100 = Color(0xFFffffff)
        val LegAlphaWhite80 = Color(0xccffffff)
        val LegAlphaWhite90 = Color(0xe5ffffff)
        val LegAqua15 = Color(0xFF002b2d)
        val LegAqua27 = Color(0xFF00484b)
        val LegAqua37 = Color(0xFF006163)
        val LegAqua44 = Color(0xFF007576)
        val LegAqua50 = Color(0xFF068484)
        val LegAqua67 = Color(0xFF0ab4b4)
        val LegAqua73 = Color(0xFF73c1bd)
        val LegAqua84 = Color(0xFFacdcd9)
        val LegAqua97 = Color(0xFFeef7f7)
        val LegBlueGrey0 = Color(0xFF000000)
        val LegBlueGrey10 = Color(0xFF1b192e)
        val LegBlueGrey100 = Color(0xFFffffff)
        val LegBlueGrey12 = Color(0xFF1f1d32)
        val LegBlueGrey15 = Color(0xFF252339)
        val LegBlueGrey2 = Color(0xFF060514)
        val LegBlueGrey20 = Color(0xFF302f3a)
        val LegBlueGrey22 = Color(0xFF353246)
        val LegBlueGrey26 = Color(0xFF3e3d48)
        val LegBlueGrey36 = Color(0xFF565268)
        val LegBlueGrey37 = Color(0xFF575661)
        val LegBlueGrey44 = Color(0xFF686770)
        val LegBlueGrey47 = Color(0xFF6f6e77)
        val LegBlueGrey5 = Color(0xFF100e23)
        val LegBlueGrey58 = Color(0xFF8b8a93)
        val LegBlueGrey68 = Color(0xFFa5a5ac)
        val LegBlueGrey72 = Color(0xFFB0B0B7)
        val LegBlueGrey78 = Color(0xFFc0bfc4)
        val LegBlueGrey80 = Color(0xFFc6c6c9)
        val LegBlueGrey87 = Color(0xFFdadadd)
        val LegBlueGrey92 = Color(0xFFe8e8ea)
        val LegBlueGrey94 = Color(0xFFededf0)
        val LegBlueGrey96 = Color(0xFFf4f4f5)
        val LegBlueGrey98 = Color(0xFFf9f9fc)
        val LegBlueGreyBrandBook96 = Color(0xFFf1f3f7)
        val LegGreen10 = Color(0xFF002020)
        val LegGreen13 = Color(0xFF002813)
        val LegGreen23 = Color(0xFF004220)
        val LegGreen36 = Color(0xFF005f5f)
        val LegGreen39 = Color(0xFF056a3a)
        val LegGreen44 = Color(0xFF117846)
        val LegGreen70 = Color(0xFF26bebe)
        val LegGreen75 = Color(0xFF47ccab)
        val LegGreen75temp = Color(0xFF1dd27a)
        val LegGreen83 = Color(0xFFaed7c0)
        val LegGreen95 = Color(0xFFe6f3eb)
        val LegGreen96 = Color(0xFFc9ffec)
        val LegMarineBlue18 = Color(0xFF002b5b)
        val LegMarineBlue26 = Color(0xFF003e79)
        val LegMarineBlue41 = Color(0xFF1264a3)
        val LegMarineBlue78temp = Color(0xFF9dc5df)
        val LegMarineBlue82 = Color(0xFFadd1e6)
        val LegPink21 = Color(0xFF6E0015)
        val LegPink33 = Color(0xFF9C0139)
        val LegPink39 = Color(0xFFBA0244)
        val LegPink45 = Color(0xFFD4024D)
        val LegPink58temp = Color(0xFFFD3F83)
        val LegPink79 = Color(0xFFFBACC8)
        val LegPink93 = Color(0xFFFFE6EF)
        val LegPurple17 = Color(0xFF1A2366)
        val LegPurple25 = Color(0xFF2A347E)
        val LegPurple33 = Color(0xFF3D4892)
        val LegPurple54temp = Color(0xFF717CC4)
        val LegPurple79 = Color(0xFFBDC3DF)
        val LegPurple94 = Color(0xFFEAEDF5)
        val LegRed12 = Color(0xFF47001c)
        val LegRed28 = Color(0xFF890100)
        val LegRed35 = Color(0xFFa50d07)
        val LegRed39 = Color(0xFFb3184d)
        val LegRed40 = Color(0xFFba1f1a)
        val LegRed50temp = Color(0xFFdc392f)
        val LegRed53 = Color(0xFFe4423d)
        val LegRed60temp = Color(0xFFff5546)
        val LegRed70 = Color(0xFFff85a5)
        val LegRed70temp = Color(0xFFff8a7b)
        val LegRed77 = Color(0xFFeeafb1)
        val LegRed80 = Color(0xFFffb2b8)
        val LegRed9 = Color(0xFF3d0000)
        val LegRed90temp = Color(0xFFffdad5)
        val LegRed93 = Color(0xFFfbe6e7)
        val LegRed95 = Color(0xFFffeced)
        val LegRed99temp = Color(0xFFfffbfb)
        val LegSkyBlue49 = Color(0xFF3470df)
        val LegSkyBlue65temp = Color(0xFF608fe6)
        val LegSkyBlue95temp = Color(0xFFe7eefb)
        val LegStratos13 = Color(0xFF1e1852)
        val LegStratos13temp = Color(0xFF1f1e37)
        val LegStratos14temp = Color(0xFF21203e)
        val LegStratos16 = Color(0xFF1f1677)
        val LegStratos2 = Color(0xFF050033)
        val LegStratos23temp = Color(0xFF31297b)
        val LegStratos24 = Color(0xFF38326c)
        val LegStratos2temp = Color(0xFF070423)
        val LegStratos35temp = Color(0xFF4a516a)
        val LegStratos36 = Color(0xFF544e85)
        val LegStratos37 = Color(0xFF4e5777)
        val LegStratos47 = Color(0xFF706b9d)
        val LegStratos55 = Color(0xFF7b83a5)
        val LegStratos6 = Color(0xFF100b3e)
        val LegStratos74 = Color(0xFFb0b5d3)
        val LegStratos81 = Color(0xFFc9c7de)
        val LegStratos9 = Color(0xFF181637)
        val LegStratos92 = Color(0xFFe9e8f2)
        val LegStratos94 = Color(0xFFe8edff)
        val LegStratos96 = Color(0xFFf4f2fd)
        val LegStratos98 = Color(0xFFf9f9ff)
        val LegYellow18 = Color(0xFF332d0f)
        val LegYellow43 = Color(0xFF965600)
        val LegYellow85 = Color(0xFFf2d166)
        val LegYellow94temp = Color(0xFFfceec0)
        val LegYellow97 = Color(0xFFfef7df)
        val LegYellowBrandBook10 = Color(0xFF311300)
        val LegYellowBrandBook40 = Color(0xFFa14000)
        val LegYellowBrandBook50 = Color(0xFFc25a02)
        val LegYellowBrandBook82 = Color(0xFFf2c866)
    }

    @Composable
    fun getColor(light: Color, dark: Color): Color = if (MaterialTheme.colors.isLight) light else dark

    @Composable
    fun contentAccorColorFor(backgroundColor: Color): Color = when (backgroundColor) {
        Surface -> OnSurfaceHigh
        SurfaceContainerMid -> OnSurfaceHigh
        SurfaceContainerLow -> OnSurfaceHigh
        SurfaceContainerHigh -> OnSurfaceHigh
        WarningContainerLow -> OnSurfaceHigh
        OfferContainerLow -> OnSurfaceHigh
        SuccessContainerLow -> OnSurfaceHigh
        AccentContainerLow -> OnSurfaceHigh
        LoyaltyContainerLow -> OnSurfaceHigh
        else -> Color.Unspecified
    }
}
