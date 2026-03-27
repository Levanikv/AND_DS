@file:Suppress("BadComposeImport", "DestructuringDeclarationWithTooManyEntries", "CyclomaticComplexMethod")

package com.accor.designsystem.compose.scaffold

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationState
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.animateDecay
import androidx.compose.animation.core.animateTo
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.material3.FabPosition
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.TopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.BrushPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutBoundsHolder
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.layoutBounds
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.zIndex
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.windowinsets.getStatusBarHeightDp
import com.accor.designsystem.compose.scaffold.AccorSlidingScaffoldHeaderMode.ContentTopMode
import com.accor.designsystem.compose.surface.AccorSurface
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.topappbar.AccorLargeTopAppBar
import com.accor.designsystem.compose.topappbar.AccorLargeTopAppBarColors
import com.accor.designsystem.compose.topappbar.AccorLargeTopAppBarDefaults
import com.accor.designsystem.compose.topappbar.AccorMediumTopAppBar
import com.accor.designsystem.compose.topappbar.AccorMediumTopAppBarColors
import com.accor.designsystem.compose.topappbar.AccorMediumTopAppBarDefaults
import com.accor.designsystem.compose.topappbar.AccorSmallTopAppBar
import com.accor.designsystem.compose.topappbar.AccorSmallTopAppBarColors
import com.accor.designsystem.compose.topappbar.AccorSmallTopAppBarDefaults
import com.accor.designsystem.compose.topappbar.AccorTopAppBarDefaults
import com.accor.designsystem.compose.topappbar.AccorTopAppBarNavigationIconMode
import com.accor.designsystem.compose.topappbar.TopAppBarAction
import com.accor.designsystem.compose.topappbar.TopAppBarHeight
import com.accor.designsystem.compose.utils.LocalAccorViewportBounds
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.add
import com.accor.designsystem.compose.utils.getBottom
import com.accor.designsystem.compose.utils.getEnd
import com.accor.designsystem.compose.utils.getStart
import com.accor.designsystem.compose.utils.isLight
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.compose.utils.toDp
import com.accor.designsystem.compose.utils.toPx
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlin.math.abs
import kotlin.math.min

/**
 * Scaffold wrapper in order to have a content sliding over a header
 * @param headerMode Header configuration
 */
