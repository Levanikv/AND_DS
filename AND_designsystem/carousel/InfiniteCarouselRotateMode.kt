@file:Suppress("MagicNumber")

package com.accor.designsystem.carousel

import androidx.annotation.FloatRange
import androidx.compose.ui.util.lerp
import com.accor.designsystem.carousel.InfiniteCarouselMode.InfiniteCarouselInfos

internal object InfiniteCarouselRotateMode {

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

            2 -> rotateTwoItems(
                startingOffsetX = 0F,
                startingRotationZ = startingRotationZ,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
            )

            else -> rotateThreeOrMoreItems(
                startingOffsetX = startingOffsetX,
                startingRotationZ = startingRotationZ,
                backgroundScale = backgroundScale,
                inverseBackgroundScale = inverseBackgroundScale,
            )
        }
    }

    private fun rotateTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselMode(
        default = rotateDefaultTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        positiveFirstPart = rotatePositiveScrollFirstPartTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        positiveSecondPart = rotatePositiveScrollSecondPartTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            inverseBackgroundScale = inverseBackgroundScale,
        ),
        positiveThirdPart = rotatePositiveScrollThirdPartTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
            inverseBackgroundScale = inverseBackgroundScale,
        ),
        negativeFirstPart = rotateNegativeScrollFirstPartTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        negativeSecondPart = rotateNegativeScrollSecondPartTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        negativeThirdPart = rotateNegativeScrollThirdPartTwoItems(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
    )

    private fun rotateThreeOrMoreItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselMode(
        default = rotateDefault(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        positiveFirstPart = rotatePositiveScrollFirstPart(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        positiveSecondPart = rotatePositiveScrollSecondPart(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
            inverseBackgroundScale = inverseBackgroundScale,
        ),
        positiveThirdPart = rotatePositiveScrollThirdPart(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
            inverseBackgroundScale = inverseBackgroundScale,
        ),
        negativeFirstPart = rotateNegativeScrollFirstPart(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
        ),
        negativeSecondPart = rotateNegativeScrollSecondPart(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
            inverseBackgroundScale = inverseBackgroundScale,
        ),
        negativeThirdPart = rotateNegativeScrollThirdPart(
            startingOffsetX = startingOffsetX,
            startingRotationZ = startingRotationZ,
            backgroundScale = backgroundScale,
            inverseBackgroundScale = inverseBackgroundScale,
        ),
    )

    private fun rotateDefault(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "default",
        foregroundIndex = 1,
        pageInfos0 = PageInfos(
            zIndex = 1f,
            transform = { _, _, _ ->
                translationX = -startingOffsetX
                rotationZ = -startingRotationZ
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
                translationX = startingOffsetX
                rotationZ = startingRotationZ
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
    )

    private fun rotateNegativeScrollFirstPart(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "negativeFirstPart",
        foregroundIndex = 1,
        pageInfos0 = PageInfos(
            zIndex = 0f,
            transform = { _, _, fraction ->
                translationX = lerp(-startingOffsetX, -0.75f * startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ, -startingRotationZ / 2, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        pageInfos1 = PageInfos(
            zIndex = 2f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(0f, -startingRotationZ / 4, fraction)
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 1f,
            transform = { _, _, fraction ->
                translationX = lerp(startingOffsetX, 0.75f * startingOffsetX, fraction)
                rotationZ = lerp(startingRotationZ, startingRotationZ / 2, fraction)
                val scale = lerp(backgroundScale, 1f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.NEGATIVE_FIRST_PART::provide,
    )

    private fun rotateNegativeScrollSecondPart(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "negativeSecondPart",
        foregroundIndex = 2,
        pageInfos0 = PageInfos(
            zIndex = 0f,
            transform = { _, _, fraction ->
                translationX = lerp(-0.75f * startingOffsetX, 0f, fraction)
                rotationZ = lerp(-startingRotationZ / 2, 0f, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(-startingRotationZ / 4, -startingRotationZ / 2, fraction)
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(0.75f * startingOffsetX, 0.375f * startingOffsetX, fraction)
                rotationZ = lerp(startingRotationZ / 2, 0f, fraction)
                val scale = 1 + lerp(0f, inverseBackgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.NEGATIVE_SECOND_PART::provide,
    )

    private fun rotateNegativeScrollThirdPart(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "negativeThirdPart",
        foregroundIndex = 2,
        pageInfos0 = PageInfos(
            zIndex = 0f,
            transform = { _, _, fraction ->
                translationX = lerp(0f, startingOffsetX, fraction)
                rotationZ = lerp(0f, startingRotationZ, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { _, demiScrollOffsetLimit, fraction ->
                translationX = -lerp(2 * demiScrollOffsetLimit, startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ / 2, -startingRotationZ, fraction)
                val scale = lerp(1f, backgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(0.375f * startingOffsetX, 0f, fraction)
                val scale = 1 + lerp(inverseBackgroundScale, 0f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.NEGATIVE_THIRD_PART::provide,
        shouldPrefetch = CarouselPrefetchMode.LEFT,
    )

    private fun rotateDefaultTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "default",
        foregroundIndex = 1,
        pageInfos1 = PageInfos(
            zIndex = 2f,
        ),
        pageInfos2 = PageInfos(
            zIndex = 1f,
            transform = { _, _, _ ->
                translationX = -startingOffsetX
                rotationZ = -startingRotationZ
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
    )

    private fun rotateNegativeScrollFirstPartTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float
    ) = InfiniteCarouselInfos(
        label = "negativeFirstPart",
        foregroundIndex = 1,
        pageInfos1 = PageInfos(
            zIndex = 2f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(0f, -startingRotationZ / 4, fraction)
            },
        ),
        pageInfos2 = PageInfos(
            zIndex = 1f,
            transform = { _, _, fraction ->
                translationX = lerp(-startingOffsetX, 0f, fraction)
                rotationZ = lerp(-startingRotationZ, 0f, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        getScrollFraction = ScrollFractionProvider.NEGATIVE_FIRST_PART::provide,
    )

    private fun rotateNegativeScrollSecondPartTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "negativeSecondPart",
        foregroundIndex = 1,
        pageInfos1 = PageInfos(
            zIndex = 2f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(-startingRotationZ / 4, -startingRotationZ / 2, fraction)
            },
        ),
        pageInfos2 = PageInfos(
            zIndex = 1f,
            transform = { _, _, fraction ->
                translationX = lerp(0f, startingOffsetX, fraction)
                rotationZ = lerp(0f, startingRotationZ, fraction)
                val scale = lerp(backgroundScale, 1f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.NEGATIVE_SECOND_PART::provide,
    )

    private fun rotateNegativeScrollThirdPartTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "negativeThirdPart",
        foregroundIndex = 2,
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { _, demiScrollOffsetLimit, fraction ->
                translationX = -lerp(2 * demiScrollOffsetLimit, startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ / 2, -startingRotationZ, fraction)
                val scale = lerp(1f, backgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        pageInfos2 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(startingOffsetX, 0f, fraction)
                rotationZ = lerp(startingRotationZ, 0f, fraction)
                val scale = 1 + lerp(0.05f, 0f, fraction)
                scaleX = scale
                scaleX = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.NEGATIVE_THIRD_PART::provide,
        shouldPrefetch = CarouselPrefetchMode.LEFT,
    )

    private fun rotatePositiveScrollFirstPartTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "positiveFirstPart",
        foregroundIndex = 1,
        pageInfos1 = PageInfos(
            zIndex = 2f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(0f, startingRotationZ / 4, fraction)
            },
        ),
        pageInfos2 = PageInfos(
            zIndex = 1f,
            transform = { _, _, fraction ->
                translationX = lerp(-startingOffsetX, -0.75f * startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ, -startingRotationZ / 2, fraction)
                val scale = lerp(backgroundScale, 1f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.POSITIVE_FIRST_PART::provide,
    )

    private fun rotatePositiveScrollSecondPartTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "positiveSecondPart",
        foregroundIndex = 2,
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(startingRotationZ / 4, startingRotationZ / 2, fraction)
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(-0.75f * startingOffsetX, -0.375f * startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ / 2, 0f, fraction)
                val scale = 1 + lerp(0f, inverseBackgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.POSITIVE_SECOND_PART::provide,
    )

    private fun rotatePositiveScrollThirdPartTwoItems(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float
    ) = InfiniteCarouselInfos(
        label = "positiveThirdPart",
        foregroundIndex = 2,
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { _, demiScrollOffsetLimit, fraction ->
                translationX = lerp(2 * demiScrollOffsetLimit, -startingOffsetX, fraction)
                rotationZ = lerp(startingRotationZ / 2, -startingRotationZ, fraction)
                val scale = lerp(1f, backgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        pageInfos2 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(-0.375f * startingOffsetX, 0f, fraction)
                val scale = 1 + lerp(inverseBackgroundScale, 0f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        getScrollFraction = ScrollFractionProvider.POSITIVE_THIRD_PART::provide,
        shouldPrefetch = CarouselPrefetchMode.RIGHT,
    )

    private fun rotatePositiveScrollFirstPart(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "positiveFirstPart",
        foregroundIndex = 1,
        pageInfos0 = PageInfos(
            zIndex = 1f,
            transform = { _, _, fraction ->
                translationX = lerp(-startingOffsetX, -0.75f * startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ, -startingRotationZ / 2, fraction)
                val scale = lerp(backgroundScale, 1f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        pageInfos1 = PageInfos(
            zIndex = 2f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(0f, startingRotationZ / 4, fraction)
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 0f,
            transform = { _, _, fraction ->
                translationX = lerp(startingOffsetX, 0.75f * startingOffsetX, fraction)
                rotationZ = lerp(startingRotationZ, startingRotationZ / 2, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        getScrollFraction = ScrollFractionProvider.POSITIVE_FIRST_PART::provide,
    )

    private fun rotatePositiveScrollSecondPart(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "positiveSecondPart",
        foregroundIndex = 0,
        pageInfos0 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(-0.75f * startingOffsetX, -0.375f * startingOffsetX, fraction)
                rotationZ = lerp(-startingRotationZ / 2, 0f, fraction)
                val scale = 1 + lerp(0f, inverseBackgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { scrollOffset, _, fraction ->
                translationX = scrollOffset
                rotationZ = lerp(startingRotationZ / 4, startingRotationZ / 2, fraction)
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 0f,
            transform = { _, _, fraction ->
                translationX = lerp(0.75f * startingOffsetX, 0f, fraction)
                rotationZ = lerp(startingRotationZ / 2, 0f, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        getScrollFraction = ScrollFractionProvider.POSITIVE_SECOND_PART::provide,
    )

    private fun rotatePositiveScrollThirdPart(
        startingOffsetX: Float,
        startingRotationZ: Float,
        backgroundScale: Float,
        inverseBackgroundScale: Float,
    ) = InfiniteCarouselInfos(
        label = "positiveThirdPart",
        foregroundIndex = 0,
        pageInfos0 = PageInfos(
            zIndex = 2f,
            transform = { _, _, fraction ->
                translationX = lerp(-0.375f * startingOffsetX, 0f, fraction)
                val scale = 1 + lerp(inverseBackgroundScale, 0f, fraction)
                scaleX = scale
                scaleY = scale
            },
        ),
        pageInfos1 = PageInfos(
            zIndex = 1f,
            transform = { _, demiScrollOffsetLimit, fraction ->
                translationX = lerp(2 * demiScrollOffsetLimit, startingOffsetX, fraction)
                rotationZ = lerp(startingRotationZ / 2, startingRotationZ, fraction)
                val scale = lerp(1f, backgroundScale, fraction)
                scaleX = scale
                scaleY = scale
            }
        ),
        pageInfos2 = PageInfos(
            zIndex = 0f,
            transform = { _, _, fraction ->
                translationX = lerp(0f, -startingOffsetX, fraction)
                rotationZ = lerp(0f, -startingRotationZ, fraction)
                scaleX = backgroundScale
                scaleY = backgroundScale
            },
        ),
        getScrollFraction = ScrollFractionProvider.POSITIVE_THIRD_PART::provide,
        shouldPrefetch = CarouselPrefetchMode.RIGHT,
    )
}
