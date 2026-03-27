package com.accor.designsystem.compose.scaffold

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.navigation.BottomSheetNavigator
import androidx.compose.material.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isUnspecified
import androidx.compose.ui.unit.lerp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.placeholder.AccorPlaceholderMode
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.modifier.windowinsets.getStatusBarHeightDp
import com.accor.designsystem.compose.scaffold.AccorModalBottomSheetScaffoldImageMode.AccorModalBottomSheetScaffoldIconBackgroundColor
import com.accor.designsystem.compose.scaffold.AccorModalBottomSheetScaffoldImageMode.AccorModalBottomSheetScaffoldIconBorderColor
import com.accor.designsystem.compose.scaffold.AccorModalBottomSheetScaffoldImageMode.AccorModalBottomSheetScaffoldIconTintColor
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.LocalAccorBottomSheetState
import com.accor.designsystem.compose.utils.LocalAccorTestTagPageContext
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.getScreenHeightDp
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.compose.utils.rememberDp
import com.accor.designsystem.utils.enableEdgeToEdge
import com.accor.designsystem.utils.isStatusBarDark
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun AccorModalBottomSheetScaffold(
    modifier: Modifier = Modifier,
    testTagPageContext: AccorTestTag.PageContext,
    imageMode: AccorModalBottomSheetScaffoldImageMode = AccorModalBottomSheetScaffoldImageMode.None,
    title: String? = null,
    isTitleLoading: Boolean = false,
    shouldShowCollapseArrow: Boolean = true,
    onCollapseArrowClick: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    val density = LocalDensity.current
    val context = LocalContext.current
    val bottomSheetState = LocalAccorBottomSheetState.current
    val screenHeight = getScreenHeightDp()
    var bottomSheetHeight by rememberDp(initialValue = Dp.Unspecified)
    val bottomSheetValue = when {
        bottomSheetHeight.isUnspecified -> AccorSheetValue.HIDDEN
        bottomSheetState?.targetValue == ModalBottomSheetValue.Hidden -> AccorSheetValue.COLLAPSED
        bottomSheetHeight >= screenHeight - 1.dp -> AccorSheetValue.EXPANDED
        else -> AccorSheetValue.HIDDEN
    }
    val bottomSheetFraction by animateFloatAsState(
        targetValue = when (bottomSheetValue) {
            AccorSheetValue.HIDDEN -> 0F
            AccorSheetValue.COLLAPSED -> 0F
            AccorSheetValue.EXPANDED -> 1F
        },
        label = "BottomSheetFraction",
    )
    var isStatusBarDark by rememberSaveable { mutableStateOf(context.isStatusBarDark()) }
    val isThemeDark = !MaterialTheme.colors.isLight

    LaunchedEffect(bottomSheetValue == AccorSheetValue.EXPANDED) {
        if (bottomSheetValue == AccorSheetValue.EXPANDED) {
            context.enableEdgeToEdge(darkStatusBar = isThemeDark)
        } else {
            context.enableEdgeToEdge(darkStatusBar = isStatusBarDark)
        }
    }

    CompositionLocalProvider(LocalAccorTestTagPageContext provides testTagPageContext) {
        BottomSheetContent(
            modifier = modifier
                .accorFillMaxWidth()
                .animateContentSize()
                .onSizeChanged { bottomSheetHeight = density.run { it.height.toDp() } }
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom))
                .semantics { testTagsAsResourceId = true }
                .accorTestTag(type = AccorTestTag.Type.View, component = "screen"),
            iconMode = imageMode,
            title = title,
            isTitleLoading = isTitleLoading,
            fractionProvider = { bottomSheetFraction },
            shouldShowCollapseArrow = shouldShowCollapseArrow,
            onCollapseArrowClick = onCollapseArrowClick,
            content = content,
        )
    }
}

