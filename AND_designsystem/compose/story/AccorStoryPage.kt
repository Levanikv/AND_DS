package com.accor.designsystem.compose.story

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.modifier.scroll.accorVerticalScroll
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import java.io.Serializable

data class AccorStoryPage(
    val background: AccorStoryBackground,
    val displayFooter: Boolean = true,
    val isSkippable: Boolean,
    val template: AccorStoryTemplate,
) : Serializable {

    @Composable
    fun Content(modifier: Modifier, currentPage: Int) {
        when (template) {
            is AccorStoryTemplate.Custom -> template.content(modifier)
            is AccorStoryTemplate.Animated ->
                AnimatedStory(
                    modifier,
                    template,
                    currentPage
                )

            is AccorStoryTemplate.Fullscreen ->
                FullscreenStory(
                    modifier,
                    template
                )

            is AccorStoryTemplate.Bulleted ->
                BulletedStory(
                    modifier,
                    template
                )
        }
    }

    @Composable
    private fun AnimatedStory(
        modifier: Modifier,
        template: AccorStoryTemplate.Animated,
        currentPage: Int,
    ) {
        Column(modifier = modifier.accorVerticalScroll(rememberScrollState())) {
            if (!template.supertitle.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.supertitle.uppercase()),
                    style = AccorTextStyle.Body3Strong(
                        color = if (MaterialTheme.colors.isLight) AccorTextColor.OnSurfaceLow
                        else AccorTextColor.OnSurfaceHigh,
                    ),
                    testTagComponent = "surtitle",
                )
            }
            Spacer(Modifier.height(4.dp))
            if (!template.title.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.title),
                    style = AccorTextStyle.H1,
                    testTagComponent = "title",
                )
            }
            Spacer(Modifier.height(30.dp))
            template.animation?.let {
                when (it) {
                    is StoryAnimation.Local -> StoryAnimation(
                        lottieRawRes = it.animation,
                        currentPage = currentPage,
                    )

                    is StoryAnimation.Remote -> StoryAnimation(
                        lottieAssetAsString = it.animation,
                        currentPage = currentPage,
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
            if (!template.body.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.body),
                    style = AccorTextStyle.Subtitle,
                    testTagComponent = "body",
                )
            }
            Spacer(Modifier.height(8.dp))
            if (!template.bodyExtended.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.bodyExtended),
                    style = AccorTextStyle.Body2(
                        color = if (MaterialTheme.colors.isLight) AccorTextColor.OnSurfaceMid
                        else AccorTextColor.OnSurfaceHigh,
                    ),
                    testTagComponent = "bodyExtended",
                )
            }
        }
    }

    @Suppress("MagicNumber")
    @Composable
    private fun FullscreenStory(modifier: Modifier, template: AccorStoryTemplate.Fullscreen) {
        Column(
            modifier = modifier.accorVerticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Bottom
        ) {
            template.icon?.let {
                AccorIcon(
                    modifier = Modifier
                        .offset((-8).dp, 0.dp)
                        .size(58.dp),
                    imageVector = template.icon,
                    contentDescription = null,
                    testTagComponent = "icon",
                )
                Spacer(Modifier.height(8.dp))
            }
            if (!template.supertitle.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.supertitle.uppercase()),
                    style = AccorTextStyle.Body3Strong(
                        color = if (MaterialTheme.colors.isLight) AccorTextColor.OnSurfaceLow
                        else AccorTextColor.OnSurfaceHigh,
                    ),
                    testTagComponent = "surtitle",
                )
            }
            Spacer(Modifier.height(4.dp))
            if (!template.title.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.title),
                    style = AccorTextStyle.H1,
                    testTagComponent = "title",
                )
            }
            Spacer(Modifier.height(16.dp))
            if (!template.body.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.body),
                    style = AccorTextStyle.Body2Strong(
                        color = if (MaterialTheme.colors.isLight) AccorTextColor.OnSurfaceMid
                        else AccorTextColor.OnSurfaceHigh,
                    ),
                    testTagComponent = "body",
                )
            }
        }
    }

    @Composable
    private fun BulletedStory(modifier: Modifier, template: AccorStoryTemplate.Bulleted) {
        Column(
            modifier = modifier.accorVerticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Bottom
        ) {
            if (!template.supertitle.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.supertitle.uppercase()),
                    style = AccorTextStyle.Body3Strong(
                        color = if (MaterialTheme.colors.isLight) AccorTextColor.OnSurfaceLow
                        else AccorTextColor.OnSurfaceHigh
                    ),
                    testTagComponent = "surtitle",
                )
            }
            Spacer(Modifier.height(4.dp))
            if (!template.title.isNullOrBlank()) {
                AccorText(
                    text = AccorTextValue.String(template.title),
                    style = AccorTextStyle.H1,
                    testTagComponent = "surtitle",
                )
            }
            Spacer(Modifier.height(12.dp))
            template.bullet?.forEachIndexed { index, text ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    AccorIcon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colors.primary,
                        testTagComponent = "bullet#$index",
                    )
                    AccorText(
                        text = AccorTextValue.String(text),
                        style = AccorTextStyle.Title1,
                        testTagComponent = "bullet#$index",
                    )
                }
            }
        }
    }

    sealed class AccorStoryBackground(val forceDarkMode: Boolean) : Serializable {

        data object Default : AccorStoryBackground(false)

        data class Painter(val painter: androidx.compose.ui.graphics.painter.Painter) :
            AccorStoryBackground(true)

        data class ImageUrl(val url: String) :
            AccorStoryBackground(true)

        data class Video(
            @RawRes
            val rawResId: Int,
            @DrawableRes
            val firstFrameResId: Int? = null,
        ) : AccorStoryBackground(true)

        data class VideoUrl(val url: String, val firstFrameUrl: String? = null) :
            AccorStoryBackground(true)

        data class FullScreenBrush(
            val brush: Brush,
        ) : AccorStoryBackground(true)
    }

    sealed interface AccorStoryTemplate : Serializable {

        data class Custom(val content: @Composable (Modifier) -> Unit) :
            AccorStoryTemplate

        data class Animated(
            val supertitle: String? = null,
            val title: String? = null,
            val incentive: String? = null,
            val body: String? = null,
            val bodyExtended: String? = null,
            val animation: StoryAnimation? = null,
        ) : AccorStoryTemplate

        data class Fullscreen(
            val icon: ImageVector? = null,
            val supertitle: String? = null,
            val title: String? = null,
            val body: String? = null,
        ) : AccorStoryTemplate

        data class Bulleted(
            val supertitle: String? = null,
            val title: String? = null,
            val bullet: ArrayList<String>? = null,
        ) : AccorStoryTemplate
    }

    sealed interface StoryAnimation : Serializable {
        data class Local(
            @RawRes
            val animation: Int,
        ) : StoryAnimation

        data class Remote(val animation: String) : StoryAnimation
    }
}
