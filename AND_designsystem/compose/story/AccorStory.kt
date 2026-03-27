@file:Suppress("LongMethod", "LongParameterList")

package com.accor.designsystem.compose.story

import android.os.Parcelable
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorButtonPrimary
import com.accor.designsystem.compose.button.AccorButtonTextLink
import com.accor.designsystem.compose.card.AccorCard
import com.accor.designsystem.compose.card.AccorCardDefaults
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPagerIndicator
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPagerIndicatorColors
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPagerIndicatorMode
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.iconbutton.AccorIconButtonDefaults
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.windowinsets.navigationBarsPaddingBottom
import com.accor.designsystem.compose.painter.coilPainter
import com.accor.designsystem.compose.story.AccorStoryPage.AccorStoryBackground
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.video.AccorVideoPlayerFirstFrame
import com.accor.designsystem.compose.video.AccorVideoPlayerMediaItem
import com.accor.designsystem.compose.video.BackgroundVideo
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.accor.BackgroundDefault
import com.accor.designsystem.utils.enableEdgeToEdge
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue
import android.graphics.Color as GraphicColor

@Composable
fun AccorStory(
    modifier: Modifier = Modifier,
    isFullscreen: Boolean = true,
    headerInfo: AccorStoryInfo,
    pages: List<AccorStoryPage>,
    currentPagePosition: Int,
    nextButtonText: String,
    skipButtonText: String,
    getStartedButtonText: String,
    onPageChanged: (pagePosition: Int) -> Unit,
    onComplete: () -> Unit,
    onSkip: () -> Unit,
    onExit: () -> Unit,
) {
    val context = LocalContext.current
    var currentPage by remember { mutableIntStateOf(currentPagePosition) }
    val isInDarkMode = pages[currentPage].background.forceDarkMode || !MaterialTheme.colors.isLight

    LaunchedEffect(currentPagePosition) {
        currentPage = currentPagePosition
    }

    if (isFullscreen) {
        LaunchedEffect(isInDarkMode) {
            context.enableEdgeToEdge(
                darkStatusBar = isInDarkMode,
                darkNavigationBar = isInDarkMode,
            )
        }
    }

    PreloadImages(pages.map { it.background })

    AccorTheme(isInDarkTheme = isInDarkMode) {
        val background = pages[currentPage].background
        Box(
            modifier = modifier
                .accorFillMaxSize()
                .storyNavigation(
                    onPrevious = {
                        if (currentPage > 0) {
                            onPageChanged(currentPage.dec())
                        }
                    },
                    onNext = {
                        if (currentPage < pages.lastIndex) {
                            onPageChanged(currentPage.inc())
                        }
                    },
                )
                .onlyIf(background is AccorStoryBackground.FullScreenBrush) {
                    val fullScreenBrushBackground = background as? AccorStoryBackground.FullScreenBrush
                    fullScreenBrushBackground?.let { background(brush = background.brush) } ?: this
                },
        ) {
            BackgroundContent(pages[currentPage].background)
            Column(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .onlyIf(isFullscreen) {
                        statusBarsPadding()
                    }
                    .onlyIf(isFullscreen && background !is AccorStoryBackground.FullScreenBrush) {
                        navigationBarsPaddingBottom()
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AccorHorizontalPagerIndicator(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 16.dp),
                    currentPage = currentPage,
                    pageCount = pages.size,
                    mode = AccorHorizontalPagerIndicatorMode.STEPPER,
                    colors = AccorHorizontalPagerIndicatorColors.Custom(
                        selectedColor = AccorStoryColor.Stepper,
                        unselectedColor = AccorStoryColor.Stepper.copy(alpha = 0.3f),
                    ),
                )
                StoryHeader(headerInfo, onExit)
                pages[currentPage].Content(
                    Modifier
                        .accorFillMaxWidth(supportLargeScreen = true)
                        .weight(1f)
                        .padding(
                            start = 32.dp,
                            top = 40.dp,
                            end = 32.dp,
                        ),
                    currentPage,
                )
                Spacer(modifier = Modifier.height(32.dp))
                if (pages[currentPage].displayFooter) {
                    StoryFooter(
                        modifier = Modifier
                            .accorFillMaxWidth(supportLargeScreen = true),
                        isSkippable = pages[currentPage].isSkippable,
                        nextButtonText = nextButtonText,
                        skipButtonText = skipButtonText,
                        getStartedButtonText = getStartedButtonText,
                        onComplete = onComplete,
                        onSkip = onSkip,
                        onNext = {
                            if (currentPage < pages.lastIndex) {
                                onPageChanged(currentPage.inc())
                            }
                        },
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

private fun Modifier.storyNavigation(
    onPrevious: () -> Unit,
    onNext: () -> Unit,
): Modifier {
    var boxWidth: Int? = null
    return pointerInput(Unit) {
        detectTapGestures(
            onTap = {
                boxWidth?.let { width ->
                    if (it.x < width / 2) onPrevious() else onNext()
                }
            },
        )
    }.onGloballyPositioned { coordinates -> boxWidth = coordinates.size.width }
}

@Composable
private fun StoryHeader(headerInfo: AccorStoryInfo, onExit: () -> Unit) {
    val backgroundColor = when (headerInfo) {
        is AccorStoryInfo.Local -> {
            headerInfo.pictoBackgroundColor.takeIf { it.isSpecified } ?: AccorStoryColor.LogoBackground
        }

        is AccorStoryInfo.Remote -> {
            headerInfo.pictoBackgroundColor?.let { Color(GraphicColor.parseColor(it)) }
                ?: AccorStoryColor.LogoBackground
        }
    }
    Row(
        modifier = Modifier
            .accorFillMaxWidth()
            .padding(start = 32.dp, top = 8.dp, end = 18.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AccorCard(
            modifier = Modifier.size(40.dp),
            elevation = 6.dp,
            border = BorderStroke(1.dp, AccorStoryColor.LogoOutline),
            shape = CircleShape,
            colors = AccorCardDefaults.elevatedCardColors(containerColor = backgroundColor),
            testTagComponent = "logo",
        ) {
            when (headerInfo) {
                is AccorStoryInfo.Local -> {
                    Box(
                        modifier = Modifier.accorFillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        AccorImage(
                            imageVector = headerInfo.pictoImageVector,
                            colorFilter = headerInfo.pictoColor.takeIf { it.isSpecified }?.let { ColorFilter.tint(it) },
                            contentDescription = null,
                            testTagComponent = "image",
                        )
                    }
                }

                is AccorStoryInfo.Remote -> {
                    AccorImage(
                        modifier = Modifier
                            .accorFillMaxSize()
                            .padding(8.dp),
                        url = headerInfo.pictoUrl,
                        placeholder = painterResource(R.drawable.placeholder_1_1),
                        colorFilter = headerInfo.pictoColor?.let {
                            ColorFilter.tint(Color(GraphicColor.parseColor(it)))
                        },
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        testTagComponent = "image",
                    )
                }
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        AccorText(
            text = AccorTextValue.String(headerInfo.title),
            style = AccorTextStyle.Body3Strong(
                color = if (MaterialTheme.colors.isLight) AccorTextColor.OnSurfaceMid else AccorTextColor.OnSurfaceHigh,
            ),
            testTagComponent = "title",
        )
        Spacer(modifier = Modifier.weight(1f))
        AccorIconButton(
            modifier = Modifier.size(40.dp),
            iconImageVector = Icons.Filled.Close,
            iconContentDescription = null,
            colors = AccorIconButtonDefaults.iconButtonColors(contentColor = AccorStoryColor.Stepper),
            testTagComponent = "topAppBarBack",
            onClick = onExit,
        )
    }
}

@Composable
fun StoryFooter(
    modifier: Modifier = Modifier,
    isSkippable: Boolean,
    nextButtonText: String,
    skipButtonText: String,
    getStartedButtonText: String,
    onComplete: () -> Unit,
    onSkip: () -> Unit,
    onNext: () -> Unit,
) {
    Column(
        modifier = modifier
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        AccorButtonPrimary(
            modifier = Modifier.accorFillMaxWidth(),
            text = if (isSkippable) nextButtonText else getStartedButtonText,
            testTagComponent = if (isSkippable) BUTTON_NEXT_TEST_TAG else BUTTON_GET_STARTED_TEST_TAG,
            onClick = if (isSkippable) onNext else onComplete,
        )

        if (isSkippable) {
            AccorButtonTextLink(
                text = skipButtonText,
                testTagComponent = BUTTON_SKIP_TEST_TAG,
                onClick = onSkip,
            )
        }
    }
}

@Suppress("LongMethod")
@Composable
private fun BackgroundContent(background: AccorStoryBackground) {
    Box(
        modifier = Modifier
            .accorFillMaxSize()
            .onlyIf(background.forceDarkMode && background !is AccorStoryBackground.FullScreenBrush) {
                drawWithContent {
                    drawContent()
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = OVERLAY_ALPHA_START),
                                Color.Black.copy(alpha = OVERLAY_ALPHA_MIDDLE),
                                Color.Black.copy(alpha = OVERLAY_ALPHA_END),
                            ),
                        ),
                    )
                }.background(Color.Black)
            },
    ) {
        when (background) {
            is AccorStoryBackground.Default -> {
                AccorImage(
                    modifier = Modifier.accorFillMaxSize(),
                    imageVector = AccorIcons.BackgroundDefault,
                    contentDescription = null,
                    alignment = Alignment.Center,
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.tint(AccorStoryColor.BackgroundTint),
                    testTagComponent = "background",
                )
            }

            is AccorStoryBackground.Painter -> {
                AccorImage(
                    modifier = Modifier.accorFillMaxSize(),
                    painter = background.painter,
                    contentDescription = null,
                    alignment = Alignment.Center,
                    contentScale = ContentScale.Crop,
                    testTagComponent = "background",
                )
            }

            is AccorStoryBackground.ImageUrl -> {
                AccorImage(
                    modifier = Modifier.accorFillMaxSize(),
                    imageVector = AccorIcons.BackgroundDefault,
                    contentDescription = null,
                    alignment = Alignment.Center,
                    contentScale = ContentScale.Crop,
                    colorFilter = ColorFilter.tint(AccorStoryColor.BackgroundTint),
                    testTagComponent = "backgroundPlaceholder",
                )
                AccorImage(
                    modifier = Modifier.accorFillMaxSize(),
                    url = background.url,
                    contentDescription = null,
                    alignment = Alignment.Center,
                    contentScale = ContentScale.Crop,
                    testTagComponent = "background",
                )
            }

            is AccorStoryBackground.Video -> {
                BackgroundVideo(
                    mediaItem = AccorVideoPlayerMediaItem.Raw(background.rawResId),
                    firstFrame = background.firstFrameResId?.let { AccorVideoPlayerFirstFrame.Drawable(it) },
                )
            }

            is AccorStoryBackground.VideoUrl -> {
                BackgroundVideo(
                    mediaItem = AccorVideoPlayerMediaItem.Url(background.url),
                    firstFrame = background.firstFrameUrl?.let { AccorVideoPlayerFirstFrame.Url(it) },
                )
            }

            is AccorStoryBackground.FullScreenBrush -> {}
        }
    }
}

@Composable
private fun PreloadImages(backgrounds: List<AccorStoryBackground>) {
    backgrounds
        .filterIsInstance<AccorStoryBackground.ImageUrl>()
        .forEach { coilPainter(imageUrl = it.url) }
}

@Parcelize
sealed class AccorStoryInfo(open val title: String) : Parcelable {

    data class Local(
        override val title: String,
        val pictoImageVector: @RawValue ImageVector,
        val pictoColor: @RawValue Color = Color.Unspecified,
        val pictoBackgroundColor: @RawValue Color = Color.Unspecified,
    ) : AccorStoryInfo(title)

    data class Remote(
        override val title: String,
        val pictoUrl: String,
        val pictoColor: String? = null,
        val pictoBackgroundColor: String? = null,
    ) : AccorStoryInfo(title)
}

private const val OVERLAY_ALPHA_START = 0.22f
private const val OVERLAY_ALPHA_MIDDLE = 0.2f
private const val OVERLAY_ALPHA_END = 0.6f
private const val BUTTON_NEXT_TEST_TAG = "button next"
private const val BUTTON_GET_STARTED_TEST_TAG = "button get started"
private const val BUTTON_SKIP_TEST_TAG = "button skip"
