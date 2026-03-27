package com.accor.designsystem.compose.badge

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.os.Parcelable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import kotlinx.parcelize.Parcelize

@Composable
fun AccorBadge(
    modifier: Modifier = Modifier,
    text: String,
    style: AccorBadgeStyle,
    icon: ImageVector? = null,
    testTagComponent: String,
) {
    if (style.isForcedInLightMode) {
        AccorTheme(isInDarkTheme = false) {
            Content(
                modifier = modifier,
                text = text,
                style = style,
                icon = icon,
                testTagComponent = testTagComponent,
            )
        }
    } else {
        Content(
            modifier = modifier,
            text = text,
            style = style,
            icon = icon,
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    text: String,
    style: AccorBadgeStyle,
    icon: ImageVector? = null,
    testTagComponent: String,
) {
    Row(
        modifier = modifier
            .background(style.backgroundColor(), shape = AccorShapes.small)
            .padding(horizontal = 8.dp)
            .accorTestTag(type = AccorTestTag.Type.Badge, component = testTagComponent),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        icon?.let {
            AccorIcon(
                modifier = Modifier.size(16.dp),
                imageVector = icon,
                contentDescription = null,
                tint = style.textColor(),
                testTagComponent = "${testTagComponent}Badge",
            )
        }
        AccorText(
            modifier = Modifier.padding(vertical = 2.dp),
            text = AccorTextValue.String(value = text, maxLines = 1),
            style = AccorTextStyle.Caption(color = AccorTextColor.Custom(style.textColor())),
            testTagComponent = "${testTagComponent}Badge",
        )
    }
}

@Parcelize
sealed class AccorBadgeStyle(
    open val textColor: BadgeTextColor,
    open val backgroundColor: BadgeBackgroundColor,
    open val isForcedInLightMode: Boolean,
) : Parcelable {

    data object DefaultLow : AccorBadgeStyle(
        textColor = BadgeTextColor.DefaultLow,
        backgroundColor = BadgeBackgroundColor.DefaultLow,
        isForcedInLightMode = false,
    )

    data object DefaultMid : AccorBadgeStyle(
        textColor = BadgeTextColor.DefaultMid,
        backgroundColor = BadgeBackgroundColor.DefaultMid,
        isForcedInLightMode = false,
    )

    data object DefaultHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.DefaultHigh,
        backgroundColor = BadgeBackgroundColor.DefaultHigh,
        isForcedInLightMode = false,
    )

    data object WarningLow : AccorBadgeStyle(
        textColor = BadgeTextColor.WarningLow,
        backgroundColor = BadgeBackgroundColor.WarningLow,
        isForcedInLightMode = true,
    )

    data object WarningMid : AccorBadgeStyle(
        textColor = BadgeTextColor.WarningMid,
        backgroundColor = BadgeBackgroundColor.WarningMid,
        isForcedInLightMode = true,
    )

    data object WarningHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.WarningHigh,
        backgroundColor = BadgeBackgroundColor.WarningHigh,
        isForcedInLightMode = true,
    )

    data object NeutralLow : AccorBadgeStyle(
        textColor = BadgeTextColor.NeutralLow,
        backgroundColor = BadgeBackgroundColor.NeutralLow,
        isForcedInLightMode = true,
    )

    data object NeutralMid : AccorBadgeStyle(
        textColor = BadgeTextColor.NeutralMid,
        backgroundColor = BadgeBackgroundColor.NeutralMid,
        isForcedInLightMode = true,
    )

    data object NeutralHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.NeutralHigh,
        backgroundColor = BadgeBackgroundColor.NeutralHigh,
        isForcedInLightMode = true,
    )

    data object LoyaltyLow : AccorBadgeStyle(
        textColor = BadgeTextColor.LoyaltyLow,
        backgroundColor = BadgeBackgroundColor.LoyaltyLow,
        isForcedInLightMode = true,
    )

    data object LoyaltyMid : AccorBadgeStyle(
        textColor = BadgeTextColor.LoyaltyMid,
        backgroundColor = BadgeBackgroundColor.LoyaltyMid,
        isForcedInLightMode = true,
    )

    data object LoyaltyHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.LoyaltyHigh,
        backgroundColor = BadgeBackgroundColor.LoyaltyHigh,
        isForcedInLightMode = true,
    )

    data object OfferLow : AccorBadgeStyle(
        textColor = BadgeTextColor.OfferLow,
        backgroundColor = BadgeBackgroundColor.OfferLow,
        isForcedInLightMode = true,
    )

    data object OfferMid : AccorBadgeStyle(
        textColor = BadgeTextColor.OfferMid,
        backgroundColor = BadgeBackgroundColor.OfferMid,
        isForcedInLightMode = true,
    )

    data object OfferHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.OfferHigh,
        backgroundColor = BadgeBackgroundColor.OfferHigh,
        isForcedInLightMode = true,
    )

    data object EcoCertifiedLow : AccorBadgeStyle(
        textColor = BadgeTextColor.EcoCertifiedLow,
        backgroundColor = BadgeBackgroundColor.EcoCertifiedLow,
        isForcedInLightMode = true,
    )

    data object EcoCertifiedMid : AccorBadgeStyle(
        textColor = BadgeTextColor.EcoCertifiedMid,
        backgroundColor = BadgeBackgroundColor.EcoCertifiedMid,
        isForcedInLightMode = true,
    )

    data object EcoCertifiedHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.EcoCertifiedHigh,
        backgroundColor = BadgeBackgroundColor.EcoCertifiedHigh,
        isForcedInLightMode = true,
    )

    data object FamilyFriendlyLow : AccorBadgeStyle(
        textColor = BadgeTextColor.FamilyFriendlyLow,
        backgroundColor = BadgeBackgroundColor.FamilyFriendlyLow,
        isForcedInLightMode = true,
    )

    data object FamilyFriendlyMid : AccorBadgeStyle(
        textColor = BadgeTextColor.FamilyFriendlyMid,
        backgroundColor = BadgeBackgroundColor.FamilyFriendlyMid,
        isForcedInLightMode = true,
    )

    data object FamilyFriendlyHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.FamilyFriendlyHigh,
        backgroundColor = BadgeBackgroundColor.FamilyFriendlyHigh,
        isForcedInLightMode = true,
    )

    data object DangerLow : AccorBadgeStyle(
        textColor = BadgeTextColor.DangerLow,
        backgroundColor = BadgeBackgroundColor.DangerLow,
        isForcedInLightMode = true,
    )

    data object DangerMid : AccorBadgeStyle(
        textColor = BadgeTextColor.DangerMid,
        backgroundColor = BadgeBackgroundColor.DangerMid,
        isForcedInLightMode = true,
    )

    data object DangerHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.DangerHigh,
        backgroundColor = BadgeBackgroundColor.DangerHigh,
        isForcedInLightMode = true,
    )

    data object SuccessLow : AccorBadgeStyle(
        textColor = BadgeTextColor.SuccessLow,
        backgroundColor = BadgeBackgroundColor.SuccessLow,
        isForcedInLightMode = true,
    )

    data object SuccessMid : AccorBadgeStyle(
        textColor = BadgeTextColor.SuccessMid,
        backgroundColor = BadgeBackgroundColor.SuccessMid,
        isForcedInLightMode = true,
    )

    data object SuccessHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.SuccessHigh,
        backgroundColor = BadgeBackgroundColor.SuccessHigh,
        isForcedInLightMode = true,
    )

    data object AccentLow : AccorBadgeStyle(
        textColor = BadgeTextColor.AccentLow,
        backgroundColor = BadgeBackgroundColor.AccentLow,
        isForcedInLightMode = true,
    )

    data object AccentMid : AccorBadgeStyle(
        textColor = BadgeTextColor.AccentMid,
        backgroundColor = BadgeBackgroundColor.AccentMid,
        isForcedInLightMode = true,
    )

    data object AccentHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.AccentHigh,
        backgroundColor = BadgeBackgroundColor.AccentHigh,
        isForcedInLightMode = true,
    )

    data object StateLow : AccorBadgeStyle(
        textColor = BadgeTextColor.StateLow,
        backgroundColor = BadgeBackgroundColor.StateLow,
        isForcedInLightMode = true,
    )

    data object StateMid : AccorBadgeStyle(
        textColor = BadgeTextColor.StateMid,
        backgroundColor = BadgeBackgroundColor.StateMid,
        isForcedInLightMode = true,
    )

    data object StateHigh : AccorBadgeStyle(
        textColor = BadgeTextColor.StateHigh,
        backgroundColor = BadgeBackgroundColor.StateHigh,
        isForcedInLightMode = true,
    )
}

