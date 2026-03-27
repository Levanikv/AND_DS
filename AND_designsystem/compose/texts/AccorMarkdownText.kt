package com.accor.designsystem.compose.texts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.halilibo.richtext.markdown.Markdown
import com.halilibo.richtext.ui.HeadingStyle
import com.halilibo.richtext.ui.ListStyle
import com.halilibo.richtext.ui.RichTextStyle
import com.halilibo.richtext.ui.material3.RichText
import com.halilibo.richtext.ui.string.RichTextStringStyle

// Please use AccorText(text = AccorTextValue.Markdown()) instead
@Composable
internal fun AccorMarkdownText(
    modifier: Modifier = Modifier,
    text: String,
    style: AccorTextStyle,
    paragraphSpacing: TextUnit,
    listItemSpacing: TextUnit,
    onLinkClicked: ((String) -> Unit)? = null,
) {
    CompositionLocalProvider(LocalTextStyle provides style.textStyle) {
        RichText(
            modifier = modifier,
            style = RichTextStyle(
                paragraphSpacing = paragraphSpacing,
                headingStyle = getHeadingStyle(style.textStyle, style.textColor()),
                listStyle = ListStyle(itemSpacing = listItemSpacing),
                stringStyle = RichTextStringStyle(
                    linkStyle = style.textStyle.toSpanStyle().copy(
                        color = AccorColor.NewColors.Link,
                        textDecoration = TextDecoration.Underline,
                    ),
                ),
            ),
        ) {
            Markdown(content = text, onLinkClicked = onLinkClicked)
        }
    }
}

@Suppress("MagicNumber")
private fun getHeadingStyle(textStyle: TextStyle, color: Color): HeadingStyle = { level, _ ->
    when (level) {
        0 -> AccorTextStyle.H1.textStyle
        1 -> AccorTextStyle.H2.textStyle
        2 -> AccorTextStyle.Title1.textStyle
        3 -> AccorTextStyle.Title2.textStyle
        4 -> AccorTextStyle.Subtitle.textStyle
        else -> textStyle
    }.copy(color = color)
}

@AccorPreviews
@Composable
private fun AccorMarkdownTextPreview() {
    AccorTheme {
        Box(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorMarkdownText(
                text = """
                    This is basic text  
                    This is **bold text**  
                    This is *italic text*
                    1. This is [réduire l’empreinte](https://google.com) *italic text*
                    2. This is *italic text*
                    3. This is *italic text*
                    """.trimIndent(),
                paragraphSpacing = 6.sp,
                listItemSpacing = 6.sp,
                style = AccorTextStyle.Body1(),
            )
        }
    }
}
