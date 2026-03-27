@file:Suppress("MagicNumber")

package com.accor.designsystem.compose.karaoke

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextMotion
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey60
import com.accor.designsystem.compose.AccorColor.Raw.Stratos24
import com.accor.designsystem.compose.AccorColor.Raw.Stratos36
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextStyle.H2
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorBlur
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.delay
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

@Suppress("CyclomaticComplexMethod")
@Composable
fun AccorKaraoke(
    modifier: Modifier = Modifier,
    textList: PersistentList<String>,
    startAnimation: Boolean = true,
    textHeightSpacer: Dp = 24.dp,
    readTextSpanStyle: SpanStyle = H2.textStyle.toSpanStyle(),
    nextCharSpanStyle: SpanStyle = H2.textStyle.copy(color = NavalGrey60).toSpanStyle(),
    nextNextCharSpanStyle: SpanStyle = H2.textStyle.copy(color = Stratos36).toSpanStyle(),
    unreadTextSpanStyle: SpanStyle = H2.textStyle.copy(color = Stratos24).toSpanStyle(),
    textAlign: TextAlign = TextAlign.Start,
    blurFollowingLines: Boolean = true,
    animationSpeed: Duration = 10.milliseconds,
    autoScroll: Boolean = true,
    delayBeforeAnimation: Duration = 1.seconds,
    bottomHeightSpacer: Dp = 0.dp,
    readingLineScale: Float = 1.0F,
    previousReadingLineScale: Float = 0.98F,
    delayAfterFirstTextAnimationCompleted: Duration? = null,
    onFirstTextAnimationCompleted: (() -> Unit)? = null,
    onAnimationCompleted: (() -> Unit)? = null,
    testTagComponent: String,
) {
    if (!startAnimation) return
    val lineIndexes = remember { mutableStateListOf<Int>().apply { addAll(List(textList.size) { 0 }) } }
    val currentLineIndex = remember { mutableStateListOf(0) }
    val lazyListState = rememberLazyListState()
    LaunchedEffect(textList) {
        delay(delayBeforeAnimation)
        textList.forEachIndexed { lineIndex, lineText ->
            if (autoScroll) {
                lazyListState.animateScrollToItem(
                    index = if (lineIndex > 0) lineIndex - 1 else lineIndex,
                )
            }
            currentLineIndex[0] = lineIndex
            while (lineIndexes[lineIndex] < lineText.length) {
                delay(animationSpeed)
                lineIndexes[lineIndex]++
            }
            if (lineIndex == 0) {
                delayAfterFirstTextAnimationCompleted?.let { delay(it) }
                onFirstTextAnimationCompleted?.invoke()
            }
        }
        onAnimationCompleted?.invoke()
    }
    LazyColumn(
        modifier = modifier
            .accorTestTag(
                type = AccorTestTag.Type.View,
                component = testTagComponent,
            ),
        verticalArrangement = Arrangement.spacedBy(
            space = textHeightSpacer,
            alignment = Alignment.Top,
        ),
        state = lazyListState,
    ) {
        itemsIndexed(textList) { lineIndex, lineText ->
            val animatedText = buildAnnotatedString {
                val isCurrentLine = lineIndex == currentLineIndex[0]
                lineText.forEachIndexed { charIndex, char ->
                    when {
                        charIndex < lineIndexes[lineIndex] -> {
                            // Already read char
                            withStyle(style = if (isCurrentLine) readTextSpanStyle else unreadTextSpanStyle) {
                                append(char)
                            }
                        }

                        charIndex == lineIndexes[lineIndex] && lineIndexes[lineIndex] > 0 -> {
                            // Next char to be read
                            withStyle(style = nextCharSpanStyle) {
                                append(char)
                            }
                        }

                        charIndex == lineIndexes[lineIndex] + 1 -> {
                            // Second char after the character read
                            withStyle(style = nextNextCharSpanStyle) {
                                append(char)
                            }
                        }

                        else -> {
                            // Not read char
                            withStyle(style = unreadTextSpanStyle) {
                                append(char)
                            }
                        }
                    }
                }
            }
            val animatedScale by animateFloatAsState(
                targetValue = if (lineIndex == currentLineIndex[0]) readingLineScale else previousReadingLineScale,
                animationSpec = tween(1000),
                label = "animatedScale",
            )
            val animatedAlpha by animateFloatAsState(
                targetValue = if (blurFollowingLines && lineIndex > currentLineIndex[0]) 0.3F else 1F,
                animationSpec = tween(1000),
                label = "animatedAlpha",
            )
            val animatedBlur by animateDpAsState(
                targetValue = if (blurFollowingLines && lineIndex > currentLineIndex[0]) 16.dp else 0.dp,
                animationSpec = tween(1000),
                label = "animatedBlur",
            )
            AccorText(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .graphicsLayer {
                        scaleX = animatedScale
                        scaleY = animatedScale
                        alpha = animatedAlpha
                    }
                    .accorBlur(animatedBlur),
                text = AccorTextValue.AnnotatedString(
                    value = animatedText,
                    textAlign = textAlign,
                ),
                style = AccorTextStyle.Custom(
                    textStyle = AccorTypography.h2.copy(textMotion = TextMotion.Animated)
                ),
                testTagComponent = testTagComponent + lineIndex,
            )
        }
        item {
            Spacer(modifier = Modifier.height(bottomHeightSpacer))
        }
    }
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .height(300.dp)
                .background(MaterialTheme.colors.background),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            AccorKaraoke(
                modifier = Modifier
                    .padding(all = 48.dp),
                textList = persistentListOf(
                    "Mais que disent tous ces chiffres sur vous ?",
                    "Quel voyageur êtes-vous ? Nous allons essayer de deviner …",
                    "Mais que disent tous ces chiffres sur vous ?",
                    "Quel voyageur êtes-vous ? Nous allons essayer de deviner …",
                ),
                animationSpeed = 30.milliseconds,
                testTagComponent = "",
            )
        }
    }
}