@Parcelize
sealed class BadgeTextColor : Parcelable {

    data object DefaultLow : BadgeTextColor()
    data object DefaultMid : BadgeTextColor()
    data object DefaultHigh : BadgeTextColor()
    data object WarningLow : BadgeTextColor()
    data object WarningMid : BadgeTextColor()
    data object WarningHigh : BadgeTextColor()
    data object NeutralLow : BadgeTextColor()
    data object NeutralMid : BadgeTextColor()
    data object NeutralHigh : BadgeTextColor()
    data object LoyaltyLow : BadgeTextColor()
    data object LoyaltyMid : BadgeTextColor()
    data object LoyaltyHigh : BadgeTextColor()
    data object OfferLow : BadgeTextColor()
    data object OfferMid : BadgeTextColor()
    data object OfferHigh : BadgeTextColor()
    data object EcoCertifiedLow : BadgeTextColor()
    data object EcoCertifiedMid : BadgeTextColor()
    data object EcoCertifiedHigh : BadgeTextColor()
    data object FamilyFriendlyLow : BadgeTextColor()
    data object FamilyFriendlyMid : BadgeTextColor()
    data object FamilyFriendlyHigh : BadgeTextColor()
    data object DangerLow : BadgeTextColor()
    data object DangerMid : BadgeTextColor()
    data object DangerHigh : BadgeTextColor()
    data object SuccessLow : BadgeTextColor()
    data object SuccessMid : BadgeTextColor()
    data object SuccessHigh : BadgeTextColor()
    data object AccentLow : BadgeTextColor()
    data object AccentMid : BadgeTextColor()
    data object AccentHigh : BadgeTextColor()
    data object StateLow : BadgeTextColor()
    data object StateMid : BadgeTextColor()
    data object StateHigh : BadgeTextColor()

