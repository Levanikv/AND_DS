@file:Suppress("ComplexMethod", "LongParameterList", "LongMethod")

package com.accor.designsystem.compose.text

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorTextValue.AndroidTextWrapper
import com.accor.designsystem.compose.text.AccorTextValue.Html
import com.accor.designsystem.compose.text.AccorTextValue.Markdown
import com.accor.designsystem.compose.text.AccorTextValue.ResId
import com.accor.designsystem.compose.text.AccorTextValue.StringWithInlineContent
import com.accor.designsystem.compose.texts.AccorMarkdownText
import com.accor.designsystem.compose.texts.HtmlText
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

@Composable
fun AccorText(
    modifier: Modifier = Modifier,
    text: AccorTextValue,
    style: AccorTextStyle,
    testTagComponent: String,
) {
    text.content(
        modifier.accorTestTag(type = AccorTestTag.Type.Text, component = testTagComponent),
        style,
    )
}

sealed class AccorTextValue(
    val content: @Composable (
        modifier: Modifier,
        style: AccorTextStyle,
    ) -> Unit,
) {

    data class ResId(
        @StringRes
        val value: Int,
        val contentDescription: kotlin.String? = null, // TODO remove default value
        val textDecoration: TextDecoration? = null,
        val textAlign: TextAlign? = null,
        val overflow: TextOverflow = TextOverflow.Ellipsis,
        val minLines: Int = 1,
        val maxLines: Int = Int.MAX_VALUE,
        val autoSize: TextAutoSize? = null,
        val onTextLayout: (TextLayoutResult) -> Unit = {},
    ) : AccorTextValue(
        content = { modifier, style ->
            Text(
                modifier = modifier
                    .semantics {
                        contentDescription?.let {
                            this.contentDescription = it
                        }
                    },
                text = stringResource(value),
                style = style.textStyle,
                color = style.textColor(),
                textDecoration = textDecoration,
                textAlign = textAlign,
                overflow = overflow,
                minLines = minLines,
                maxLines = maxLines,
                autoSize = autoSize,
                onTextLayout = onTextLayout,
            )
        },
    )

    data class String(
        val value: kotlin.String,
        val contentDescription: kotlin.String? = null, // TODO remove default value
        val textDecoration: TextDecoration? = null,
        val textAlign: TextAlign? = null,
        val overflow: TextOverflow = TextOverflow.Ellipsis,
        val minLines: Int = 1,
        val maxLines: Int = Int.MAX_VALUE,
        val autoSize: TextAutoSize? = null,
        val onTextLayout: (TextLayoutResult) -> Unit = {},
    ) : AccorTextValue(
        content = { modifier, style ->
            Text(
                modifier = modifier
                    .semantics {
                        contentDescription?.let {
                            this.contentDescription = it
                        }
                    },
                text = value,
                style = style.textStyle,
                color = style.textColor(),
                textDecoration = textDecoration,
                textAlign = textAlign,
                overflow = overflow,
                minLines = minLines,
                maxLines = maxLines,
                autoSize = autoSize,
                onTextLayout = onTextLayout,
            )
        },
    )

    data class StringWithInlineContent(
        val value: kotlin.String,
        val contentDescription: kotlin.String?,
        val textDecoration: TextDecoration? = null,
        val textAlign: TextAlign? = null,
        val overflow: TextOverflow = TextOverflow.Ellipsis,
        val minLines: Int = 1,
        val maxLines: Int = Int.MAX_VALUE,
        val autoSize: TextAutoSize? = null,
        val onTextLayout: (TextLayoutResult) -> Unit = {},
        val inlineContentPosition: InlineContentPosition,
        val inlineContent: @Composable () -> Unit,
    ) : AccorTextValue(
        content = { modifier, style ->
            val id = "inlineContent"
            val inlineText = buildAnnotatedString {
                when (inlineContentPosition) {
                    InlineContentPosition.START -> {
                        appendInlineContent(id, "[icon]")
                        append(value)
                    }

                    InlineContentPosition.END -> {
                        append(value)
                        appendInlineContent(id, "[icon]")
                    }
                }
            }
            val inlineTextContent = mapOf(
                Pair(
                    id,
                    InlineTextContent(
                        placeholder = Placeholder(
                            width = 16.sp,
                            height = 12.sp,
                            placeholderVerticalAlign = PlaceholderVerticalAlign.TextCenter,
                        ),
                    ) {
                        inlineContent()
                    }
                )
            )

            Text(
                modifier = modifier
                    .semantics {
                        contentDescription?.let {
                            this.contentDescription = it
                        }
                    },
                text = inlineText,
                style = style.textStyle,
                color = style.textColor(),
                textDecoration = textDecoration,
                textAlign = textAlign,
                overflow = overflow,
                minLines = minLines,
                maxLines = maxLines,
                autoSize = autoSize,
                onTextLayout = onTextLayout,
                inlineContent = inlineTextContent,
            )
        },
    )

    data class AndroidTextWrapper(
        val value: com.accor.designsystem.core.compose.text.AndroidTextWrapper,
        val contentDescription: kotlin.String? = null, // TODO remove default value
        val textDecoration: TextDecoration? = null,
        val textAlign: TextAlign? = null,
        val overflow: TextOverflow = TextOverflow.Ellipsis,
        val minLines: Int = 1,
        val maxLines: Int = Int.MAX_VALUE,
        val autoSize: TextAutoSize? = null,
        val onTextLayout: (TextLayoutResult) -> Unit = {},
    ) : AccorTextValue(
        content = { modifier, style ->
            Text(
                modifier = modifier
                    .semantics {
                        contentDescription?.let {
                            this.contentDescription = it
                        }
                    },
                text = value.getString(),
                style = style.textStyle,
                color = style.textColor(),
                textDecoration = textDecoration,
                textAlign = textAlign,
                overflow = overflow,
                minLines = minLines,
                maxLines = maxLines,
                autoSize = autoSize,
                onTextLayout = onTextLayout,
            )
        },
    )

    data class AnnotatedString(
        val value: androidx.compose.ui.text.AnnotatedString,
        val contentDescription: kotlin.String = "", // TODO remove default value
        val textDecoration: TextDecoration? = null,
        val textAlign: TextAlign? = null,
        val overflow: TextOverflow = TextOverflow.Ellipsis,
        val minLines: Int = 1,
        val maxLines: Int = Int.MAX_VALUE,
        val autoSize: TextAutoSize? = null,
        val onTextLayout: (TextLayoutResult) -> Unit = {},
    ) : AccorTextValue(
        content = { modifier, style ->
            Text(
                modifier = modifier
                    .semantics {
                        if (contentDescription.isNotBlank()) {
                            this.contentDescription = contentDescription
                        }
                    },
                text = value,
                style = style.textStyle,
                color = style.textColor(),
                textDecoration = textDecoration,
                textAlign = textAlign,
                overflow = overflow,
                minLines = minLines,
                maxLines = maxLines,
                autoSize = autoSize,
                onTextLayout = onTextLayout,
            )
        },
    )

    data class Html(
        val value: kotlin.String,
        val contentDescription: kotlin.String = "", // TODO remove default value
        val textAlign: TextAlign = TextAlign.Start,
        val overflow: TextOverflow = TextOverflow.Clip,
        val maxLines: Int = Int.MAX_VALUE,
        val onTextLayout: (TextLayoutResult) -> Unit = {},
        val onLinkClick: ((url: kotlin.String) -> Unit)? = null,
    ) : AccorTextValue(
        content = { modifier, style ->
            HtmlText(
                modifier = modifier
                    .semantics {
                        if (contentDescription.isNotBlank()) {
                            this.contentDescription = contentDescription
                        }
                    },
                text = value,
                style = style,
                textAlign = textAlign,
                overflow = overflow,
                maxLines = maxLines,
                onTextLayout = onTextLayout,
                onLinkClick = onLinkClick,
            )
        }
    )

    data class Markdown(
        val value: kotlin.String,
        val contentDescription: kotlin.String,
        val paragraphSpacing: TextUnit = DEFAULT_MARKDOWN_TEXT_SPACING,
        val listItemSpacing: TextUnit = DEFAULT_MARKDOWN_TEXT_SPACING,
        val onLinkClicked: ((kotlin.String) -> Unit)? = null,
    ) : AccorTextValue(
        content = { modifier, style ->
            AccorMarkdownText(
                modifier = modifier
                    .onlyIf(contentDescription.isNotBlank()) {
                        accorClearAndSetSemantics {
                            this.contentDescription = contentDescription
                        }
                    },
                paragraphSpacing = paragraphSpacing,
                listItemSpacing = listItemSpacing,
                text = value,
                style = style,
                onLinkClicked = onLinkClicked,
            )
        }
    )

    fun isBlank(): Boolean = when (this) {
        is AnnotatedString -> value.isBlank()
        is Html -> value.isBlank()
        is Markdown -> value.isBlank()
        is String -> value.isBlank()
        is StringWithInlineContent -> value.isBlank()
        is AndroidTextWrapper -> false
        is ResId -> value == 0
    }

    fun isNotBlank(): Boolean = when (this) {
        is AnnotatedString -> value.isNotBlank()
        is Html -> value.isNotBlank()
        is Markdown -> value.isNotBlank()
        is String -> value.isNotBlank()
        is StringWithInlineContent -> value.isNotBlank()
        is AndroidTextWrapper -> true
        is ResId -> value != 0
    }
}

