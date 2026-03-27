package com.accor.designsystem.compose.carousel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPager
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPagerIndicator
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPagerIndicatorColors
import com.accor.designsystem.compose.horizontalpager.AccorHorizontalPagerIndicatorMode
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag.Type
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxHeight
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.compose.utils.spMaxScale
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

@JvmName("AccorCarouselPainter")
@Composable
fun AccorCarousel(
    modifier: Modifier = Modifier,
    images: ImmutableList<Painter>,
    testTagComponent: String,
    defaultIndex: Int = 0,
    gradient: Boolean = true,
    pagerIndicator: Boolean = true,
    onClick: ((Int) -> Unit)? = null,
) {
    AccorCarousel(
        medias = images.map {
            AccorCarouselMedia(it)
        }.toImmutableList(),
        testTagComponent = testTagComponent,
        modifier = modifier,
        defaultIndex = defaultIndex,
        gradient = gradient,
        pagerIndicator = pagerIndicator,
        onClick = onClick
    )
}

@JvmName("AccorCarouselMedia")
@Composable
fun AccorCarousel(
    modifier: Modifier = Modifier,
    medias: ImmutableList<AccorCarouselMedia>,
    testTagComponent: String,
    defaultIndex: Int = 0,
    gradient: Boolean = true,
    pagerIndicator: Boolean = true,
    onClick: ((Int) -> Unit)? = null,
) {
    val painters = if (medias.isEmpty()) {
        persistentListOf(
            AccorCarouselMedia(
                painter = painterResource(R.drawable.placeholder_1_1)
            ),
        )
    } else {
        medias
    }
    BoxWithConstraints(
        modifier = modifier.accorTestTag(type = Type.Carousel, component = testTagComponent),
        contentAlignment = Alignment.BottomCenter,
    ) {
        val state = rememberPagerState { painters.size }
        AccorHorizontalPager(
            modifier = Modifier
                .accorFillMaxSize()
                .accorTestTag(type = Type.View, component = testTagComponent + "Pager"),
            state = state,
            parentWidth = this.maxWidth,
        ) { pageModifier, index ->
            Box(
                contentAlignment = Alignment.BottomCenter
            ) {
                AccorImage(
                    modifier = pageModifier
                        .accorFillMaxHeight()
                        .onlyIfNotNull(onClick) {
                            accorClickable { it(index) }
                        },
                    painter = painters[index].painter,
                    contentScale = ContentScale.Crop,
                    contentDescription = null,
                    testTagComponent = "${testTagComponent}Image$index",
                )
                val contractualLabel = painters[index].contractualLabel
                if (!contractualLabel.isNullOrBlank()) {
                    AccorTheme(isInDarkTheme = false) {
                        AccorText(
                            modifier = Modifier
                                .padding(bottom = 28.dp)
                                .padding(horizontal = 8.dp)
                                .background(
                                    color = Color.Black.copy(alpha = 0.54f),
                                    shape = RoundedCornerShape(4.dp),
                                )
                                .padding(vertical = 2.dp, horizontal = 4.dp)
                                .accorHideFromAccessibility(),
                            text = AccorTextValue.String(contractualLabel),
                            style = AccorTextStyle.Custom(
                                textStyle = AccorTypography.caption.copy(
                                    fontSize = 10.sp.spMaxScale(1F),
                                    color = AccorColor.NewColors.OutlineLow,
                                ),
                            ),
                            testTagComponent = "${testTagComponent}ContractualLabel$index",
                        )
                    }
                }
            }
        }

        if (gradient) {
            AccorCarouselGradient(
                modifier = Modifier.accorFillMaxHeight(fraction = 1 / 3f),
                testTagComponent = testTagComponent,
            )
        }

        if (pagerIndicator && painters.size > 1) {
            AccorHorizontalPagerIndicator(
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .accorTestTag(type = Type.View, component = testTagComponent + "PagerIndicator"),
                pagerState = state,
                mode = AccorHorizontalPagerIndicatorMode.LARGE_ANIMATED,
                colors = AccorHorizontalPagerIndicatorColors.Inverse,
            )
        }

        LaunchedEffect(defaultIndex) {
            if (defaultIndex in 0 until painters.size) {
                state.scrollToPage(defaultIndex)
            }
        }
    }
}

@Composable
private fun AccorCarouselGradient(testTagComponent: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .accorFillMaxWidth()
            .background(
                Brush.verticalGradient(colors = listOf(Color.Black.copy(alpha = 0F), Color.Black.copy(alpha = 0.6F)))
            )
            .accorTestTag(type = Type.View, component = testTagComponent + "Gradient"),
    )
}

@AccorPreviews
@Composable
private fun AccorCarouselImagesPreview() {
    Box(modifier = Modifier.height(176.dp)) {
        AccorCarousel(
            images = persistentListOf(
                painterResource(R.drawable.placeholder_16_9),
                painterResource(R.drawable.placeholder_16_9),
                painterResource(R.drawable.placeholder_16_9),
            ),
            testTagComponent = "",
        )
    }
}

@AccorPreviews
@Composable
private fun AccorCarouselMediasPreview() {
    Box(modifier = Modifier.height(176.dp)) {
        AccorCarousel(
            medias = List(3) {
                AccorCarouselMedia(
                    painter = painterResource(R.drawable.placeholder_16_9),
                    contractualLabel = "Image non contractuelle"
                )
            }.toImmutableList(),
            testTagComponent = "",
        )
    }
}