    @Composable
    @SuppressWarnings("CyclomaticComplexMethod")
    operator fun invoke(): Color = when (this) {
        DefaultLow -> AccorColor.NewColors.OnPrimaryContainer
        DefaultMid -> AccorColor.NewColors.OnPrimaryContainer
        DefaultHigh -> AccorColor.NewColors.OnPrimary
        WarningLow -> AccorColor.NewColors.OnWarningContainer
        WarningMid -> AccorColor.NewColors.OnWarningContainer
        WarningHigh -> AccorColor.NewColors.OnWarning
        NeutralLow -> AccorColor.NewColors.OnSurfaceLow
        NeutralMid -> AccorColor.NewColors.OnSurfaceMid
        NeutralHigh -> AccorColor.NewColors.OnSurfaceHigh
        LoyaltyLow -> AccorColor.NewColors.OnLoyaltyContainerLow
        LoyaltyMid -> AccorColor.NewColors.OnLoyaltyContainerHigh
        LoyaltyHigh -> AccorColor.NewColors.OnLoyalty
        OfferLow -> AccorColor.NewColors.OnOfferContainerLow
        OfferMid -> AccorColor.NewColors.OnOfferContainerHigh
        OfferHigh -> AccorColor.NewColors.OnOffer
        EcoCertifiedLow -> AccorColor.NewColors.OnEcoContainerLow
        EcoCertifiedMid -> AccorColor.NewColors.OnEcoContainerHigh
        EcoCertifiedHigh -> AccorColor.NewColors.OnEco
        FamilyFriendlyLow -> AccorColor.NewColors.OnFamilyContainerLow
        FamilyFriendlyMid -> AccorColor.NewColors.OnFamilyContainerHigh
        FamilyFriendlyHigh -> AccorColor.NewColors.OnFamily
        DangerLow -> AccorColor.NewColors.OnDangerContainerLow
        DangerMid -> AccorColor.NewColors.OnDangerContainerHigh
        DangerHigh -> AccorColor.NewColors.OnDanger
        SuccessLow -> AccorColor.NewColors.OnSuccessContainerLow
        SuccessMid -> AccorColor.NewColors.OnSuccessContainerHigh
        SuccessHigh -> AccorColor.NewColors.OnSuccess
        AccentLow -> AccorColor.NewColors.OnAccentContainer
        AccentMid -> AccorColor.NewColors.OnAccentContainer
        AccentHigh -> AccorColor.NewColors.OnAccent
        StateLow -> AccorColor.NewColors.OnSurfaceMid
        StateMid -> AccorColor.NewColors.OnSurfaceMid
        StateHigh -> AccorColor.NewColors.OnInverse
    }
}