@Composable
private fun BottomSheetContent(
    modifier: Modifier = Modifier,
    iconMode: AccorModalBottomSheetScaffoldImageMode,
    title: String?,
    isTitleLoading: Boolean,
    fractionProvider: () -> Float,
    shouldShowCollapseArrow: Boolean,
    onCollapseArrowClick: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    val iconSize = LocalViewConfiguration.current.minimumTouchTargetSize.width
    val fraction = fractionProvider()

    Column(
        modifier = modifier.accorFillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .graphicsLayer { alpha = 1F - fraction }
                .height(getStatusBarHeightDp().coerceAtLeast(DragHandleHeight)),
        ) {
            AccorBottomSheetDragHandle()
        }

        when (iconMode) {
            AccorModalBottomSheetScaffoldImageMode.None -> {
                if (isTitleLoading || !title.isNullOrBlank()) {
                    Row(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .heightIn(min = iconSize)
                            .padding(end = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (shouldShowCollapseArrow) {
                            CollapseArrow(
                                fractionProvider = fractionProvider,
                                iconSize = iconSize,
                                onClick = onCollapseArrowClick,
                            )
                            Spacer(modifier = Modifier.width(lerp(4.dp, 16.dp, 1F - fraction)))
                        }
                        AccorText(
                            modifier = Modifier
                                .padding(vertical = 16.dp)
                                .accorPlaceholder(
                                    isVisible = isTitleLoading,
                                    mode = AccorPlaceholderMode.Text(width = 150.dp),
                                )
                                .weight(weight = 1F, fill = false),
                            text = AccorTextValue.String(title ?: ""),
                            style = AccorTextStyle.Title2,
                            testTagComponent = "bottomSheetTitle",
                        )
                    }
                } else if (shouldShowCollapseArrow) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.Start)
                            .height(lerp(16.dp, iconSize, fraction)),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        CollapseArrow(
                            fractionProvider = fractionProvider,
                            iconSize = iconSize,
                            onClick = onCollapseArrowClick,
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            else -> {
                Column(
                    modifier = Modifier.accorFillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (shouldShowCollapseArrow) {
                        CollapseArrow(
                            modifier = Modifier.align(Alignment.Start),
                            fractionProvider = fractionProvider,
                            iconSize = iconSize,
                            onClick = onCollapseArrowClick,
                        )
                    }
                    Icon(iconMode = iconMode)
                    if (isTitleLoading || !title.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        AccorText(
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .accorPlaceholder(
                                    isVisible = isTitleLoading,
                                    mode = AccorPlaceholderMode.Text(width = 150.dp),
                                ),
                            text = AccorTextValue.String(value = title ?: "", textAlign = TextAlign.Center),
                            style = AccorTextStyle.Title2,
                            testTagComponent = "bottomSheetTitle",
                        )
                    }
                }
            }
        }

        content()
    }
}

@Composable
private fun CollapseArrow(
    modifier: Modifier = Modifier,
    fractionProvider: () -> Float,
    iconSize: Dp,
    onClick: () -> Unit,
) {
    val fraction = fractionProvider()

    AccorIconButton(
        modifier = modifier
            .offset {
                IntOffset(
                    x = -iconSize
                        .times(1F - fraction)
                        .roundToPx(),
                    y = 0,
                )
            }
            .padding(start = 4.dp.times(fraction))
            .size(iconSize.times(fraction)),
        iconImageVector = Icons.Filled.ExpandMore,
        iconContentDescription = null,
        testTagComponent = "bottomSheetCollapseIcon",
        onClick = onClick,
    )
}

@Composable
private fun Icon(
    modifier: Modifier = Modifier,
    iconMode: AccorModalBottomSheetScaffoldImageMode,
) {
    when (iconMode) {
        is AccorModalBottomSheetScaffoldImageMode.Loading -> {
            Spacer(
                modifier = modifier
                    .size(48.dp)
                    .accorPlaceholder(
                        isVisible = true,
                        mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRound),
                    ),
            )
        }

        is AccorModalBottomSheetScaffoldImageMode.Icon -> {
            AccorIcon(
                modifier = modifier
                    .size(48.dp)
                    .onlyIfNotNull(iconMode.borderColor.getColor()) {
                        border(width = 2.dp, color = it, shape = CircleShape)
                    }
                    .onlyIfNotNull(iconMode.backgroundColor.getColor()) {
                        background(color = it, shape = CircleShape)
                    }
                    .padding(8.dp),
                imageVector = iconMode.imageVector,
                tint = iconMode.tintColor.getColor(),
                contentDescription = null,
                testTagComponent = "icon",
            )
        }

        is AccorModalBottomSheetScaffoldImageMode.Image -> {
            AccorImage(
                modifier = modifier.height(48.dp),
                painter = iconMode.image,
                contentScale = ContentScale.Fit,
                contentDescription = null,
                testTagComponent = "icon",
            )
        }

        is AccorModalBottomSheetScaffoldImageMode.ImageUrl -> {
            AccorImage(
                modifier = modifier.height(48.dp),
                url = iconMode.imageUrl,
                placeholder = ColorPainter(Color.Transparent),
                contentScale = ContentScale.Fit,
                contentDescription = null,
                testTagComponent = "icon",
            )
        }

        is AccorModalBottomSheetScaffoldImageMode.Lottie -> {
            val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(iconMode.res))
            LottieAnimation(
                modifier = modifier
                    .accorTestTag(
                        type = AccorTestTag.Type.Image,
                        component = "icon",
                    )
                    .height(72.dp),
                composition = composition,
            )
        }

        is AccorModalBottomSheetScaffoldImageMode.None -> {}
    }
}

