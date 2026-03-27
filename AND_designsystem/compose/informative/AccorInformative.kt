package com.accor.designsystem.compose.informative

import androidx.annotation.RawRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.outlined.Info
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorButtonPrimary
import com.accor.designsystem.compose.button.AccorButtonTertiary
import com.accor.designsystem.compose.button.AccorButtonTextLink
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.informative.AccorInformativeMode.AccorInformativeImageMode.Icon.AccorInformativeIconBackgroundColor
import com.accor.designsystem.compose.informative.AccorInformativeMode.AccorInformativeImageMode.Icon.AccorInformativeIconTintColor
import com.accor.designsystem.compose.informative.AccorInformativeMode.AccorInformativeLoadedMode
import com.accor.designsystem.compose.modifier.placeholder.AccorPlaceholderMode
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.isInPreviewMode
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun AccorInformative(
    modifier: Modifier = Modifier,
    mode: AccorInformativeMode,
    buttonHorizontalPadding: Dp? = null,
    testTagComponent: String,
) {
    Column(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.Informative, component = testTagComponent),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        when (mode) {
            is AccorInformativeMode.Loading -> LoadingContent()
            is AccorInformativeLoadedMode -> LoadedContent(
                testTagComponent = testTagComponent,
                mode = mode,
                buttonHorizontalPadding = buttonHorizontalPadding,
            )
        }
    }
}