@Parcelize
sealed class BadgeBackgroundColor : Parcelable {

    data object DefaultLow : BadgeBackgroundColor()
    data object DefaultMid : BadgeBackgroundColor()
    data object DefaultHigh : BadgeBackgroundColor()
    data object WarningLow : BadgeBackgroundColor()
    data object WarningMid : BadgeBackgroundColor()
    data object WarningHigh : BadgeBackgroundColor()
    data object NeutralLow : BadgeBackgroundColor()
    data object NeutralMid : BadgeBackgroundColor()
    data object NeutralHigh : BadgeBackgroundColor()
    data object LoyaltyLow : BadgeBackgroundColor()
    data object LoyaltyMid : BadgeBackgroundColor()
    data object LoyaltyHigh : BadgeBackgroundColor()
    data object OfferLow : BadgeBackgroundColor()
    data object OfferMid : BadgeBackgroundColor()
    data object OfferHigh : BadgeBackgroundColor()
    data object EcoCertifiedLow : BadgeBackgroundColor()
    data object EcoCertifiedMid : BadgeBackgroundColor()
    data object EcoCertifiedHigh : BadgeBackgroundColor()
    data object FamilyFriendlyLow : BadgeBackgroundColor()
    data object FamilyFriendlyMid : BadgeBackgroundColor()
    data object FamilyFriendlyHigh : BadgeBackgroundColor()
    data object DangerLow : BadgeBackgroundColor()
    data object DangerMid : BadgeBackgroundColor()
    data object DangerHigh : BadgeBackgroundColor()
    data object SuccessLow : BadgeBackgroundColor()
    data object SuccessMid : BadgeBackgroundColor()
    data object SuccessHigh : BadgeBackgroundColor()
    data object AccentLow : BadgeBackgroundColor()
    data object AccentMid : BadgeBackgroundColor()
    data object AccentHigh : BadgeBackgroundColor()
    data object StateLow : BadgeBackgroundColor()
    data object StateMid : BadgeBackgroundColor()
    data object StateHigh : BadgeBackgroundColor()

