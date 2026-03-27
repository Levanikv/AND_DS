@file:Suppress("MagicNumber")

package com.accor.designsystem.carousel

import androidx.annotation.FloatRange
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.util.lerp
import kotlin.math.absoluteValue

@Suppress("LargeClass")
data class InfiniteCarouselMode(
    val default: InfiniteCarouselInfos,
    val positiveFirstPart: InfiniteCarouselInfos,
    val positiveSecondPart: InfiniteCarouselInfos,
    val positiveThirdPart: InfiniteCarouselInfos,
    val negativeFirstPart: InfiniteCarouselInfos,
    val negativeSecondPart: InfiniteCarouselInfos,
    val negativeThirdPart: InfiniteCarouselInfos,
) {

    companion object {

        fun normal(
            size: Int,
            /**
             * When there is 3 items or more, a X offset is applied to the first and last displayed items
             */
            startingOffsetX: Float,
            /**
             * When swiping left or right, apply a scale effect to the item that come to foreground
             * Added to base scale: 1f + backgroundScale
             */
            @FloatRange(0.0, 1.0)
            backgroundScale: Float,
            itemWidth: Float,
        ): InfiniteCarouselMode {
            val inverseBackgroundScale = 1 - backgroundScale
            return when (size) {
                0,
                1 -> InfiniteCarouselMode(
                    default = InfiniteCarouselInfos(
                        label = "default",
                        foregroundIndex = 1,
                    ),
                    positiveFirstPart = InfiniteCarouselInfos(
                        label = "positiveFirstPart",
                        foregroundIndex = 1,
                    ),
                    positiveSecondPart = InfiniteCarouselInfos(
                        label = "positiveSecondPart",
                        foregroundIndex = 1,
                    ),
                    positiveThirdPart = InfiniteCarouselInfos(
                        label = "positiveThirdPart",
                        foregroundIndex = 1,
                    ),
                    negativeFirstPart = InfiniteCarouselInfos(
                        label = "negativeFirstPart",
                        foregroundIndex = 1,
                    ),
                    negativeSecondPart = InfiniteCarouselInfos(
                        label = "negativeSecondPart",
                        foregroundIndex = 1,
                    ),
                    negativeThirdPart = InfiniteCarouselInfos(
                        label = "negativeThirdPart",
                        foregroundIndex = 1,
                    ),
                )

                2 -> normalTwoItems(
                    startingOffsetX = startingOffsetX,
                    backgroundScale = backgroundScale,
                    inverseBackgroundScale = inverseBackgroundScale,
                    itemWidth = itemWidth,
                )

                else -> normalThreeOrMoreItems(
                    startingOffsetX = startingOffsetX,
                    backgroundScale = backgroundScale,
                    inverseBackgroundScale = inverseBackgroundScale,
                    itemWidth = itemWidth,
                )
            }
        }

        fun rotate(
            size: Int,
            /**
             * When there is 2 items or more, a X offset is applied to the first and last displayed items
             */
            startingOffsetX: Float,
            /**
             * Z rotation value used to compute each Z rotation applied to items
             */
            startingRotationZ: Float,
            @FloatRange(0.0, 1.0)
            backgroundScale: Float = 1f,
        ) = InfiniteCarouselRotateMode.rotate(
            size = size,
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        )

        private fun normalTwoItems(
            startingOffsetX: Float,
            backgroundScale: Float,
            inverseBackgroundScale: Float,
            itemWidth: Float,
        ) = InfiniteCarouselMode(
            default = InfiniteCarouselInfos.defaultTwoItems(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                itemWidth = itemWidth,
            ),
            positiveFirstPart = InfiniteCarouselInfos.positiveScrollFirstPartTwoItems(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                itemWidth = itemWidth,
            ),
            positiveSecondPart = InfiniteCarouselInfos.positiveScrollSecondPartTwoItems(
                startingOffsetX = startingOffsetX,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
            positiveThirdPart = InfiniteCarouselInfos.positiveScrollThirdPartTwoItems(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
            negativeFirstPart = InfiniteCarouselInfos.negativeScrollFirstPartTwoItems(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                itemWidth = itemWidth,
            ),
            negativeSecondPart = InfiniteCarouselInfos.negativeScrollSecondPartTwoItems(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
            negativeThirdPart = InfiniteCarouselInfos.negativeScrollThirdPartTwoItems(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
        )

        private fun normalThreeOrMoreItems(
            startingOffsetX: Float,
            backgroundScale: Float,
            inverseBackgroundScale: Float,
            itemWidth: Float,
        ) = InfiniteCarouselMode(
            default = InfiniteCarouselInfos.default(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                itemWidth = itemWidth,
            ),
            positiveFirstPart = InfiniteCarouselInfos.positiveScrollFirstPart(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                itemWidth = itemWidth,
            ),
            positiveSecondPart = InfiniteCarouselInfos.positiveScrollSecondPart(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
            positiveThirdPart = InfiniteCarouselInfos.positiveScrollThirdPart(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
            negativeFirstPart = InfiniteCarouselInfos.negativeScrollFirstPart(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                itemWidth = itemWidth,
            ),
            negativeSecondPart = InfiniteCarouselInfos.negativeScrollSecondPart(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
            negativeThirdPart = InfiniteCarouselInfos.negativeScrollThirdPart(
                startingOffsetX = startingOffsetX,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
                itemWidth = itemWidth,
            ),
        )
    }

    data class InfiniteCarouselInfos(
        val label: String,
        val pageInfos0: PageInfos = PageInfos(
            zIndex = 0f,
        ),
        val pageInfos1: PageInfos = PageInfos(
            zIndex = 0f,
        ),
        val pageInfos2: PageInfos = PageInfos(
            zIndex = 0f,
        ),
        val foregroundIndex: Int,
        val getScrollFraction: (scrollOffset: Float, demiScrollOffsetLimit: Float) -> Float =
            ScrollFractionProvider.DEFAULT::provide,
        val shouldPrefetch: CarouselPrefetchMode = CarouselPrefetchMode.NONE,
    ) {

        fun getPageInfos(index: Int) = when (index) {
            0 -> pageInfos0
            1 -> pageInfos1
            2 -> pageInfos2
            else -> null
        }

        companion object {

            fun default(
                startingOffsetX: Float,
                backgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "default",
                foregroundIndex = 1,
                pageInfos0 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, _ ->
                        translationX = -startingOffsetX - itemWidth * (1f - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                ),
                pageInfos2 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, _ ->
                        translationX = startingOffsetX + itemWidth * (1f - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
            )

            fun negativeScrollFirstPart(
                startingOffsetX: Float,
                backgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "negativeFirstPart",
                foregroundIndex = 1,
                pageInfos0 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, _ ->
                        translationX = -startingOffsetX - itemWidth * (1f - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                    transform = { scrollOffset, _, _ ->
                        translationX = scrollOffset
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val scale = lerp(backgroundScale, 1f, fraction)
                        translationX = lerp(startingOffsetX, startingOffsetX * 1.5f, fraction) +
                            itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.NEGATIVE_FIRST_PART::provide,
            )

            fun negativeScrollSecondPart(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "negativeSecondPart",
                foregroundIndex = 2,
                pageInfos0 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, fraction ->
                        translationX = lerp(-startingOffsetX, 0f, fraction) - itemWidth * (1f - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { scrollOffset, demiScrollOffsetLimit, _ ->
                        translationX = (scrollOffset - demiScrollOffsetLimit) / 2
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val scale = 1f + lerp(0f, inverseBackgroundScale, fraction)
                        translationX = lerp(1.5f * startingOffsetX, 0.75f * startingOffsetX, fraction) +
                            itemWidth * (1 - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.NEGATIVE_SECOND_PART::provide,
            )

            fun negativeScrollThirdPart(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "negativeThirdPart",
                foregroundIndex = 2,
                pageInfos0 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, fraction ->
                        translationX = lerp(0f, startingOffsetX, fraction) +
                            itemWidth * (1 - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { _, demiScrollOffsetLimit, fraction ->
                        val scale = lerp(1f, backgroundScale, fraction)
                        translationX = -lerp(1.5f * demiScrollOffsetLimit, startingOffsetX, fraction) -
                            itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val scale = 1f + lerp(inverseBackgroundScale, 0f, fraction)
                        translationX = lerp(startingOffsetX * 0.75f, 0f, fraction) +
                            itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.NEGATIVE_THIRD_PART::provide,
                shouldPrefetch = CarouselPrefetchMode.LEFT,
            )

            fun negativeScrollFirstPartTwoItems(
                startingOffsetX: Float,
                backgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "negativeFirstPart",
                foregroundIndex = 1,
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        translationX = lerp(-startingOffsetX, -1.5f * startingOffsetX, fraction)
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val scale = lerp(backgroundScale, 1f, fraction)
                        translationX = lerp(startingOffsetX, 1.5f * startingOffsetX, fraction) +
                            itemWidth * (1 - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.NEGATIVE_FIRST_PART::provide,
            )

            fun negativeScrollSecondPartTwoItems(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "negativeSecondPart",
                foregroundIndex = 2,
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val scale = lerp(1f, backgroundScale, fraction)
                        translationX = -lerp(1.5f * startingOffsetX, startingOffsetX, fraction) -
                            itemWidth * (1 - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val scale = 1f + lerp(0f, inverseBackgroundScale, fraction)
                        translationX = lerp(1.5f * startingOffsetX, startingOffsetX, fraction) +
                            itemWidth * (1 - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.NEGATIVE_SECOND_PART::provide,
            )

            fun negativeScrollThirdPartTwoItems(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "negativeThirdPart",
                foregroundIndex = 2,
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val defaultTranslationX = lerp(-startingOffsetX, startingOffsetX, fraction)
                        val scaleOffsetX = itemWidth * (1f - backgroundScale) / 2f
                        translationX = defaultTranslationX
                            .plus(if (defaultTranslationX > 0) scaleOffsetX else -scaleOffsetX)
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val defaultTranslationX = lerp(startingOffsetX, -startingOffsetX, fraction)
                        val scale = 1f + lerp(inverseBackgroundScale, 0f, fraction)
                        val scaleOffset = itemWidth * (1f - scale) / 2f
                        translationX = defaultTranslationX + scaleOffset
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.NEGATIVE_THIRD_PART::provide,
                shouldPrefetch = CarouselPrefetchMode.LEFT,
            )

            fun positiveScrollFirstPart(
                startingOffsetX: Float,
                backgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "positiveFirstPart",
                foregroundIndex = 1,
                pageInfos0 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val scale = lerp(backgroundScale, 1f, fraction)
                        translationX = -lerp(startingOffsetX, startingOffsetX * 1.5f, fraction) -
                            itemWidth * (1 - scale) / 2
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                    transform = { scrollOffset, _, _ ->
                        translationX = scrollOffset
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, _ ->
                        translationX = startingOffsetX + itemWidth * (1 - backgroundScale) / 2
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.POSITIVE_FIRST_PART::provide,
            )

            fun positiveScrollSecondPart(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "positiveSecondPart",
                foregroundIndex = 0,
                pageInfos0 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val offsetX = startingOffsetX * 1.5f
                        val scale = 1f + lerp(0f, inverseBackgroundScale, fraction)
                        translationX = -lerp(offsetX, offsetX / 2f, fraction) - itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { scrollOffset, demiScrollOffsetLimit, _ ->
                        translationX = (scrollOffset + demiScrollOffsetLimit) / 2
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, fraction ->
                        translationX = lerp(startingOffsetX, 0f, fraction) +
                            itemWidth * (1f - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.POSITIVE_SECOND_PART::provide,
            )

            fun positiveScrollThirdPart(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "positiveThirdPart",
                foregroundIndex = 0,
                pageInfos0 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val offsetX = startingOffsetX * 0.75f
                        val scale = 1f + lerp(inverseBackgroundScale, 0f, fraction)
                        translationX = lerp(0f, offsetX, fraction) - offsetX - itemWidth * (1 - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { _, demiScrollOffsetLimit, fraction ->
                        val scale = lerp(1f, backgroundScale, fraction)
                        translationX = lerp(1.5f * demiScrollOffsetLimit, startingOffsetX, fraction) +
                            itemWidth * (1 - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 0f,
                    transform = { _, _, fraction ->
                        translationX = lerp(0f, -startingOffsetX, fraction) -
                            itemWidth * (1 - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.POSITIVE_THIRD_PART::provide,
                shouldPrefetch = CarouselPrefetchMode.RIGHT,
            )

            fun defaultTwoItems(
                startingOffsetX: Float,
                backgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "default",
                foregroundIndex = 1,
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, _ ->
                        translationX = -startingOffsetX
                    }
                ),
                pageInfos2 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, _ ->
                        translationX = startingOffsetX + itemWidth * (1f - backgroundScale) / 2f
                        scaleX = backgroundScale
                        scaleY = backgroundScale
                    },
                ),
            )

            fun positiveScrollFirstPartTwoItems(
                startingOffsetX: Float,
                backgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "positiveFirstPart",
                foregroundIndex = 1,
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                    transform = { scrollOffset, _, _ ->
                        translationX = scrollOffset - startingOffsetX
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val scale = lerp(backgroundScale, 1f, fraction)
                        translationX = lerp(startingOffsetX, -0.75f * startingOffsetX, fraction) +
                            itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.POSITIVE_FIRST_PART::provide,
            )

            fun positiveScrollSecondPartTwoItems(
                startingOffsetX: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                label = "positiveSecondPart",
                foregroundIndex = 1,
                pageInfos1 = PageInfos(
                    zIndex = 2f,
                    transform = { scrollOffset, _, _ ->
                        translationX = scrollOffset - startingOffsetX
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 1f,
                    transform = { _, _, fraction ->
                        val scale = 1f + lerp(0f, inverseBackgroundScale, fraction)
                        translationX = lerp(-0.75f * startingOffsetX, -startingOffsetX, fraction) +
                            itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.POSITIVE_SECOND_PART::provide,
            )

            fun positiveScrollThirdPartTwoItems(
                startingOffsetX: Float,
                backgroundScale: Float,
                inverseBackgroundScale: Float,
                itemWidth: Float,
            ) = InfiniteCarouselInfos(
                foregroundIndex = 2,
                label = "positiveThirdPart",
                pageInfos1 = PageInfos(
                    zIndex = 1f,
                    transform = { _, demiScrollOffsetLimit, fraction ->
                        val scale = lerp(1f, backgroundScale, fraction)
                        translationX = lerp(2f * demiScrollOffsetLimit - startingOffsetX, startingOffsetX, fraction) +
                            itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                pageInfos2 = PageInfos(
                    zIndex = 2f,
                    transform = { _, _, fraction ->
                        val scale = 1 + lerp(inverseBackgroundScale, 0f, fraction)
                        translationX = -startingOffsetX + itemWidth * (1f - scale) / 2f
                        scaleX = scale
                        scaleY = scale
                    },
                ),
                getScrollFraction = ScrollFractionProvider.POSITIVE_THIRD_PART::provide,
                shouldPrefetch = CarouselPrefetchMode.RIGHT,
            )
        }
    }
}

data class PageInfos(
    val zIndex: Float = Float.MIN_VALUE,
    val transform: GraphicsLayerScope.(
        scrollOffset: Float,
        demiScrollOffsetLimit: Float,
        fraction: Float,
    ) -> Unit = { _, _, _ -> },
)

internal enum class ScrollFractionProvider {

    DEFAULT {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float) = 0f
    },
    NEGATIVE_FIRST_PART {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float) =
            scrollOffset.absoluteValue / demiScrollOffsetLimit
    },
    NEGATIVE_SECOND_PART {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float): Float {
            val absoluteScrollOffset = scrollOffset.absoluteValue
            return (absoluteScrollOffset - demiScrollOffsetLimit) / demiScrollOffsetLimit
        }
    },
    NEGATIVE_THIRD_PART {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float): Float {
            val scrollOffsetLimit = 2 * demiScrollOffsetLimit
            val absoluteScrollOffset = scrollOffset.absoluteValue
            return (absoluteScrollOffset - scrollOffsetLimit) / scrollOffsetLimit
        }
    },
    POSITIVE_FIRST_PART {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float) =
            scrollOffset.absoluteValue / demiScrollOffsetLimit
    },
    POSITIVE_SECOND_PART {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float): Float {
            val absoluteScrollOffset = scrollOffset.absoluteValue
            return (absoluteScrollOffset - demiScrollOffsetLimit) / demiScrollOffsetLimit
        }
    },
    POSITIVE_THIRD_PART {

        override fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float): Float {
            val scrollOffsetLimit = 2 * demiScrollOffsetLimit
            val absoluteScrollOffset = scrollOffset.absoluteValue
            return (absoluteScrollOffset - scrollOffsetLimit) / scrollOffsetLimit
        }
    };

    abstract fun provide(scrollOffset: Float, demiScrollOffsetLimit: Float): Float
}