@Suppress("ForbiddenMergeDescendants")
@Composable
private fun LoadingContent() {
    Column(
        modifier = Modifier.semantics(mergeDescendants = true) {},
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        Spacer(
            modifier = Modifier
                .size(48.dp)
                .accorPlaceholder(
                    isVisible = true,
                    mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRound),
                )
        )
        Spacer(modifier = Modifier.height(24.dp))
        Spacer(
            modifier = Modifier
                .size(width = 264.dp, height = 24.dp)
                .accorPlaceholder(isVisible = true)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Spacer(
            modifier = Modifier
                .size(width = 264.dp, height = 12.dp)
                .accorPlaceholder(isVisible = true)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Spacer(
            modifier = Modifier
                .accorFillMaxWidth()
                .height(12.dp)
                .accorPlaceholder(isVisible = true)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Spacer(
            modifier = Modifier
                .accorFillMaxWidth()
                .height(12.dp)
                .accorPlaceholder(isVisible = true)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Spacer(
            modifier = Modifier
                .accorFillMaxWidth()
                .height(40.dp)
                .accorPlaceholder(
                    isVisible = true,
                    mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRound),
                )
        )
    }
    Spacer(modifier = Modifier.height(32.dp))
}

@Suppress("ForbiddenMergeDescendants")
@Composable
private fun LoadedContent(
    testTagComponent: String,
    mode: AccorInformativeLoadedMode,
    buttonHorizontalPadding: Dp?,
) {
    Column(
        modifier = Modifier.semantics(mergeDescendants = true) {},
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        when (val imageMode = mode.imageMode) {
            is AccorInformativeMode.AccorInformativeImageMode.Lottie -> {
                Lottie(
                    lottieRawRes = imageMode.lottieRawRes,
                    imageSize = imageMode.imageSize,
                    testTagComponent = testTagComponent,
                    iterations = imageMode.lottieIterations,
                )
            }

            is AccorInformativeMode.AccorInformativeImageMode.Icon -> {
                Icon(
                    imageVector = imageMode.imageVector,
                    imageSize = imageMode.imageSize,
                    tint = imageMode.tintColor.getColor(),
                    backgroundColor = imageMode.backgroundColor.getColor(),
                    testTagComponent = testTagComponent,
                )
            }

            is AccorInformativeMode.AccorInformativeImageMode.ImagePainter -> {
                ImagePainter(
                    painter = imageMode.painter,
                    imageSize = imageMode.imageSize,
                    testTagComponent = testTagComponent,
                )
            }

            is AccorInformativeMode.AccorInformativeImageMode.ImageUrl -> {
                ImageUrl(
                    url = imageMode.imageUrl,
                    imageSize = imageMode.imageSize,
                    testTagComponent = testTagComponent,
                )
            }
        }
        if (mode.title.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            Title(title = mode.title, testTagComponent = testTagComponent)
        }
        if (mode.message.isNotBlank()) {
            Spacer(modifier = Modifier.height(if (mode.title.isBlank()) 16.dp else 8.dp))
            Message(message = mode.message, testTagComponent = testTagComponent)
        }
    }

    when (mode) {
        is AccorInformativeMode.Success -> ButtonPrimary(
            testTagComponent = testTagComponent,
            buttonText = mode.buttonText,
            onButtonClick = mode.onButtonClick,
            buttonHorizontalPadding = buttonHorizontalPadding,
        )

        is AccorInformativeMode.ErrorWithSecondaryButton -> {
            ButtonPrimary(
                testTagComponent = "${testTagComponent}Primary",
                buttonText = mode.buttonText,
                onButtonClick = mode.onButtonClick,
                buttonHorizontalPadding = buttonHorizontalPadding,
            )
            Spacer(modifier = Modifier.height(8.dp))
            ButtonTextLinkPrimary(
                testTagComponent = "${testTagComponent}Secondary",
                buttonText = mode.secondaryButtonText,
                buttonAction = mode.onSecondaryButtonClick,
                buttonHorizontalPadding = buttonHorizontalPadding,
            )
        }

        else -> ButtonTertiary(
            testTagComponent = testTagComponent,
            buttonText = mode.buttonText,
            buttonAction = mode.onButtonClick,
            buttonHorizontalPadding = buttonHorizontalPadding,
        )
    }
    Spacer(modifier = Modifier.height(32.dp))
}

@Composable
private fun Lottie(
    @RawRes
    lottieRawRes: Int,
    imageSize: AccorInformativeMode.ImageSize,
    testTagComponent: String,
    iterations: Int = 1,
) {
    if (isInPreviewMode()) {
        Icon(
            imageVector = Icons.Outlined.Info,
            imageSize = imageSize,
            tint = AccorInformativeIconTintColor.ON_SURFACE_LOW.getColor(),
            backgroundColor = AccorInformativeIconBackgroundColor.SURFACE_CONTAINER_LOW.getColor(),
            testTagComponent = testTagComponent,
        )
    } else {
        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(lottieRawRes))

        LottieAnimation(
            modifier = Modifier
                .accorTestTag(type = AccorTestTag.Type.Image, component = testTagComponent)
                .requiredHeight(if (imageSize is AccorInformativeMode.ImageSize.Small) 64.dp else 160.dp),
            iterations = iterations,
            composition = composition,
        )
    }
}

@Composable
private fun Icon(
    modifier: Modifier = Modifier,
    imageVector: ImageVector,
    imageSize: AccorInformativeMode.ImageSize,
    tint: Color,
    backgroundColor: Color?,
    testTagComponent: String,
) {
    Box(
        modifier = modifier
            .size(if (imageSize is AccorInformativeMode.ImageSize.Small) 54.dp else 96.dp)
            .onlyIfNotNull(backgroundColor) {
                drawBehind { drawCircle(color = it) }
                    .padding(if (imageSize is AccorInformativeMode.ImageSize.Small) 11.dp else 16.dp)
            },
        contentAlignment = Alignment.Center,
    ) {
        AccorIcon(
            modifier = Modifier.matchParentSize(),
            imageVector = imageVector,
            tint = tint,
            contentDescription = null,
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun ImagePainter(
    modifier: Modifier = Modifier,
    painter: Painter,
    imageSize: AccorInformativeMode.ImageSize,
    testTagComponent: String,
) {
    AccorImage(
        modifier = modifier.size(if (imageSize is AccorInformativeMode.ImageSize.Small) 54.dp else 96.dp),
        painter = painter,
        contentDescription = null,
        testTagComponent = testTagComponent,
    )
}

@Composable
private fun ImageUrl(
    modifier: Modifier = Modifier,
    url: String,
    imageSize: AccorInformativeMode.ImageSize,
    testTagComponent: String,
) {
    AccorImage(
        modifier = modifier.size(if (imageSize is AccorInformativeMode.ImageSize.Small) 54.dp else 96.dp),
        url = url,
        contentDescription = null,
        testTagComponent = testTagComponent,
    )
}

@Composable
private fun Title(
    title: String,
    testTagComponent: String,
) {
    AccorText(
        modifier = Modifier.accorFillMaxWidth(),
        text = AccorTextValue.String(value = title, textAlign = TextAlign.Center),
        style = AccorTextStyle.H2,
        testTagComponent = "${testTagComponent}Title",
    )
}

@Composable
private fun Message(
    message: String,
    testTagComponent: String,
) {
    AccorText(
        modifier = Modifier.accorFillMaxWidth(),
        text = AccorTextValue.String(value = message, textAlign = TextAlign.Center),
        style = AccorTextStyle.Subtitle,
        testTagComponent = "${testTagComponent}Message",
    )
}

@Composable
private fun ButtonPrimary(
    testTagComponent: String,
    buttonText: String,
    onButtonClick: () -> Unit,
    buttonHorizontalPadding: Dp? = null,
) {
    if (buttonText.isNotBlank()) {
        Spacer(modifier = Modifier.height(24.dp))
        AccorButtonPrimary(
            modifier = Modifier.onlyIfNotNull(buttonHorizontalPadding) { padding(horizontal = it) },
            text = buttonText,
            onClick = onButtonClick,
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun ButtonTextLinkPrimary(
    testTagComponent: String,
    buttonText: String,
    buttonAction: () -> Unit,
    buttonHorizontalPadding: Dp? = null,
) {
    AccorButtonTextLink(
        modifier = Modifier
            .onlyIfNotNull(buttonHorizontalPadding) { padding(horizontal = it) }
            .height(40.dp),
        text = buttonText,
        testTagComponent = testTagComponent,
        onClick = buttonAction,
    )
}

@Composable
private fun ButtonTertiary(
    testTagComponent: String,
    buttonText: String?,
    buttonAction: (() -> Unit)?,
    buttonHorizontalPadding: Dp? = null,
) {
    if (!buttonText.isNullOrBlank() && buttonAction != null) {
        Spacer(modifier = Modifier.height(24.dp))
        AccorButtonTertiary(
            modifier = Modifier.onlyIfNotNull(buttonHorizontalPadding) { padding(horizontal = it) },
            text = buttonText,
            onClick = buttonAction,
            testTagComponent = testTagComponent,
        )
    }
}

sealed interface AccorInformativeMode {

    sealed interface ImageSize {
        data object Small : ImageSize
        data object Big : ImageSize
    }

    data object Loading : AccorInformativeMode

    @Suppress("LongParameterList")
    sealed class AccorInformativeLoadedMode(
        open val title: String,
        open val message: String,
        open val imageMode: AccorInformativeImageMode,
        open val buttonText: String?,
        open val onButtonClick: (() -> Unit)? = null,
        open val secondaryButtonText: String? = null,
        open val onSecondaryButtonClick: (() -> Unit)? = null,
    ) : AccorInformativeMode

    data class Success(
        override val title: String,
        override val message: String,
        @RawRes
        val lottieRawRes: Int = R.raw.lottie_accor_informative_success,
        val imageSize: ImageSize = ImageSize.Small,
        val lottieIterations: Int = 1,
        override val buttonText: String,
        override val onButtonClick: () -> Unit,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        imageMode = AccorInformativeImageMode.Lottie(
            lottieRawRes = lottieRawRes,
            imageSize = imageSize,
            lottieIterations = lottieIterations,
        ),
        buttonText = buttonText,
        onButtonClick = onButtonClick,
    )

    data class ErrorBlocking(
        override val title: String,
        override val message: String,
        @RawRes
        val lottieRawRes: Int = R.raw.lottie_accor_informative_error_blocking,
        val imageSize: ImageSize = ImageSize.Small,
        override val buttonText: String? = null,
        override val onButtonClick: (() -> Unit)? = null,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        imageMode = AccorInformativeImageMode.Lottie(
            lottieRawRes = lottieRawRes,
            imageSize = imageSize,
        ),
        buttonText = buttonText,
        onButtonClick = onButtonClick,
    )

    data class ErrorDefault(
        override val title: String,
        override val message: String,
        @RawRes
        val lottieRawRes: Int = R.raw.lottie_accor_informative_error_default,
        val imageSize: ImageSize = ImageSize.Small,
        override val buttonText: String? = null,
        override val onButtonClick: (() -> Unit)? = null,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        imageMode = AccorInformativeImageMode.Lottie(
            lottieRawRes = lottieRawRes,
            imageSize = imageSize,
        ),
        buttonText = buttonText,
        onButtonClick = onButtonClick,
    )

    data class ErrorWithSecondaryButton(
        override val title: String,
        override val message: String,
        @RawRes
        val lottieRawRes: Int = R.raw.lottie_accor_informative_error_default,
        val imageSize: ImageSize = ImageSize.Small,
        override val buttonText: String,
        override val onButtonClick: () -> Unit,
        override val secondaryButtonText: String,
        override val onSecondaryButtonClick: () -> Unit,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        imageMode = AccorInformativeImageMode.Lottie(
            lottieRawRes = lottieRawRes,
            imageSize = imageSize,
        ),
        buttonText = buttonText,
        onButtonClick = onButtonClick,
        secondaryButtonText = secondaryButtonText,
        onSecondaryButtonClick = onSecondaryButtonClick,
    )

    data class ErrorNoNetwork(
        override val title: String,
        override val message: String,
        @RawRes
        val lottieRawRes: Int = R.raw.lottie_accor_informative_error_no_network,
        val imageSize: ImageSize = ImageSize.Small,
        override val buttonText: String? = null,
        override val onButtonClick: (() -> Unit)? = null,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        imageMode = AccorInformativeImageMode.Lottie(
            lottieRawRes = lottieRawRes,
            imageSize = imageSize,
        ),
        buttonText = buttonText,
        onButtonClick = onButtonClick,
    )

    data class EmptySearch(
        override val title: String,
        override val message: String,
        override val imageMode: AccorInformativeImageMode = AccorInformativeImageMode.Lottie(
            lottieRawRes = R.raw.lottie_accor_informative_empty_search,
            imageSize = ImageSize.Small,
        ),
        override val buttonText: String? = null,
        override val onButtonClick: (() -> Unit)? = null,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        buttonText = buttonText,
        imageMode = imageMode,
        onButtonClick = onButtonClick,
    )

    data class EmptyHistory(
        override val title: String,
        override val message: String,
        override val imageMode: AccorInformativeImageMode = AccorInformativeImageMode.Lottie.EmptyHistory,
        override val buttonText: String? = null,
        override val onButtonClick: (() -> Unit)? = null,
    ) : AccorInformativeLoadedMode(
        title = title,
        message = message,
        buttonText = buttonText,
        imageMode = imageMode,
        onButtonClick = onButtonClick,
    )

    sealed interface AccorInformativeImageMode {

        data class Lottie(
            @RawRes
            val lottieRawRes: Int,
            val imageSize: ImageSize = ImageSize.Small,
            val lottieIterations: Int = 1,
        ) : AccorInformativeImageMode {

            companion object {

                val EmptyHistory = Lottie(
                    lottieRawRes = com.accor.designsystem.core.R.raw.lottie_accor_informative_empty_history,
                    imageSize = ImageSize.Small,
                )
            }
        }

        data class Icon(
            internal val imageVector: ImageVector,
            internal val imageSize: ImageSize = ImageSize.Small,
            internal val backgroundColor: AccorInformativeIconBackgroundColor =
                AccorInformativeIconBackgroundColor.SURFACE_CONTAINER_LOW,
            internal val tintColor: AccorInformativeIconTintColor = AccorInformativeIconTintColor.ON_SURFACE_LOW,
        ) : AccorInformativeImageMode {

            enum class AccorInformativeIconBackgroundColor {
                NONE,
                PRIMARY,
                LOYALTY,
                SURFACE_CONTAINER_LOW,
                SURFACE_CONTAINER_HIGH,
                ;

                @Composable
                internal fun getColor(): Color? = when (this) {
                    NONE -> null
                    PRIMARY -> AccorColor.NewColors.Primary
                    LOYALTY -> AccorColor.NewColors.Loyalty
                    SURFACE_CONTAINER_LOW -> AccorColor.NewColors.SurfaceContainerMid
                    SURFACE_CONTAINER_HIGH -> AccorColor.getColor(
                        light = AccorColor.NewColors.OutlineLow,
                        dark = AccorColor.NewColors.OnInversePrimary,
                    )
                }
            }

            enum class AccorInformativeIconTintColor {
                DANGER,
                ON_PRIMARY,
                INVERSE,
                LOYALTY,
                ON_SURFACE_LOW,
                ON_SURFACE_MID,
                ;

                @Composable
                internal fun getColor(): Color = when (this) {
                    DANGER -> AccorColor.NewColors.Danger
                    ON_PRIMARY -> AccorColor.NewColors.OnPrimary
                    INVERSE -> AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
                    LOYALTY -> AccorColor.NewColors.Loyalty
                    ON_SURFACE_LOW -> AccorColor.NewColors.OnSurfaceLow
                    ON_SURFACE_MID -> AccorColor.NewColors.OnSurfaceMid
                }
            }
        }

        data class ImagePainter(
            internal val painter: Painter,
            internal val imageSize: ImageSize = ImageSize.Small,
        ) : AccorInformativeImageMode

        data class ImageUrl(
            internal val imageUrl: String,
            internal val imageSize: ImageSize = ImageSize.Small,
        ) : AccorInformativeImageMode
    }
}

@AccorPreviews
@Composable
private fun AccorInformativeSuccessPreview() {
    AccorTheme {
        AccorInformative(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
            mode = AccorInformativeMode.Success(
                title = "Success",
                message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                buttonText = "Bouton",
                onButtonClick = {},
            ),
            testTagComponent = "",
        )
    }
}

@AccorPreviews
@Composable
private fun AccorInformativeErrorDefaultPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
        ) {
            AccorInformative(
                mode = AccorInformativeMode.ErrorDefault(
                    title = "Error",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                    buttonText = "Bouton",
                    onButtonClick = {},
                ),
                testTagComponent = "",
            )
            AccorInformative(
                mode = AccorInformativeMode.ErrorDefault(
                    title = "Error",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorInformativeErrorNoNetworkPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
        ) {
            AccorInformative(
                mode = AccorInformativeMode.ErrorNoNetwork(
                    title = "Error",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                    buttonText = "Bouton",
                    onButtonClick = {},
                ),
                testTagComponent = "",
            )
            AccorInformative(
                mode = AccorInformativeMode.ErrorNoNetwork(
                    title = "Error",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorInformativeEmptySearchPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
        ) {
            AccorInformative(
                mode = AccorInformativeMode.EmptySearch(
                    title = "Error",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                    buttonText = "Bouton",
                    onButtonClick = {},
                ),
                testTagComponent = "",
            )
            AccorInformative(
                mode = AccorInformativeMode.EmptySearch(
                    imageMode = AccorInformativeMode.AccorInformativeImageMode.Icon(
                        imageVector = Icons.Filled.Error,
                    ),
                    title = "Error with icon",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorInformativeErrorWithSecondaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth()) {
            AccorInformative(
                mode = AccorInformativeMode.ErrorWithSecondaryButton(
                    title = "Error",
                    message = "Lorem ipsum dolor sit amet Lorem ipsum dolor sit amet",
                    buttonText = "Bouton",
                    onButtonClick = {},
                    secondaryButtonText = "Bouton secondaire",
                    onSecondaryButtonClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}