    @Suppress("CyclomaticComplexMethod")
    @Composable
    @SuppressWarnings("CyclomaticComplexMethod")
    operator fun invoke(): Color = when (this) {
        DefaultLow -> AccorColor.NewColors.PrimaryContainerLow
        DefaultMid -> AccorColor.NewColors.PrimaryContainerHigh
        DefaultHigh -> AccorColor.NewColors.Primary
        WarningLow -> AccorColor.NewColors.WarningContainerLow
        WarningMid -> AccorColor.NewColors.WarningContainerHigh
        WarningHigh -> AccorColor.NewColors.Warning
        NeutralLow -> AccorColor.NewColors.SurfaceContainerLow
        NeutralMid -> AccorColor.NewColors.SurfaceContainerMid
        NeutralHigh -> AccorColor.NewColors.SurfaceContainerHigh
        LoyaltyLow -> AccorColor.NewColors.LoyaltyContainerLow
        LoyaltyMid -> AccorColor.NewColors.LoyaltyContainerHigh
        LoyaltyHigh -> AccorColor.NewColors.Loyalty
        OfferLow -> AccorColor.NewColors.OfferContainerLow
        OfferMid -> AccorColor.NewColors.OfferContainerHigh
        OfferHigh -> AccorColor.NewColors.Offer
        EcoCertifiedLow -> AccorColor.NewColors.EcoContainerLow
        EcoCertifiedMid -> AccorColor.NewColors.EcoContainerHigh
        EcoCertifiedHigh -> AccorColor.NewColors.Eco
        FamilyFriendlyLow -> AccorColor.NewColors.FamilyContainerLow
        FamilyFriendlyMid -> AccorColor.NewColors.FamilyContainerHigh
        FamilyFriendlyHigh -> AccorColor.NewColors.Family
        DangerLow -> AccorColor.NewColors.DangerContainerLow
        DangerMid -> AccorColor.NewColors.DangerContainerHigh
        DangerHigh -> AccorColor.NewColors.Danger
        SuccessLow -> AccorColor.NewColors.SuccessContainerLow
        SuccessMid -> AccorColor.NewColors.SuccessContainerHigh
        SuccessHigh -> AccorColor.NewColors.Success
        AccentLow -> AccorColor.NewColors.AccentContainerLow
        AccentMid -> AccorColor.NewColors.AccentContainerHigh
        AccentHigh -> AccorColor.NewColors.Accent
        StateLow -> AccorColor.NewColors.SurfaceContainerLow
        StateMid -> AccorColor.NewColors.SurfaceContainerMid
        StateHigh -> AccorColor.NewColors.OverlayHigh.copy(alpha = 0.7f)
    }
}

