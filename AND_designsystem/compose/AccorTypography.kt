package com.accor.designsystem.compose

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue

object AccorTypography {

    val h1: TextStyle = TextStyle(
        letterSpacing = 0.25.sp,
        fontSize = 34.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        lineHeight = 40.sp,
    )
    val h2: TextStyle = TextStyle(
        letterSpacing = 0.10.sp,
        fontSize = 28.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        lineHeight = 34.sp,
    )
    val title1: TextStyle = TextStyle(
        letterSpacing = 0.15.sp,
        fontSize = 24.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        lineHeight = 28.sp,
    )
    val title2: TextStyle = TextStyle(
        letterSpacing = 0.15.sp,
        fontSize = 20.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        lineHeight = 24.sp,
    )
    val subtitle: TextStyle = TextStyle(
        letterSpacing = 0.15.sp,
        fontSize = 17.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 24.sp,
    )
    val body1: TextStyle = TextStyle(
        letterSpacing = 0.15.sp,
        fontSize = 17.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        lineHeight = 24.sp,
    )
    val body2: TextStyle = TextStyle(
        letterSpacing = 0.25.sp,
        fontSize = 14.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        lineHeight = 18.sp,
    )
    val body2Strong: TextStyle = body2.copy(fontWeight = FontWeight.SemiBold)
    val body3: TextStyle = TextStyle(
        letterSpacing = 0.25.sp,
        fontSize = 13.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        lineHeight = 18.sp,
    )
    val body3Strong: TextStyle = body3.copy(fontWeight = FontWeight.SemiBold)
    val cta: TextStyle = TextStyle(
        letterSpacing = 0.75.sp,
        fontSize = 16.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        lineHeight = 24.sp,
    )
    val ctaLink: TextStyle = TextStyle(
        letterSpacing = 0.25.sp,
        fontSize = 14.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 20.sp,
    )
    val caption: TextStyle = TextStyle(
        letterSpacing = 0.4.sp,
        fontSize = 12.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        lineHeight = 16.sp,
    )
    val captionStrong: TextStyle = caption.copy(fontWeight = FontWeight.Medium)
    val caption2: TextStyle = TextStyle(
        letterSpacing = 0.4.sp,
        fontSize = 10.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        lineHeight = 12.sp,
    )
    val caption2Strong: TextStyle = caption2.copy(fontWeight = FontWeight.Medium)
    val chip: TextStyle = TextStyle(
        letterSpacing = 0.4.sp,
        fontSize = 11.sp,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        lineHeight = 16.sp,
    )

    fun TextStyle.accorShadow(): TextStyle = this.copy(
        shadow = Shadow(
            color = Color.Black.copy(alpha = 0.4f),
            offset = Offset(x = 0f, y = 2f),
            blurRadius = 6.0f,
        )
    )
}

@Preview(name = "AccorTypography (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorTypography (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorTypographyPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorText(
                text = AccorTextValue.String("h1"),
                style = AccorTextStyle.H1,
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("h2"),
                style = AccorTextStyle.H2,
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("title1"),
                style = AccorTextStyle.Title1,
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("title2"),
                style = AccorTextStyle.Title2,
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("subtitle"),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("body1"),
                style = AccorTextStyle.Body1(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("body2"),
                style = AccorTextStyle.Body2(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("body2Strong"),
                style = AccorTextStyle.Body2Strong(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("body3"),
                style = AccorTextStyle.Body3(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("body3Strong"),
                style = AccorTextStyle.Body3Strong(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("cta"),
                style = AccorTextStyle.Cta(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("ctaLink"),
                style = AccorTextStyle.CtaLink(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("caption"),
                style = AccorTextStyle.Caption(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("captionStrong"),
                style = AccorTextStyle.CaptionStrong(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("caption2"),
                style = AccorTextStyle.Caption2(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("caption2Strong"),
                style = AccorTextStyle.Caption2Strong(),
                testTagComponent = "",
            )
            AccorText(
                text = AccorTextValue.String("chip"),
                style = AccorTextStyle.Chip(),
                testTagComponent = "",
            )
        }
    }
}