@Composable
fun rememberAccorBottomSheetNavigator(
    animationSpec: AnimationSpec<Float> = SpringSpec(),
): BottomSheetNavigator {
    val sheetState = rememberModalBottomSheetState(
        initialValue = ModalBottomSheetValue.Hidden,
        animationSpec = animationSpec,
        skipHalfExpanded = true,
    )
    return remember(sheetState) { BottomSheetNavigator(sheetState) }
}

sealed interface AccorModalBottomSheetScaffoldImageMode {

    data object None : AccorModalBottomSheetScaffoldImageMode

    data object Loading : AccorModalBottomSheetScaffoldImageMode

    data class Icon(
        internal val imageVector: ImageVector,
        internal val backgroundColor: AccorModalBottomSheetScaffoldIconBackgroundColor =
            AccorModalBottomSheetScaffoldIconBackgroundColor.PRIMARY,
        internal val borderColor: AccorModalBottomSheetScaffoldIconBorderColor =
            AccorModalBottomSheetScaffoldIconBorderColor.NONE,
        internal val tintColor: AccorModalBottomSheetScaffoldIconTintColor =
            AccorModalBottomSheetScaffoldIconTintColor.ON_PRIMARY,
    ) : AccorModalBottomSheetScaffoldImageMode

    data class Image(
        internal val image: Painter,
    ) : AccorModalBottomSheetScaffoldImageMode

    data class ImageUrl(
        internal val imageUrl: String,
    ) : AccorModalBottomSheetScaffoldImageMode

    data class Lottie(
        internal val res: Int,
    ) : AccorModalBottomSheetScaffoldImageMode

    enum class AccorModalBottomSheetScaffoldIconBackgroundColor {
        NONE,
        PRIMARY,
        LOYALTY,
        SURFACE_CONTAINER_LOW;

        @Composable
        internal fun getColor(): Color? = when (this) {
            NONE -> null
            PRIMARY -> AccorColor.NewColors.Primary
            LOYALTY -> AccorColor.NewColors.Loyalty
            SURFACE_CONTAINER_LOW -> AccorColor.NewColors.SurfaceContainerMid
        }
    }

    enum class AccorModalBottomSheetScaffoldIconBorderColor {
        NONE,
        PRIMARY,
        LOYALTY,
        ;

        @Composable
        internal fun getColor(): Color? = when (this) {
            NONE -> null
            PRIMARY -> AccorColor.NewColors.Primary
            LOYALTY -> AccorColor.NewColors.Loyalty
        }
    }

    enum class AccorModalBottomSheetScaffoldIconTintColor {
        DANGER,
        PRIMARY,
        ON_PRIMARY,
        INVERSE,
        LOYALTY,
        ;

        @Composable
        internal fun getColor(): Color = when (this) {
            DANGER -> AccorColor.NewColors.Danger
            PRIMARY -> AccorColor.NewColors.Primary
            ON_PRIMARY -> AccorColor.NewColors.OnPrimary
            INVERSE -> AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
            LOYALTY -> AccorColor.NewColors.Loyalty
        }
    }
}

private enum class AccorSheetValue {

    HIDDEN,
    COLLAPSED,
    EXPANDED,
}

val BottomSheetCornerRadius = 28.dp