@Preview(
    device = "spec:parent=pixel_tablet",
    uiMode = UI_MODE_NIGHT_NO,
)
@Composable
private fun WithoutIconPreview() {
    AccorTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            AccorTheme(isInDarkTheme = false) {
                Row(
                    modifier = Modifier
                        .background(MaterialTheme.colors.background)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultLow",
                            style = AccorBadgeStyle.DefaultLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningLow",
                            style = AccorBadgeStyle.WarningLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralLow",
                            style = AccorBadgeStyle.NeutralLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyLow",
                            style = AccorBadgeStyle.LoyaltyLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferLow",
                            style = AccorBadgeStyle.OfferLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedLow",
                            style = AccorBadgeStyle.EcoCertifiedLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyLow",
                            style = AccorBadgeStyle.FamilyFriendlyLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerLow",
                            style = AccorBadgeStyle.DangerLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessLow",
                            style = AccorBadgeStyle.SuccessLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentLow",
                            style = AccorBadgeStyle.AccentLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateLow",
                            style = AccorBadgeStyle.StateLow,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultMid",
                            style = AccorBadgeStyle.DefaultMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningMid",
                            style = AccorBadgeStyle.WarningMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralMid",
                            style = AccorBadgeStyle.NeutralMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyMid",
                            style = AccorBadgeStyle.LoyaltyMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferMid",
                            style = AccorBadgeStyle.OfferMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedMid",
                            style = AccorBadgeStyle.EcoCertifiedMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyMid",
                            style = AccorBadgeStyle.FamilyFriendlyMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerMid",
                            style = AccorBadgeStyle.DangerMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessMid",
                            style = AccorBadgeStyle.SuccessMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentMid",
                            style = AccorBadgeStyle.AccentMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateMid",
                            style = AccorBadgeStyle.StateMid,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultHigh",
                            style = AccorBadgeStyle.DefaultHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningHigh",
                            style = AccorBadgeStyle.WarningHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralHigh",
                            style = AccorBadgeStyle.NeutralHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyHigh",
                            style = AccorBadgeStyle.LoyaltyHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferHigh",
                            style = AccorBadgeStyle.OfferHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedHigh",
                            style = AccorBadgeStyle.EcoCertifiedHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyHigh",
                            style = AccorBadgeStyle.FamilyFriendlyHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerHigh",
                            style = AccorBadgeStyle.DangerHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessHigh",
                            style = AccorBadgeStyle.SuccessHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentHigh",
                            style = AccorBadgeStyle.AccentHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateHigh",
                            style = AccorBadgeStyle.StateHigh,
                            testTagComponent = "",
                        )
                    }
                }
            }
            AccorTheme(isInDarkTheme = true) {
                Row(
                    modifier = Modifier
                        .background(MaterialTheme.colors.background)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultLow",
                            style = AccorBadgeStyle.DefaultLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningLow",
                            style = AccorBadgeStyle.WarningLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralLow",
                            style = AccorBadgeStyle.NeutralLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyLow",
                            style = AccorBadgeStyle.LoyaltyLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferLow",
                            style = AccorBadgeStyle.OfferLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedLow",
                            style = AccorBadgeStyle.EcoCertifiedLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyLow",
                            style = AccorBadgeStyle.FamilyFriendlyLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerLow",
                            style = AccorBadgeStyle.DangerLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessLow",
                            style = AccorBadgeStyle.SuccessLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentLow",
                            style = AccorBadgeStyle.AccentLow,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateLow",
                            style = AccorBadgeStyle.StateLow,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultMid",
                            style = AccorBadgeStyle.DefaultMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningMid",
                            style = AccorBadgeStyle.WarningMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralMid",
                            style = AccorBadgeStyle.NeutralMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyMid",
                            style = AccorBadgeStyle.LoyaltyMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferMid",
                            style = AccorBadgeStyle.OfferMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedMid",
                            style = AccorBadgeStyle.EcoCertifiedMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyMid",
                            style = AccorBadgeStyle.FamilyFriendlyMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerMid",
                            style = AccorBadgeStyle.DangerMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessMid",
                            style = AccorBadgeStyle.SuccessMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentMid",
                            style = AccorBadgeStyle.AccentMid,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateMid",
                            style = AccorBadgeStyle.StateMid,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultHigh",
                            style = AccorBadgeStyle.DefaultHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningHigh",
                            style = AccorBadgeStyle.WarningHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralHigh",
                            style = AccorBadgeStyle.NeutralHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyHigh",
                            style = AccorBadgeStyle.LoyaltyHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferHigh",
                            style = AccorBadgeStyle.OfferHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedHigh",
                            style = AccorBadgeStyle.EcoCertifiedHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyHigh",
                            style = AccorBadgeStyle.FamilyFriendlyHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerHigh",
                            style = AccorBadgeStyle.DangerHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessHigh",
                            style = AccorBadgeStyle.SuccessHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentHigh",
                            style = AccorBadgeStyle.AccentHigh,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateHigh",
                            style = AccorBadgeStyle.StateHigh,
                            testTagComponent = "",
                        )
                    }
                }
            }
        }
    }
}