@Composable
fun AccorSlidingScaffold(
    modifier: Modifier = Modifier,
    testTagPageContext: AccorTestTag.PageContext,
    headerMode: AccorSlidingScaffoldHeaderMode,
    bottomBar: @Composable (() -> Unit)? = null,
    snackbarMessage: String? = null,
    snackbarActionLabel: String? = null,
    onSnackbarActionClick: () -> Unit = {},
    snackbarDuration: SnackbarDuration = SnackbarDuration.Short,
    onSnackbarDismissed: () -> Unit = {},
    floatingActionButton: (@Composable () -> Unit)? = null,
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    scrollBehavior: TopAppBarScrollBehavior = AccorTopAppBarDefaults.exitUntilCollapsedScrollBehavior(),
    userScrollEnabled: Boolean = true,
    backgroundColor: Color = MaterialTheme.colors.background,
    contentColor: Color = contentColorFor(backgroundColor),
    content: @Composable (PaddingValues) -> Unit,
) {
    val density = LocalDensity.current
    val layoutDirection = LocalLayoutDirection.current
    val scrollFraction by remember {
        derivedStateOf { scrollBehavior.state.collapsedFraction.coerceIn(0F, 1F) }
    }
    val overlappedScrollFraction by remember {
        derivedStateOf { scrollBehavior.state.overlappedFraction.coerceIn(0F, 1F) }
    }
    val isContentBlockedByTopAppBar = headerMode.isContentBlockedByTopAppBar()
    var headerExpandedHeight by remember { mutableStateOf(Dp.Unspecified) }
    val headerCollapsedHeight = TopAppBarHeight + getStatusBarHeightDp()
    val bodyPaddingTop = (if (isContentBlockedByTopAppBar) {
        (lerp(headerExpandedHeight, headerCollapsedHeight, scrollFraction)) -
            (headerMode.contentTopMode.bottomContentPadding * (1F - scrollFraction))
    } else {
        ((lerp(headerExpandedHeight, headerCollapsedHeight, scrollFraction)) *
            (1F - overlappedScrollFraction)) -
            (headerMode.contentTopMode.bottomContentPadding * (1F - scrollFraction))
    }).coerceAtLeast(0.dp)
    val bodyCornerRadiusTopLeft = if (layoutDirection == LayoutDirection.Ltr) {
        with(headerMode.contentTopMode.contentCornerShapeTopStart.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    } else {
        with(headerMode.contentTopMode.contentCornerShapeTopEnd.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    }
    val bodyCornerRadiusTopRight = if (layoutDirection == LayoutDirection.Ltr) {
        with(headerMode.contentTopMode.contentCornerShapeTopEnd.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    } else {
        with(headerMode.contentTopMode.contentCornerShapeTopStart.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    }

    if (headerMode is AccorSlidingScaffoldHeaderMode.Custom) {
        // Used only for Custom Header because his height is not known
        // We use this fake custom header to capture the custom header height and we send it to the real one
        Box(
            modifier = Modifier
                .layout { measurable, constraints ->
                    val placeable = measurable.measure(constraints)
                    layout(width = placeable.width, height = placeable.height) {}
                }
                .accorHideFromAccessibility()
                .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
        ) {
            headerMode.content(
                WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal).asPaddingValues()
                    .add(
                        top = TopAppBarHeight + getStatusBarHeightDp(),
                        bottom = headerMode.contentTopMode.bottomContentPadding,
                    ),
            )
        }
    }

    AccorScaffold(
        modifier = modifier
            .accorFillMaxSize()
            .onlyIf(userScrollEnabled) { nestedScroll(scrollBehavior.nestedScrollConnection) },
        testTagPageContext = testTagPageContext,
        bottomBar = bottomBar?.let {
            {
                Box(modifier = Modifier.zIndex(2F)) {
                    it()
                }
            }
        },
        snackbarMessage = snackbarMessage,
        snackbarActionLabel = snackbarActionLabel,
        onSnackbarActionClick = onSnackbarActionClick,
        snackbarDuration = snackbarDuration,
        onSnackbarDismissed = onSnackbarDismissed,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        backgroundColor = backgroundColor,
        contentColor = contentColor,
    ) { innerPadding ->
        Box(modifier = Modifier.accorFillMaxSize()) {
            val viewportBounds = remember { LayoutBoundsHolder() }

            Spacer(
                Modifier
                    .accorFillMaxSize()
                    .padding(
                        start = innerPadding.getStart(),
                        top = getStatusBarHeightDp() + TopAppBarHeight,
                        end = innerPadding.getEnd(),
                        bottom = innerPadding.getBottom(),
                    )
                    .layoutBounds(viewportBounds)
                    .accorHideFromAccessibility(),
            )
            Box(
                modifier = Modifier
                    .onlyIf(!isContentBlockedByTopAppBar) {
                        zIndex(if (overlappedScrollFraction > SMALL_TOP_APP_BAR_SCROLL_THRESHOLD_FRACTION) 0F else 1F)
                    }
                    .onlyIf(isContentBlockedByTopAppBar) { zIndex(1F) }
                    .accorFillMaxSize()
                    .padding(top = bodyPaddingTop)
                    .drawBehind {
                        val path = Path().apply {
                            addRoundRect(
                                RoundRect(
                                    rect = Rect(offset = Offset(0f, 0f), size = this@drawBehind.size),
                                    topLeft = bodyCornerRadiusTopLeft,
                                    topRight = bodyCornerRadiusTopRight,
                                ),
                            )
                        }
                        drawPath(path = path, color = backgroundColor)
                    }
                    .clip(
                        RoundedCornerShape(
                            topStart = headerMode.contentTopMode.contentCornerShapeTopStart,
                            topEnd = headerMode.contentTopMode.contentCornerShapeTopEnd,
                        ),
                    ),
            ) {
                CompositionLocalProvider(LocalAccorViewportBounds provides viewportBounds) {
                    content(
                        PaddingValues(
                            start = innerPadding.getStart(),
                            end = innerPadding.getEnd(),
                            bottom = innerPadding.getBottom(),
                        ),
                    )
                }
            }
            when (headerMode) {
                is AccorSlidingScaffoldHeaderMode.Custom -> {
                    HeaderCustom(
                        headerMode = headerMode,
                        userScrollEnabled = userScrollEnabled,
                        expandedHeightProvider = { headerExpandedHeight },
                        isContentBlockedByTopAppBar = isContentBlockedByTopAppBar,
                        scrollBehavior = scrollBehavior,
                        scrollFractionProvider = { scrollFraction },
                        overlappedScrollFractionProvider = { overlappedScrollFraction },
                    )
                }

                is AccorSlidingScaffoldHeaderMode.Image -> {
                    HeaderImage(
                        modifier = Modifier
                            .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
                        headerMode = headerMode,
                        userScrollEnabled = userScrollEnabled,
                        isContentBlockedByTopAppBar = isContentBlockedByTopAppBar,
                        scrollBehavior = scrollBehavior,
                        scrollFractionProvider = { scrollFraction },
                        overlappedScrollFractionProvider = { overlappedScrollFraction },
                    )
                }

                is AccorSlidingScaffoldHeaderMode.Medium -> {
                    AccorMediumTopAppBar(
                        modifier = Modifier
                            .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
                        title = headerMode.title,
                        navigationIconMode = headerMode.navigationIconMode,
                        colors = headerMode.colors(),
                        actions = headerMode.actions.toImmutableList(),
                        scrollBehavior = scrollBehavior,
                    )
                }

                is AccorSlidingScaffoldHeaderMode.Large -> {
                    AccorLargeTopAppBar(
                        modifier = Modifier
                            .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
                        title = headerMode.title,
                        navigationIconMode = headerMode.navigationIconMode,
                        colors = headerMode.colors(),
                        actions = headerMode.actions.toImmutableList(),
                        scrollBehavior = scrollBehavior,
                    )
                }
            }
        }
    }
}

/**
 * Scaffold wrapper in order to have a content sliding over a header
 * @param headerMode Header configuration
 */
@Deprecated("Use signature without BottomSheet. How to show a BottomSheet? -> compose-navigation")
@Composable
fun AccorSlidingScaffold(
    modifier: Modifier = Modifier,
    testTagPageContext: AccorTestTag.PageContext,
    headerMode: AccorSlidingScaffoldHeaderMode,
    bottomBar: @Composable (() -> Unit)? = null,
    snackbarMessage: String? = null,
    snackbarActionLabel: String? = null,
    onSnackbarActionClick: () -> Unit = {},
    snackbarDuration: SnackbarDuration = SnackbarDuration.Short,
    onSnackbarDismissed: () -> Unit = {},
    isBottomSheetVisible: Boolean = false,
    bottomSheetTitle: String? = null,
    shouldShowBottomSheetCollapseArrow: Boolean = false,
    bottomSheetTestTagPageContext: AccorTestTag.PageContext = testTagPageContext,
    bottomSheetContent: (@Composable ColumnScope.() -> Unit)? = null,
    onBottomSheetHidden: () -> Unit = {},
    floatingActionButton: (@Composable () -> Unit)? = null,
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    scrollBehavior: TopAppBarScrollBehavior = AccorTopAppBarDefaults.exitUntilCollapsedScrollBehavior(),
    userScrollEnabled: Boolean = true,
    backgroundColor: Color = MaterialTheme.colors.background,
    contentColor: Color = contentColorFor(backgroundColor),
    content: @Composable (PaddingValues) -> Unit,
) {
    val density = LocalDensity.current
    val layoutDirection = LocalLayoutDirection.current
    val scrollFraction by remember {
        derivedStateOf { scrollBehavior.state.collapsedFraction.coerceIn(0F, 1F) }
    }
    val overlappedScrollFraction by remember {
        derivedStateOf { scrollBehavior.state.overlappedFraction.coerceIn(0F, 1F) }
    }
    val isContentBlockedByTopAppBar = headerMode.isContentBlockedByTopAppBar()
    var headerExpandedHeight by remember { mutableStateOf(Dp.Unspecified) }
    val headerCollapsedHeight = TopAppBarHeight + getStatusBarHeightDp()
    val bodyPaddingTop = (if (isContentBlockedByTopAppBar) {
        (lerp(headerExpandedHeight, headerCollapsedHeight, scrollFraction)) -
            (headerMode.contentTopMode.bottomContentPadding * (1F - scrollFraction))
    } else {
        ((lerp(headerExpandedHeight, headerCollapsedHeight, scrollFraction)) *
            (1F - overlappedScrollFraction)) -
            (headerMode.contentTopMode.bottomContentPadding * (1F - scrollFraction))
    }).coerceAtLeast(0.dp)
    val bodyCornerRadiusTopLeft = if (layoutDirection == LayoutDirection.Ltr) {
        with(headerMode.contentTopMode.contentCornerShapeTopStart.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    } else {
        with(headerMode.contentTopMode.contentCornerShapeTopEnd.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    }
    val bodyCornerRadiusTopRight = if (layoutDirection == LayoutDirection.Ltr) {
        with(headerMode.contentTopMode.contentCornerShapeTopEnd.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    } else {
        with(headerMode.contentTopMode.contentCornerShapeTopStart.toPx()) {
            CornerRadius(this * (1F - scrollFraction), this * (1F - scrollFraction))
        }
    }

    if (headerMode is AccorSlidingScaffoldHeaderMode.Custom) {
        // Used only for Custom Header because his height is not known
        // We use this fake custom header to capture the custom header height and we send it to the real one
        Box(
            modifier = Modifier
                .layout { measurable, constraints ->
                    val placeable = measurable.measure(constraints)
                    layout(width = placeable.width, height = placeable.height) {}
                }
                .accorHideFromAccessibility()
                .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
        ) {
            headerMode.content(
                WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal).asPaddingValues()
                    .add(
                        top = TopAppBarHeight + getStatusBarHeightDp(),
                        bottom = headerMode.contentTopMode.bottomContentPadding,
                    ),
            )
        }
    }

    AccorScaffold(
        modifier = modifier
            .accorFillMaxSize()
            .onlyIf(userScrollEnabled) { nestedScroll(scrollBehavior.nestedScrollConnection) },
        testTagPageContext = testTagPageContext,
        bottomBar = bottomBar?.let {
            {
                Box(modifier = Modifier.zIndex(2F)) {
                    it()
                }
            }
        },
        snackbarMessage = snackbarMessage,
        snackbarActionLabel = snackbarActionLabel,
        onSnackbarActionClick = onSnackbarActionClick,
        snackbarDuration = snackbarDuration,
        onSnackbarDismissed = onSnackbarDismissed,
        isBottomSheetVisible = isBottomSheetVisible,
        bottomSheetTitle = bottomSheetTitle,
        shouldShowBottomSheetCollapseArrow = shouldShowBottomSheetCollapseArrow,
        bottomSheetTestTagPageContext = bottomSheetTestTagPageContext,
        bottomSheetContent = bottomSheetContent,
        onBottomSheetHidden = onBottomSheetHidden,
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        backgroundColor = backgroundColor,
        scrollBehavior = scrollBehavior,
        contentColor = contentColor,
    ) { innerPadding ->
        Box(modifier = Modifier.accorFillMaxSize()) {
            val viewportBounds = remember { LayoutBoundsHolder() }

            Spacer(
                Modifier
                    .accorFillMaxSize()
                    .padding(
                        start = innerPadding.getStart(),
                        top = getStatusBarHeightDp() + TopAppBarHeight,
                        end = innerPadding.getEnd(),
                        bottom = innerPadding.getBottom(),
                    )
                    .layoutBounds(viewportBounds)
                    .accorHideFromAccessibility(),
            )
            Box(
                modifier = Modifier
                    .onlyIf(!isContentBlockedByTopAppBar) {
                        zIndex(if (overlappedScrollFraction > SMALL_TOP_APP_BAR_SCROLL_THRESHOLD_FRACTION) 0F else 1F)
                    }
                    .onlyIf(isContentBlockedByTopAppBar) { zIndex(1F) }
                    .accorFillMaxSize()
                    .padding(top = bodyPaddingTop)
                    .drawBehind {
                        val path = Path().apply {
                            addRoundRect(
                                RoundRect(
                                    rect = Rect(offset = Offset(0f, 0f), size = this@drawBehind.size),
                                    topLeft = bodyCornerRadiusTopLeft,
                                    topRight = bodyCornerRadiusTopRight,
                                ),
                            )
                        }
                        drawPath(path = path, color = backgroundColor)
                    }
                    .clip(
                        RoundedCornerShape(
                            topStart = headerMode.contentTopMode.contentCornerShapeTopStart,
                            topEnd = headerMode.contentTopMode.contentCornerShapeTopEnd,
                        ),
                    ),
            ) {
                CompositionLocalProvider(LocalAccorViewportBounds provides viewportBounds) {
                    content(
                        PaddingValues(
                            start = innerPadding.getStart(),
                            end = innerPadding.getEnd(),
                            bottom = innerPadding.getBottom(),
                        ),
                    )
                }
            }
            when (headerMode) {
                is AccorSlidingScaffoldHeaderMode.Custom -> {
                    HeaderCustom(
                        headerMode = headerMode,
                        userScrollEnabled = userScrollEnabled,
                        expandedHeightProvider = { headerExpandedHeight },
                        isContentBlockedByTopAppBar = isContentBlockedByTopAppBar,
                        scrollBehavior = scrollBehavior,
                        scrollFractionProvider = { scrollFraction },
                        overlappedScrollFractionProvider = { overlappedScrollFraction },
                    )
                }

                is AccorSlidingScaffoldHeaderMode.Image -> {
                    HeaderImage(
                        modifier = Modifier
                            .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
                        headerMode = headerMode,
                        userScrollEnabled = userScrollEnabled,
                        isContentBlockedByTopAppBar = isContentBlockedByTopAppBar,
                        scrollBehavior = scrollBehavior,
                        scrollFractionProvider = { scrollFraction },
                        overlappedScrollFractionProvider = { overlappedScrollFraction },
                    )
                }

                is AccorSlidingScaffoldHeaderMode.Medium -> {
                    AccorMediumTopAppBar(
                        modifier = Modifier
                            .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
                        title = headerMode.title,
                        navigationIconMode = headerMode.navigationIconMode,
                        colors = headerMode.colors(),
                        actions = headerMode.actions.toImmutableList(),
                        scrollBehavior = scrollBehavior,
                    )
                }

                is AccorSlidingScaffoldHeaderMode.Large -> {
                    AccorLargeTopAppBar(
                        modifier = Modifier
                            .onSizeChanged { headerExpandedHeight = density.run { it.height.toDp() } },
                        title = headerMode.title,
                        navigationIconMode = headerMode.navigationIconMode,
                        colors = headerMode.colors(),
                        actions = headerMode.actions.toImmutableList(),
                        scrollBehavior = scrollBehavior,
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderCustom(
    modifier: Modifier = Modifier,
    headerMode: AccorSlidingScaffoldHeaderMode.Custom,
    userScrollEnabled: Boolean,
    expandedHeightProvider: () -> Dp,
    isContentBlockedByTopAppBar: Boolean,
    scrollBehavior: TopAppBarScrollBehavior,
    scrollFractionProvider: () -> Float,
    overlappedScrollFractionProvider: () -> Float,
) {
    val expandedHeight = expandedHeightProvider()
    val collapsedHeightPx = (TopAppBarHeight + getStatusBarHeightDp()).toPx()
    val expandedHeightPx = if (expandedHeight.isSpecified) expandedHeight.toPx() else 0F
    val appBarDragModifier = if (expandedHeight.isSpecified && !scrollBehavior.isPinned) {
        modifier.draggable(
            enabled = userScrollEnabled,
            orientation = Orientation.Vertical,
            state = rememberDraggableState { delta -> scrollBehavior.state.heightOffset += delta },
            onDragStopped = { velocity ->
                settleAppBar(
                    scrollBehavior.state,
                    velocity,
                    scrollBehavior.flingAnimationSpec,
                    scrollBehavior.snapAnimationSpec,
                )
            },
        )
    } else {
        modifier
    }
    val smallTopAppBarScrollBehavior = AccorTopAppBarDefaults.pinnedScrollBehavior()
    val scrollFraction = scrollFractionProvider()
    val overlappedScrollFraction = overlappedScrollFractionProvider()

    SideEffect {
        if (
            expandedHeight.isSpecified &&
            scrollBehavior.state.heightOffsetLimit != collapsedHeightPx - expandedHeightPx
        ) {
            scrollBehavior.state.heightOffsetLimit = min(0F, collapsedHeightPx - expandedHeightPx)
            if (
                smallTopAppBarScrollBehavior.state.overlappedFraction >
                SMALL_TOP_APP_BAR_SCROLL_THRESHOLD_FRACTION
            ) {
                scrollBehavior.state.heightOffset = min(0F, collapsedHeightPx - expandedHeightPx)
            }
            smallTopAppBarScrollBehavior.state.heightOffsetLimit = min(0F, collapsedHeightPx - expandedHeightPx)
        }
    }

    LaunchedEffect(scrollFraction) {
        if (scrollFraction > SMALL_TOP_APP_BAR_OVERLAP_FRACTION) {
            smallTopAppBarScrollBehavior.state.contentOffset = scrollBehavior.state.heightOffsetLimit
        } else {
            smallTopAppBarScrollBehavior.state.contentOffset = 0F
        }
    }

    AccorSurface(
        modifier = appBarDragModifier
            .onlyIf(!isContentBlockedByTopAppBar) {
                graphicsLayer { translationY = -((collapsedHeightPx * 2F) * overlappedScrollFraction) }
            },
    ) {
        Box(
            modifier = Modifier
                .clipToBounds()
                .accorFillMaxWidth()
                .onlyIf(expandedHeight.isSpecified) {
                    height(expandedHeight + scrollBehavior.state.heightOffset.toDp())
                },
        ) {
            Box(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .onlyIf(expandedHeight.isSpecified) { requiredHeight(expandedHeight) },
            ) {
                headerMode.content(
                    WindowInsets.systemBars.union(WindowInsets.displayCutout).only(WindowInsetsSides.Horizontal)
                        .asPaddingValues()
                        .add(
                            top = TopAppBarHeight + getStatusBarHeightDp(),
                            bottom = headerMode.contentTopMode.bottomContentPadding,
                        ),
                )
            }
        }
    }
    headerMode.topBar(
        headerMode.title,
        headerMode.navigationIconMode,
        headerMode.actions.toImmutableList(),
        headerMode.colors(),
        smallTopAppBarScrollBehavior,
    )
}

@Composable
private fun HeaderImage(
    modifier: Modifier = Modifier,
    headerMode: AccorSlidingScaffoldHeaderMode.Image,
    userScrollEnabled: Boolean,
    isContentBlockedByTopAppBar: Boolean,
    scrollBehavior: TopAppBarScrollBehavior,
    scrollFractionProvider: () -> Float,
    overlappedScrollFractionProvider: () -> Float,
) {
    val collapsedHeightPx = (TopAppBarHeight + getStatusBarHeightDp()).toPx()
    val expandedHeight = 300.dp + getStatusBarHeightDp()
    val expandedHeightPx = expandedHeight.toPx()
    val appBarDragModifier = if (!scrollBehavior.isPinned) {
        modifier.draggable(
            enabled = userScrollEnabled,
            orientation = Orientation.Vertical,
            state = rememberDraggableState { delta -> scrollBehavior.state.heightOffset += delta },
            onDragStopped = { velocity ->
                settleAppBar(
                    scrollBehavior.state,
                    velocity,
                    scrollBehavior.flingAnimationSpec,
                    scrollBehavior.snapAnimationSpec,
                )
            },
        )
    } else {
        modifier
    }
    val smallTopAppBarScrollBehavior = AccorTopAppBarDefaults.pinnedScrollBehavior()
    val scrollFraction = scrollFractionProvider()
    val overlappedScrollFraction = overlappedScrollFractionProvider()

    SideEffect {
        if (scrollBehavior.state.heightOffsetLimit != collapsedHeightPx - expandedHeightPx) {
            scrollBehavior.state.heightOffsetLimit = collapsedHeightPx - expandedHeightPx
            smallTopAppBarScrollBehavior.state.heightOffsetLimit = collapsedHeightPx - expandedHeightPx
        }
    }

    LaunchedEffect(scrollFraction) {
        if (scrollFraction > SMALL_TOP_APP_BAR_OVERLAP_FRACTION) {
            smallTopAppBarScrollBehavior.state.contentOffset = scrollBehavior.state.heightOffsetLimit
        } else {
            smallTopAppBarScrollBehavior.state.contentOffset = 0F
        }
    }

    AccorSurface(
        modifier = appBarDragModifier
            .onlyIf(!isContentBlockedByTopAppBar) {
                graphicsLayer { translationY = -((collapsedHeightPx * 2F) * overlappedScrollFraction) }
            },
    ) {
        AccorImage(
            modifier = Modifier
                .clipToBounds()
                .accorFillMaxWidth()
                .height(expandedHeight + scrollBehavior.state.heightOffset.toDp())
                .drawWithContent {
                    drawContent()
                    drawRect(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.6F),
                                Color.Black.copy(alpha = 0.2F),
                            ),
                        ),
                    )
                }
                .accorPlaceholder(isVisible = headerMode.isLoading),
            painter = headerMode.painter,
            contentScale = ContentScale.Crop,
            contentDescription = null,
            testTagComponent = "header",
        )
    }
    AccorSmallTopAppBar(
        title = headerMode.title,
        navigationIconMode = headerMode.navigationIconMode,
        colors = headerMode.colors(),
        actions = headerMode.actions.toImmutableList(),
        scrollBehavior = smallTopAppBarScrollBehavior,
    )
}

@Suppress("MagicNumber")
private suspend fun settleAppBar(
    state: TopAppBarState,
    velocity: Float,
    flingAnimationSpec: DecayAnimationSpec<Float>?,
    snapAnimationSpec: AnimationSpec<Float>?,
): Velocity {
    // Check if the app bar is completely collapsed/expanded. If so, no need to settle the app bar,
    // and just return Zero Velocity.
    // Note that we don't check for 0f due to float precision with the collapsedFraction
    // calculation.
    if (state.collapsedFraction < SMALL_TOP_APP_BAR_SCROLL_THRESHOLD_FRACTION || state.collapsedFraction == 1f) {
        return Velocity.Zero
    }
    var remainingVelocity = velocity
    // In case there is an initial velocity that was left after a previous user fling, animate to
    // continue the motion to expand or collapse the app bar.
    if (flingAnimationSpec != null && abs(velocity) > 1f) {
        var lastValue = 0f
        AnimationState(
            initialValue = 0f,
            initialVelocity = velocity,
        )
            .animateDecay(flingAnimationSpec) {
                val delta = value - lastValue
                val initialHeightOffset = state.heightOffset
                state.heightOffset = initialHeightOffset + delta
                val consumed = abs(initialHeightOffset - state.heightOffset)
                lastValue = value
                remainingVelocity = this.velocity
                // avoid rounding errors and stop if anything is unconsumed
                if (abs(delta - consumed) > 0.5f) this.cancelAnimation()
            }
    }
    // Snap if animation specs were provided.
    if (snapAnimationSpec != null) {
        if (state.heightOffset < 0 && state.heightOffset > state.heightOffsetLimit) {
            AnimationState(initialValue = state.heightOffset).animateTo(
                if (state.collapsedFraction < 0.5f) {
                    0f
                } else {
                    state.heightOffsetLimit
                },
                animationSpec = snapAnimationSpec,
            ) {
                state.heightOffset = value
            }
        }
    }

    return Velocity(0f, remainingVelocity)
}

@Composable
private fun AccorSlidingScaffoldHeaderMode.isContentBlockedByTopAppBar(): Boolean = when (this) {
    is AccorSlidingScaffoldHeaderMode.Custom -> colors().scrolledContainerColor.alpha == 1F
    is AccorSlidingScaffoldHeaderMode.Image -> colors().scrolledContainerColor.alpha == 1F
    is AccorSlidingScaffoldHeaderMode.Large -> colors().scrolledContainerColor.alpha == 1F
    is AccorSlidingScaffoldHeaderMode.Medium -> colors().scrolledContainerColor.alpha == 1F
}

sealed class AccorSlidingScaffoldHeaderMode(
    open val contentTopMode: ContentTopMode,
) {

    data class Medium(
        override val contentTopMode: ContentTopMode,
        val title: String? = null,
        val navigationIconMode: AccorTopAppBarNavigationIconMode,
        val actions: List<TopAppBarAction> = emptyList(),
        val colors: @Composable () -> AccorMediumTopAppBarColors = { AccorMediumTopAppBarDefaults.topAppBarColors() },
    ) : AccorSlidingScaffoldHeaderMode(
        contentTopMode = contentTopMode,
    )

    data class Large(
        override val contentTopMode: ContentTopMode,
        val title: String? = null,
        val navigationIconMode: AccorTopAppBarNavigationIconMode,
        val actions: List<TopAppBarAction> = emptyList(),
        val colors: @Composable () -> AccorLargeTopAppBarColors = { AccorLargeTopAppBarDefaults.topAppBarColors() },
    ) : AccorSlidingScaffoldHeaderMode(
        contentTopMode = contentTopMode,
    )

    data class Image(
        override val contentTopMode: ContentTopMode,
        val title: String? = null,
        val navigationIconMode: AccorTopAppBarNavigationIconMode,
        val actions: List<TopAppBarAction> = emptyList(),
        val colors: @Composable () -> AccorSmallTopAppBarColors = {
            val scrolledContainerColor = SurfaceContainerMid
            val scrolledTitleColor = if (scrolledContainerColor.isLight()) {
                getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
            } else {
                getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
            }
            AccorSmallTopAppBarDefaults.transparentTopAppBarColors(
                scrolledContainerColor = scrolledContainerColor,
                titleColor = scrolledTitleColor.copy(alpha = 0F),
                scrolledTitleColor = scrolledTitleColor,
            )
        },
        val painter: Painter,
        val isLoading: Boolean = false,
    ) : AccorSlidingScaffoldHeaderMode(
        contentTopMode = contentTopMode,
    )

    data class Custom(
        override val contentTopMode: ContentTopMode,
        val title: String? = null,
        val navigationIconMode: AccorTopAppBarNavigationIconMode,
        val actions: List<TopAppBarAction> = emptyList(),
        val colors: @Composable () -> AccorSmallTopAppBarColors = {
            val scrolledContainerColor = SurfaceContainerMid
            val scrolledTitleColor = if (scrolledContainerColor.isLight()) {
                getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
            } else {
                getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
            }
            AccorSmallTopAppBarDefaults.transparentTopAppBarColors(
                scrolledContainerColor = scrolledContainerColor,
                titleColor = scrolledTitleColor.copy(alpha = 0F),
                scrolledTitleColor = scrolledTitleColor,
            )
        },
        // Do not override topBar, except only if no other choice (eg Home)
        val topBar: @Composable (
            title: String?,
            navigationIconMode: AccorTopAppBarNavigationIconMode,
            actions: ImmutableList<TopAppBarAction>,
            colors: AccorSmallTopAppBarColors,
            scrollBehavior: TopAppBarScrollBehavior,
        ) -> Unit = { topBarTitle, topBarNavigationIconMode, topBarActions, topBarColors, topBarScrollBehavior ->
            AccorSmallTopAppBar(
                title = topBarTitle,
                navigationIconMode = topBarNavigationIconMode,
                actions = topBarActions,
                colors = topBarColors,
                scrollBehavior = topBarScrollBehavior,
            )
        },
        val content: @Composable (contentPadding: PaddingValues) -> Unit,
    ) : AccorSlidingScaffoldHeaderMode(
        contentTopMode = contentTopMode,
    )

    sealed class ContentTopMode(
        val contentCornerShapeTopStart: Dp,
        val contentCornerShapeTopEnd: Dp,
        val bottomContentPadding: Dp,
    ) {

        // Rounded corners header with no padding horizontal
        data object CornerDefault : ContentTopMode(
            contentCornerShapeTopStart = 8.dp,
            contentCornerShapeTopEnd = 8.dp,
            bottomContentPadding = 8.dp,
        )

        // Left Arc Header
        data object CornerComma : ContentTopMode(
            contentCornerShapeTopStart = 24.dp,
            contentCornerShapeTopEnd = 0.dp,
            bottomContentPadding = 24.dp,
        )

        // Flat header with no rounded corners
        data object Flat : ContentTopMode(
            contentCornerShapeTopStart = 0.dp,
            contentCornerShapeTopEnd = 0.dp,
            bottomContentPadding = 0.dp,
        )
    }
}

private const val SMALL_TOP_APP_BAR_OVERLAP_FRACTION = 0.9F
private const val SMALL_TOP_APP_BAR_SCROLL_THRESHOLD_FRACTION = 0.01F

@Composable
@AccorPreviews
private fun PreviewMediumCornerDefault() {
    AccorTheme {
        AccorSlidingScaffold(
            testTagPageContext = AccorTestTag.Transverse.Preview,
            headerMode = AccorSlidingScaffoldHeaderMode.Medium(
                contentTopMode = ContentTopMode.CornerDefault,
                title = "sdfsdfds safdsfd",
                navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
            ),
        ) {
            LazyColumn(state = rememberLazyListState()) {
                items(20) {
                    AccorText(
                        modifier = Modifier.padding(16.dp),
                        text = AccorTextValue.String(
                            "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                                " Aliquam congue sem quis urna " +
                                "congue, sit amet fermentum sapien vulputate." +
                                " Nunc ac mollis magna. Pellentesque quis luctus " +
                                "sem. Aliquam nec mattis arcu, eu pharetra enim." +
                                " In in orci in nibh volutpat tincidunt in id " +
                                "justo. Nulla euismod metus nec mauris convallis tempus." +
                                " Aenean tempor laoreet nisl non " +
                                "lobortis. Pellentesque commodo vitae lorem hendrerit pulvinar." +
                                " Integer id mi mi. Duis orci " +
                                "tellus, luctus laoreet arcu quis, consectetur finibus purus." +
                                " Integer tellus erat, " +
                                "scelerisque sit amet magna et, tristique hendrerit libero." +
                                " Cras tempus sapien eros, id " +
                                "eleifend elit ornare in.",
                        ),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@Suppress("MagicNumber")
@Composable
@AccorPreviews
private fun PreviewMediumCornerComma() {
    AccorTheme {
        AccorSlidingScaffold(
            testTagPageContext = AccorTestTag.Transverse.Preview,
            headerMode = AccorSlidingScaffoldHeaderMode.Medium(
                contentTopMode = ContentTopMode.CornerComma,
                title = "sdfsdfds safdsfd",
                navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
            ),
        ) {
            LazyColumn(state = rememberLazyListState()) {
                items(20) {
                    AccorText(
                        modifier = Modifier.padding(16.dp),
                        text = AccorTextValue.String(
                            "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                                " Aliquam congue sem quis urna " +
                                "congue, sit amet fermentum sapien vulputate." +
                                " Nunc ac mollis magna. Pellentesque quis luctus " +
                                "sem. Aliquam nec mattis arcu, eu pharetra enim." +
                                " In in orci in nibh volutpat tincidunt in id " +
                                "justo. Nulla euismod metus nec mauris convallis tempus." +
                                " Aenean tempor laoreet nisl non " +
                                "lobortis. Pellentesque commodo vitae lorem hendrerit pulvinar." +
                                " Integer id mi mi. Duis orci " +
                                "tellus, luctus laoreet arcu quis, consectetur finibus purus." +
                                " Integer tellus erat, " +
                                "scelerisque sit amet magna et, tristique hendrerit libero." +
                                " Cras tempus sapien eros, id " +
                                "eleifend elit ornare in.",
                        ),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@Composable
@AccorPreviews
private fun PreviewLargeCornerDefault() {
    AccorTheme {
        AccorSlidingScaffold(
            testTagPageContext = AccorTestTag.Transverse.Preview,
            headerMode = AccorSlidingScaffoldHeaderMode.Large(
                contentTopMode = ContentTopMode.CornerDefault,
                title = "sdfsdfds safdsfd",
                navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
            ),
        ) {
            LazyColumn(state = rememberLazyListState()) {
                items(20) {
                    AccorText(
                        modifier = Modifier.padding(16.dp),
                        text = AccorTextValue.String(
                            "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                                " Aliquam congue sem quis urna " +
                                "congue, sit amet fermentum sapien vulputate." +
                                " Nunc ac mollis magna. Pellentesque quis luctus " +
                                "sem. Aliquam nec mattis arcu, eu pharetra enim." +
                                " In in orci in nibh volutpat tincidunt in id " +
                                "justo. Nulla euismod metus nec mauris convallis tempus." +
                                " Aenean tempor laoreet nisl non " +
                                "lobortis. Pellentesque commodo vitae lorem hendrerit pulvinar." +
                                " Integer id mi mi. Duis orci " +
                                "tellus, luctus laoreet arcu quis, consectetur finibus purus." +
                                " Integer tellus erat, " +
                                "scelerisque sit amet magna et, tristique hendrerit libero." +
                                " Cras tempus sapien eros, id " +
                                "eleifend elit ornare in.",
                        ),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@Composable
@AccorPreviews
private fun PreviewLargeCornerComma() {
    AccorTheme {
        AccorSlidingScaffold(
            testTagPageContext = AccorTestTag.Transverse.Preview,
            headerMode = AccorSlidingScaffoldHeaderMode.Large(
                contentTopMode = ContentTopMode.CornerComma,
                title = "sdfsdfds safdsfd",
                navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
            ),
        ) {
            LazyColumn(state = rememberLazyListState()) {
                items(20) {
                    AccorText(
                        modifier = Modifier.padding(16.dp),
                        text = AccorTextValue.String(
                            "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                                " Aliquam congue sem quis urna " +
                                "congue, sit amet fermentum sapien vulputate." +
                                " Nunc ac mollis magna. Pellentesque quis luctus " +
                                "sem. Aliquam nec mattis arcu, eu pharetra enim." +
                                " In in orci in nibh volutpat tincidunt in id " +
                                "justo. Nulla euismod metus nec mauris convallis tempus." +
                                " Aenean tempor laoreet nisl non " +
                                "lobortis. Pellentesque commodo vitae lorem hendrerit pulvinar." +
                                " Integer id mi mi. Duis orci " +
                                "tellus, luctus laoreet arcu quis, consectetur finibus purus." +
                                " Integer tellus erat, " +
                                "scelerisque sit amet magna et, tristique hendrerit libero." +
                                " Cras tempus sapien eros, id " +
                                "eleifend elit ornare in.",
                        ),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@Composable
@AccorPreviews
private fun PreviewCustomCornerDefault() {
    AccorTheme {
        AccorSlidingScaffold(
            testTagPageContext = AccorTestTag.Transverse.Preview,
            headerMode = AccorSlidingScaffoldHeaderMode.Custom(
                contentTopMode = ContentTopMode.CornerDefault,
                navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
                content = { contentPadding ->
                    AccorTheme(isInDarkTheme = true) {
                        Box(modifier = Modifier.accorFillMaxWidth()) {
                            AccorImage(
                                modifier = Modifier
                                    .matchParentSize()
                                    .drawWithContent {
                                        drawContent()
                                        drawRect(Color.Black.copy(alpha = 0.3F))
                                    },
                                painter = BrushPainter(brush = AccorColor.NewColors.GoldGradient),
                                contentDescription = null,
                                testTagComponent = "",
                                contentScale = ContentScale.Crop,
                            )
                            Spacer(
                                modifier = Modifier
                                    .padding(contentPadding)
                                    .height(600.dp),
                            )
                        }
                    }
                },
            ),
        ) {
            LazyColumn(state = rememberLazyListState()) {
                items(20) {
                    AccorText(
                        modifier = Modifier.padding(16.dp),
                        text = AccorTextValue.String(
                            "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                                " Aliquam congue sem quis urna " +
                                "congue, sit amet fermentum sapien vulputate." +
                                " Nunc ac mollis magna. Pellentesque quis luctus " +
                                "sem. Aliquam nec mattis arcu, eu pharetra enim." +
                                " In in orci in nibh volutpat tincidunt in id " +
                                "justo. Nulla euismod metus nec mauris convallis tempus." +
                                " Aenean tempor laoreet nisl non " +
                                "lobortis. Pellentesque commodo vitae lorem hendrerit pulvinar." +
                                " Integer id mi mi. Duis orci " +
                                "tellus, luctus laoreet arcu quis, consectetur finibus purus." +
                                " Integer tellus erat, " +
                                "scelerisque sit amet magna et, tristique hendrerit libero." +
                                " Cras tempus sapien eros, id " +
                                "eleifend elit ornare in.",
                        ),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}

@Composable
@AccorPreviews
private fun PreviewCustomCornerComma() {
    AccorTheme {
        AccorSlidingScaffold(
            testTagPageContext = AccorTestTag.Transverse.Preview,
            headerMode = AccorSlidingScaffoldHeaderMode.Custom(
                contentTopMode = ContentTopMode.CornerComma,
                navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
                content = { contentPadding ->
                    AccorTheme(isInDarkTheme = true) {
                        Box(modifier = Modifier.accorFillMaxWidth()) {
                            AccorImage(
                                modifier = Modifier
                                    .matchParentSize()
                                    .drawWithContent {
                                        drawContent()
                                        drawRect(Color.Black.copy(alpha = 0.3F))
                                    },
                                painter = BrushPainter(brush = AccorColor.NewColors.GoldGradient),
                                contentDescription = null,
                                testTagComponent = "",
                                contentScale = ContentScale.Crop,
                            )
                            Spacer(
                                modifier = Modifier
                                    .padding(contentPadding)
                                    .height(600.dp),
                            )
                        }
                    }
                },
            ),
        ) {
            LazyColumn(state = rememberLazyListState()) {
                items(20) {
                    AccorText(
                        modifier = Modifier.padding(16.dp),
                        text = AccorTextValue.String(
                            "Lorem ipsum dolor sit amet, consectetur adipiscing elit." +
                                " Aliquam congue sem quis urna " +
                                "congue, sit amet fermentum sapien vulputate." +
                                " Nunc ac mollis magna. Pellentesque quis luctus " +
                                "sem. Aliquam nec mattis arcu, eu pharetra enim." +
                                " In in orci in nibh volutpat tincidunt in id " +
                                "justo. Nulla euismod metus nec mauris convallis tempus." +
                                " Aenean tempor laoreet nisl non " +
                                "lobortis. Pellentesque commodo vitae lorem hendrerit pulvinar." +
                                " Integer id mi mi. Duis orci " +
                                "tellus, luctus laoreet arcu quis, consectetur finibus purus." +
                                " Integer tellus erat, " +
                                "scelerisque sit amet magna et, tristique hendrerit libero." +
                                " Cras tempus sapien eros, id " +
                                "eleifend elit ornare in.",
                        ),
                        style = AccorTextStyle.Body1(),
                        testTagComponent = "",
                    )
                }
            }
        }
    }
}