@AccorPreviews
@Composable
private fun WithoutImagePreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.BottomCenter,
        ) {
            Spacer(
                modifier = Modifier
                    .accorFillMaxSize()
                    .background(Color.Black.copy(alpha = 0.2F)),
            )
            AccorModalBottomSheetScaffold(
                modifier = Modifier.background(color = MaterialTheme.colors.surface, shape = AccorShapes.bottomSheet),
                testTagPageContext = AccorTestTag.Transverse.Preview,
                title = "Title",
                onCollapseArrowClick = {},
            ) {
                Box(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .defaultMinSize(minHeight = 226.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    AccorText(
                        text = AccorTextValue.String("BottomSheet Content"),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@AccorPreviews
@Composable
private fun WithIconPreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.BottomCenter,
        ) {
            Spacer(
                modifier = Modifier
                    .accorFillMaxSize()
                    .background(Color.Black.copy(alpha = 0.2F)),
            )
            AccorModalBottomSheetScaffold(
                modifier = Modifier.background(color = MaterialTheme.colors.surface, shape = AccorShapes.bottomSheet),
                testTagPageContext = AccorTestTag.Transverse.Preview,
                imageMode = AccorModalBottomSheetScaffoldImageMode.Icon(
                    imageVector = Icons.Filled.Navigation,
                    backgroundColor = AccorModalBottomSheetScaffoldIconBackgroundColor.NONE,
                    tintColor = AccorModalBottomSheetScaffoldIconTintColor.LOYALTY,
                    borderColor = AccorModalBottomSheetScaffoldIconBorderColor.LOYALTY,
                ),
                title = "Title",
                onCollapseArrowClick = {},
            ) {
                Box(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .defaultMinSize(minHeight = 226.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    AccorText(
                        text = AccorTextValue.String("BottomSheet Content"),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@AccorPreviews
@Composable
private fun WithImagePreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.BottomCenter,
        ) {
            Spacer(
                modifier = Modifier
                    .accorFillMaxSize()
                    .background(Color.Black.copy(alpha = 0.2F)),
            )
            AccorModalBottomSheetScaffold(
                modifier = Modifier.background(color = MaterialTheme.colors.surface, shape = AccorShapes.bottomSheet),
                testTagPageContext = AccorTestTag.Transverse.Preview,
                imageMode = AccorModalBottomSheetScaffoldImageMode.Image(image = painterResource(R.drawable.pool)),
                title = "Title",
                onCollapseArrowClick = {},
            ) {
                Box(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .defaultMinSize(minHeight = 226.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    AccorText(
                        text = AccorTextValue.String("BottomSheet Content"),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@AccorPreviews
@Composable
private fun WithLottiePreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.BottomCenter,
        ) {
            Spacer(
                modifier = Modifier
                    .accorFillMaxSize()
                    .background(Color.Black.copy(alpha = 0.2F)),
            )
            AccorModalBottomSheetScaffold(
                modifier = Modifier.background(color = MaterialTheme.colors.surface, shape = AccorShapes.bottomSheet),
                testTagPageContext = AccorTestTag.Transverse.Preview,
                imageMode = AccorModalBottomSheetScaffoldImageMode.Lottie(
                    res = R.raw.lottie_accor_informative_error_default,
                ),
                title = "Title",
                onCollapseArrowClick = {},
            ) {
                Box(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .defaultMinSize(minHeight = 226.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    AccorText(
                        text = AccorTextValue.String("BottomSheet Content"),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@AccorPreviews
@Composable
private fun LoadingPreview() {
    AccorTheme {
        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.BottomCenter,
        ) {
            Spacer(
                modifier = Modifier
                    .accorFillMaxSize()
                    .background(Color.Black.copy(alpha = 0.2F)),
            )
            AccorModalBottomSheetScaffold(
                modifier = Modifier.background(color = MaterialTheme.colors.surface, shape = AccorShapes.bottomSheet),
                testTagPageContext = AccorTestTag.Transverse.Preview,
                imageMode = AccorModalBottomSheetScaffoldImageMode.Loading,
                isTitleLoading = true,
                onCollapseArrowClick = {},
            ) {
                Box(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .defaultMinSize(minHeight = 226.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    AccorText(
                        modifier = Modifier.accorPlaceholder(
                            isVisible = true,
                            mode = AccorPlaceholderMode.Text(),
                        ),
                        text = AccorTextValue.String("BottomSheet Content"),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}
