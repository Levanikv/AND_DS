package com.accor.designsystem.compose.texts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.utils.preview.AccorPreviews

// Please use AccorText(text = AccorTextValue.Html()) instead
@Composable
internal fun HtmlText(
    modifier: Modifier = Modifier,
    text: String,
    style: AccorTextStyle,
    textAlign: TextAlign = TextAlign.Start,
    overflow: TextOverflow = TextOverflow.Clip,
    maxLines: Int = Int.MAX_VALUE,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    onLinkClick: ((url: String) -> Unit)? = null,
) {
    com.ireward.htmlcompose.HtmlText(
        modifier = modifier,
        text = text,
        linkClicked = onLinkClick,
        style = style.textStyle.merge(textAlign = textAlign, color = style.textColor()),
        fontSize = style.textStyle.fontSize,
        overflow = overflow,
        maxLines = maxLines,
        onTextLayout = onTextLayout,
        URLSpanStyle = SpanStyle(
            color = AccorColor.NewColors.Link,
            textDecoration = MaterialTheme.colors.isLight.takeUnless { it }?.let { TextDecoration.Underline },
            fontWeight = FontWeight.Bold,
        ),
    )
}

@AccorPreviews
@Composable
private fun HtmlTextPreview() {
    AccorTheme {
        Box(modifier = Modifier.background(MaterialTheme.colors.background)) {
            HtmlText(
                text = "This is <b>bold</b><br/>" +
                    "This is <u>underlined</u><br/>" +
                    "This is <i>italic</i><br/>" +
                    "T<b>hi<i>s i<u>s f</b>uc</u>ked u</i>p<br/>" +
                    "End error </b><br/>" +
                    "<b>Start error",
                style = AccorTextStyle.Body1(),
            )
        }
    }
}