@Preview(
    device = "spec:parent=pixel_tablet",
    uiMode = UI_MODE_NIGHT_NO,
)
@Composable
private fun WithIconPreview() {
    AccorTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorTheme(isInDarkTheme = false) {
                Row(
                    modifier = Modifier
                        .background(MaterialTheme.colors.background)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultLow",
                            style = AccorBadgeStyle.DefaultLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningLow",
                            style = AccorBadgeStyle.WarningLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralLow",
                            style = AccorBadgeStyle.NeutralLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyLow",
                            style = AccorBadgeStyle.LoyaltyLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferLow",
                            style = AccorBadgeStyle.OfferLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedLow",
                            style = AccorBadgeStyle.EcoCertifiedLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyLow",
                            style = AccorBadgeStyle.FamilyFriendlyLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerLow",
                            style = AccorBadgeStyle.DangerLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessLow",
                            style = AccorBadgeStyle.SuccessLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentLow",
                            style = AccorBadgeStyle.AccentLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateLow",
                            style = AccorBadgeStyle.StateLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultMid",
                            style = AccorBadgeStyle.DefaultMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningMid",
                            style = AccorBadgeStyle.WarningMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralMid",
                            style = AccorBadgeStyle.NeutralMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyMid",
                            style = AccorBadgeStyle.LoyaltyMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferMid",
                            style = AccorBadgeStyle.OfferMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedMid",
                            style = AccorBadgeStyle.EcoCertifiedMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyMid",
                            style = AccorBadgeStyle.FamilyFriendlyMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerMid",
                            style = AccorBadgeStyle.DangerMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessMid",
                            style = AccorBadgeStyle.SuccessMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentMid",
                            style = AccorBadgeStyle.AccentMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateMid",
                            style = AccorBadgeStyle.StateMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultHigh",
                            style = AccorBadgeStyle.DefaultHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningHigh",
                            style = AccorBadgeStyle.WarningHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralHigh",
                            style = AccorBadgeStyle.NeutralHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyHigh",
                            style = AccorBadgeStyle.LoyaltyHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferHigh",
                            style = AccorBadgeStyle.OfferHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedHigh",
                            style = AccorBadgeStyle.EcoCertifiedHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyHigh",
                            style = AccorBadgeStyle.FamilyFriendlyHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerHigh",
                            style = AccorBadgeStyle.DangerHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessHigh",
                            style = AccorBadgeStyle.SuccessHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentHigh",
                            style = AccorBadgeStyle.AccentHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateHigh",
                            style = AccorBadgeStyle.StateHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                    }
                }
            }
            AccorTheme(isInDarkTheme = true) {
                Row(
                    modifier = Modifier
                        .background(MaterialTheme.colors.background)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultLow",
                            style = AccorBadgeStyle.DefaultLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningLow",
                            style = AccorBadgeStyle.WarningLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralLow",
                            style = AccorBadgeStyle.NeutralLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyLow",
                            style = AccorBadgeStyle.LoyaltyLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferLow",
                            style = AccorBadgeStyle.OfferLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedLow",
                            style = AccorBadgeStyle.EcoCertifiedLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyLow",
                            style = AccorBadgeStyle.FamilyFriendlyLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerLow",
                            style = AccorBadgeStyle.DangerLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessLow",
                            style = AccorBadgeStyle.SuccessLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentLow",
                            style = AccorBadgeStyle.AccentLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateLow",
                            style = AccorBadgeStyle.StateLow,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultMid",
                            style = AccorBadgeStyle.DefaultMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningMid",
                            style = AccorBadgeStyle.WarningMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralMid",
                            style = AccorBadgeStyle.NeutralMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyMid",
                            style = AccorBadgeStyle.LoyaltyMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferMid",
                            style = AccorBadgeStyle.OfferMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedMid",
                            style = AccorBadgeStyle.EcoCertifiedMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyMid",
                            style = AccorBadgeStyle.FamilyFriendlyMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerMid",
                            style = AccorBadgeStyle.DangerMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessMid",
                            style = AccorBadgeStyle.SuccessMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentMid",
                            style = AccorBadgeStyle.AccentMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateMid",
                            style = AccorBadgeStyle.StateMid,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccorBadge(
                            text = "DefaultHigh",
                            style = AccorBadgeStyle.DefaultHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "WarningHigh",
                            style = AccorBadgeStyle.WarningHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "NeutralHigh",
                            style = AccorBadgeStyle.NeutralHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "LoyaltyHigh",
                            style = AccorBadgeStyle.LoyaltyHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "OfferHigh",
                            style = AccorBadgeStyle.OfferHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "EcoCertifiedHigh",
                            style = AccorBadgeStyle.EcoCertifiedHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "FamilyFriendlyHigh",
                            style = AccorBadgeStyle.FamilyFriendlyHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "DangerHigh",
                            style = AccorBadgeStyle.DangerHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "SuccessHigh",
                            style = AccorBadgeStyle.SuccessHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "AccentHigh",
                            style = AccorBadgeStyle.AccentHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                        AccorBadge(
                            text = "StateHigh",
                            style = AccorBadgeStyle.StateHigh,
                            icon = Icons.Filled.Badge,
                            testTagComponent = "",
                        )
                    }
                }
            }
        }
    }
}