@OptIn(ExperimentalContracts::class)
fun AccorTextValue?.isNullOrBlank(): Boolean {
    contract { returns(false) implies (this@isNullOrBlank != null) }

    return when (this) {
        is AccorTextValue.AnnotatedString -> value.isBlank()
        is Html -> value.isBlank()
        is Markdown -> value.isBlank()
        is AccorTextValue.String -> value.isBlank()
        is StringWithInlineContent -> value.isBlank()
        is AndroidTextWrapper -> false
        is ResId -> value == 0
        null -> true
    }
}

sealed class AccorTextStyle(open val textStyle: TextStyle, open val textColor: AccorTextColor) {

    data class Custom(
        override val textStyle: TextStyle,
    ) : AccorTextStyle(textStyle, AccorTextColor.Custom(textStyle.color))

    data object H1 : AccorTextStyle(AccorTypography.h1, AccorTextColor.OnSurfaceHigh)

    data object H2 : AccorTextStyle(AccorTypography.h2, AccorTextColor.OnSurfaceHigh)

    data object Title1 : AccorTextStyle(AccorTypography.title1, AccorTextColor.OnSurfaceHigh)

    data object Title2 : AccorTextStyle(AccorTypography.title2, AccorTextColor.OnSurfaceHigh)

    data object Subtitle : AccorTextStyle(AccorTypography.subtitle, AccorTextColor.OnSurfaceHigh)

    data class Body1(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceMid,
    ) : AccorTextStyle(AccorTypography.body1, color)

    data class Body2(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceMid,
    ) : AccorTextStyle(AccorTypography.body2, color)

    data class Body2Strong(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceMid,
    ) : AccorTextStyle(AccorTypography.body2Strong, color)

    data class Body3(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceMid,
    ) : AccorTextStyle(AccorTypography.body3, color)

    data class Body3Strong(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceMid,
    ) : AccorTextStyle(AccorTypography.body3Strong, color)

    data class Cta(
        internal val color: AccorTextColor = AccorTextColor.Link,
    ) : AccorTextStyle(AccorTypography.cta, color)

    data class CtaLink(
        internal val color: AccorTextColor = AccorTextColor.Link,
    ) : AccorTextStyle(AccorTypography.ctaLink, color)

    data class Caption(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceLow,
    ) : AccorTextStyle(AccorTypography.caption, color)

    data class CaptionStrong(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceLow,
    ) : AccorTextStyle(AccorTypography.captionStrong, color)

    data class Caption2(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceLow,
    ) : AccorTextStyle(AccorTypography.caption2, color)

    data class Caption2Strong(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceLow,
    ) : AccorTextStyle(AccorTypography.caption2Strong, color)

    data class Chip(
        internal val color: AccorTextColor = AccorTextColor.OnSurfaceMid,
    ) : AccorTextStyle(AccorTypography.chip, color)
}

sealed class AccorTextColor {

    data class Custom(val color: Color) : AccorTextColor()
    data object Unspecified : AccorTextColor()
    data object OnInverse : AccorTextColor()
    data object Primary : AccorTextColor()
    data object OnPrimary : AccorTextColor()
    data object OnPrimaryContainer : AccorTextColor()
    data object OnSecondaryContainer : AccorTextColor()
    data object Accent : AccorTextColor()
    data object OnAccent : AccorTextColor()
    data object OnAccentContainer : AccorTextColor()
    data object Loyalty : AccorTextColor()
    data object OnLoyalty : AccorTextColor()
    data object OnLoyaltyContainerLow : AccorTextColor()
    data object OnLoyaltyContainerHigh : AccorTextColor()
    data object Offer : AccorTextColor()
    data object OnOffer : AccorTextColor()
    data object OnOfferContainerLow : AccorTextColor()
    data object OnOfferContainerHigh : AccorTextColor()
    data object Link : AccorTextColor()
    data object OnLink : AccorTextColor()
    data object Danger : AccorTextColor()
    data object OnDanger : AccorTextColor()
    data object OnDangerContainerLow : AccorTextColor()
    data object OnDangerContainerHigh : AccorTextColor()
    data object Success : AccorTextColor()
    data object OnSuccess : AccorTextColor()
    data object OnSuccessContainerLow : AccorTextColor()
    data object OnSuccessContainerHigh : AccorTextColor()
    data object Warning : AccorTextColor()
    data object OnWarning : AccorTextColor()
    data object OnWarningContainer : AccorTextColor()
    data object OnSurfaceLow : AccorTextColor()
    data object OnSurfaceMid : AccorTextColor()
    data object OnSurfaceHigh : AccorTextColor()
    data object Eco : AccorTextColor()
    data object OnEco : AccorTextColor()
    data object OnEcoContainerLow : AccorTextColor()
    data object OnEcoContainerHigh : AccorTextColor()
    data object OnFamily : AccorTextColor()
    data object Family : AccorTextColor()
    data object OnFamilyContainerLow : AccorTextColor()
    data object OnFamilyContainerHigh : AccorTextColor()

    @Composable
    operator fun invoke(): Color = when (this) {
        is Custom -> this.color
        is Unspecified -> Color.Unspecified
        is OnInverse -> AccorColor.NewColors.OnInverse
        is Primary -> AccorColor.NewColors.Primary
        is OnPrimary -> AccorColor.NewColors.OnPrimary
        is OnPrimaryContainer -> AccorColor.NewColors.OnPrimaryContainer
        is OnSecondaryContainer -> AccorColor.NewColors.OnSecondaryContainer
        is Accent -> AccorColor.NewColors.Accent
        is OnAccent -> AccorColor.NewColors.OnAccent
        is OnAccentContainer -> AccorColor.NewColors.OnAccentContainer
        is Loyalty -> AccorColor.NewColors.Loyalty
        is OnLoyalty -> AccorColor.NewColors.OnLoyalty
        is OnLoyaltyContainerLow -> AccorColor.NewColors.OnLoyaltyContainerLow
        is OnLoyaltyContainerHigh -> AccorColor.NewColors.OnLoyaltyContainerHigh
        is Offer -> AccorColor.NewColors.Offer
        is OnOffer -> AccorColor.NewColors.OnOffer
        is OnOfferContainerLow -> AccorColor.NewColors.OnOfferContainerLow
        is OnOfferContainerHigh -> AccorColor.NewColors.OnOfferContainerHigh
        is Link -> AccorColor.NewColors.Link
        is OnLink -> AccorColor.NewColors.OnLink
        is Danger -> AccorColor.NewColors.Danger
        is OnDanger -> AccorColor.NewColors.OnDanger
        is OnDangerContainerLow -> AccorColor.NewColors.OnDangerContainerLow
        is OnDangerContainerHigh -> AccorColor.NewColors.OnDangerContainerHigh
        is Success -> AccorColor.NewColors.Success
        is OnSuccess -> AccorColor.NewColors.OnSuccess
        is OnSuccessContainerLow -> AccorColor.NewColors.OnSuccessContainerLow
        is OnSuccessContainerHigh -> AccorColor.NewColors.OnSuccessContainerHigh
        is Warning -> AccorColor.NewColors.Warning
        is OnWarning -> AccorColor.NewColors.OnWarning
        is OnWarningContainer -> AccorColor.NewColors.OnWarningContainer
        is OnSurfaceLow -> AccorColor.NewColors.OnSurfaceLow
        is OnSurfaceMid -> AccorColor.NewColors.OnSurfaceMid
        is OnSurfaceHigh -> AccorColor.NewColors.OnSurfaceHigh
        is Eco -> AccorColor.NewColors.Eco
        is OnEco -> AccorColor.NewColors.OnEco
        is OnEcoContainerLow -> AccorColor.NewColors.OnEcoContainerLow
        is OnEcoContainerHigh -> AccorColor.NewColors.OnEcoContainerHigh
        is OnFamily -> AccorColor.NewColors.OnFamily
        is Family -> AccorColor.NewColors.Family
        is OnFamilyContainerLow -> AccorColor.NewColors.OnFamilyContainerLow
        is OnFamilyContainerHigh -> AccorColor.NewColors.OnFamilyContainerHigh
    }
}

enum class InlineContentPosition {
    START,
    END
}

@Preview(name = "AccorText (Light)", uiMode = UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorText (Dark)", uiMode = UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorTextPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorText(
                text = AccorTextValue.String("Color Custom"),
                style = AccorTextStyle.Custom(TextStyle(AccorColor.NewColors.Gold)),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color Unspecified"),
                style = AccorTextStyle.Body1(AccorTextColor.Unspecified),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color Link"),
                style = AccorTextStyle.Body1(AccorTextColor.Link),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnInverse"),
                style = AccorTextStyle.Body1(AccorTextColor.OnInverse),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnPrimary"),
                style = AccorTextStyle.Body1(AccorTextColor.OnPrimary),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnPrimaryContainer"),
                style = AccorTextStyle.Body1(AccorTextColor.OnPrimaryContainer),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSecondaryContainer"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSecondaryContainer),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnAccent"),
                style = AccorTextStyle.Body1(AccorTextColor.OnAccent),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnAccentContainer"),
                style = AccorTextStyle.Body1(AccorTextColor.OnAccentContainer),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnLoyalty"),
                style = AccorTextStyle.Body1(AccorTextColor.OnLoyalty),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnLoyaltyContainerLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnLoyaltyContainerLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnLoyaltyContainerHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnLoyaltyContainerHigh),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnOffer"),
                style = AccorTextStyle.Body1(AccorTextColor.OnOffer),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnOfferContainerLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnOfferContainerLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnOfferContainerHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnOfferContainerHigh),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnLink"),
                style = AccorTextStyle.Body1(AccorTextColor.OnLink),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnDanger"),
                style = AccorTextStyle.Body1(AccorTextColor.OnDanger),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnDangerContainerLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnDangerContainerLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnDangerContainerHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnDangerContainerHigh),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSuccess"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSuccess),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSuccessContainerLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSuccessContainerLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSuccessContainerHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSuccessContainerHigh),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnWarning"),
                style = AccorTextStyle.Body1(AccorTextColor.OnWarning),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnWarningContainer"),
                style = AccorTextStyle.Body1(AccorTextColor.OnWarningContainer),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSurfaceLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSurfaceLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSurfaceMid"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSurfaceMid),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnSurfaceHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnSurfaceHigh),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnEco"),
                style = AccorTextStyle.Body1(AccorTextColor.OnEco),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnEcoContainerLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnEcoContainerLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnEcoContainerHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnEcoContainerHigh),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnFamily"),
                style = AccorTextStyle.Body1(AccorTextColor.OnFamily),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnFamilyContainerLow"),
                style = AccorTextStyle.Body1(AccorTextColor.OnFamilyContainerLow),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("Color OnFamilyContainerHigh"),
                style = AccorTextStyle.Body1(AccorTextColor.OnFamilyContainerHigh),
                testTagComponent = "",
            )
        }
    }
}

private val DEFAULT_MARKDOWN_TEXT_SPACING = 6.sp
