@file:SuppressWarnings("LongParameterList", "LongMethod", "ComplexMethod", "ComplexCondition")

package com.accor.designsystem.compose.scaffold

import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.BottomSheetDefaults.DragHandle
import androidx.compose.material3.FabPosition
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.LayoutBoundsHolder
import androidx.compose.ui.layout.layoutBounds
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.zIndex
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.bottomappbar.AccorBottomAppBar
import com.accor.designsystem.compose.bottomappbar.AccorBottomAppBarMode
import com.accor.designsystem.compose.floatingactionbutton.AccorFloatingActionButton
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.modifier.windowinsets.navigationBarsPaddingBottom
import com.accor.designsystem.compose.snackbar.AccorSnackbarHost
import com.accor.designsystem.compose.snackbar.showSnackbar
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.topappbar.AccorSmallTopAppBar
import com.accor.designsystem.compose.topappbar.AccorTopAppBarDefaults
import com.accor.designsystem.compose.topappbar.AccorTopAppBarNavigationIconMode
import com.accor.designsystem.compose.topappbar.TopAppBarHeight
import com.accor.designsystem.compose.utils.LocalAccorTestTagPageContext
import com.accor.designsystem.compose.utils.LocalAccorViewportBounds
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.isLargeScreen
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import com.accor.designsystem.utils.enableEdgeToEdge
import com.accor.designsystem.utils.isStatusBarDark
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AccorScaffold(
    modifier: Modifier = Modifier,
    testTagPageContext: AccorTestTag.PageContext,
    topBar: @Composable (() -> Unit)? = null,
    bottomBar: @Composable (() -> Unit)? = null,
    snackbarMessage: String? = null,
    snackbarActionLabel: String? = null,
    onSnackbarActionClick: () -> Unit = {},
    snackbarDuration: SnackbarDuration = SnackbarDuration.Short,
    onSnackbarDismissed: () -> Unit = {},
    floatingActionButton: (@Composable () -> Unit)? = null,
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    backgroundColor: Color = MaterialTheme.colors.background,
    contentColor: Color = contentColorFor(backgroundColor),
    content: @Composable (PaddingValues) -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(
                message = it,
                actionLabel = snackbarActionLabel,
                onActionClick = onSnackbarActionClick,
                onDismissed = onSnackbarDismissed,
                duration = snackbarDuration,
            )
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            if (snackbarMessage != null) onSnackbarDismissed()
        }
    }

    CompositionLocalProvider(LocalAccorTestTagPageContext provides testTagPageContext) {
        Scaffold(
            modifier = modifier
                .accorFillMaxSize()
                .semantics { testTagsAsResourceId = true }
                .accorTestTag(
                    type = AccorTestTag.Type.View,
                    component = "screen",
                ),
            topBar = topBar ?: {},
            bottomBar = bottomBar ?: {},
            snackbarHost = {
                AccorSnackbarHost(
                    modifier = Modifier
                        .zIndex(2F)
                        .onlyIf(bottomBar == null) {
                            navigationBarsPaddingBottom()
                        },
                    hostState = snackbarHostState,
                )
            },
            floatingActionButton = {
                if (floatingActionButton != null) {
                    Box(
                        modifier = Modifier
                            .windowInsetsPadding(
                                WindowInsets.systemBars.union(WindowInsets.displayCutout)
                                    .only(WindowInsetsSides.Horizontal)
                            )
                            .onlyIf(bottomBar == null) {
                                navigationBarsPaddingBottom()
                            },
                    ) {
                        floatingActionButton()
                    }
                }
            },
            floatingActionButtonPosition = floatingActionButtonPosition,
            containerColor = backgroundColor,
            contentColor = contentColor,
            contentWindowInsets = WindowInsets.systemBars.union(WindowInsets.displayCutout)
                .only(WindowInsetsSides.Horizontal),
            content = { innerPadding ->
                val viewportBounds = remember { LayoutBoundsHolder() }

                Spacer(
                    Modifier
                        .accorFillMaxSize()
                        .padding(innerPadding)
                        .layoutBounds(viewportBounds)
                        .accorHideFromAccessibility(),
                )
                CompositionLocalProvider(LocalAccorViewportBounds provides viewportBounds) {
                    content(innerPadding)
                }
            },
        )
    }
}

@Deprecated("Use signature without BottomSheet. How to show a BottomSheet? -> compose-navigation")
@Composable
fun AccorScaffold(
    modifier: Modifier = Modifier,
    testTagPageContext: AccorTestTag.PageContext,
    topBar: @Composable (() -> Unit)? = null,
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
    shouldSkipBottomSheetHalfExpanded: Boolean = true,
    onBottomSheetHidden: () -> Unit = {},
    floatingActionButton: (@Composable () -> Unit)? = null,
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    backgroundColor: Color = MaterialTheme.colors.background,
    scrollBehavior: TopAppBarScrollBehavior = AccorTopAppBarDefaults.pinnedScrollBehavior(),
    contentColor: Color = contentColorFor(backgroundColor),
    content: @Composable (PaddingValues) -> Unit,
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val isBottomSheetDisplayable = isBottomSheetVisible && bottomSheetContent != null
    val snackbarHostState = remember { SnackbarHostState() }
    val bottomSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = shouldSkipBottomSheetHalfExpanded,
    )
    var isCurrentBottomSheetVisible by rememberSaveable("isCurrentBottomSheetVisible") {
        mutableStateOf(false)
    }
    val statusBarHeightInPxForDragHandle = WindowInsets.statusBars.getTop(LocalDensity.current).takeIf { it > 0 } ?: 0
    val statusBarHeightInPx = WindowInsets.statusBars.getTop(LocalDensity.current).takeIf { it > 0 }
        ?: STATUS_BAR_NOT_FOUND_HEIGHT_IN_PX
    val bottomSheetOffset = bottomSheetState.offset
    val ratioForDragHandle = (if (
        bottomSheetOffset.isNaN() ||
        statusBarHeightInPxForDragHandle <= 0 ||
        bottomSheetOffset > statusBarHeightInPxForDragHandle
    ) {
        1F
    } else {
        bottomSheetOffset.div(statusBarHeightInPxForDragHandle).takeUnless { it.isNaN() } ?: 1F
    }).coerceIn(0F, 1F)
    val ratio = (if (bottomSheetOffset.isNaN() || bottomSheetOffset > statusBarHeightInPx) {
        1F
    } else {
        bottomSheetOffset.div(statusBarHeightInPx).takeUnless { it.isNaN() } ?: 1F
    }).coerceIn(0F, 1F)
    val cornerRadius = if (isLargeScreen()) BottomSheetCornerRadius
    else BottomSheetCornerRadius.times(ratio).coerceAtLeast(0.dp)
    var isStatusBarDark by rememberSaveable { mutableStateOf(context.isStatusBarDark()) }
    val isThemeDark = !MaterialTheme.colors.isLight
    val fraction by remember {
        derivedStateOf { if (scrollBehavior.state.overlappedFraction > SCROLL_THRESHOLD_FRACTION) 1F else 0F }
    }
    val handleBottomSheetHidden = {
        isCurrentBottomSheetVisible = false
        onBottomSheetHidden()
    }
    val initiateBottomSheetClosure = {
        coroutineScope.launch { bottomSheetState.hide() }.invokeOnCompletion {
            handleBottomSheetHidden()
        }
    }

    LaunchedEffect(fraction == 0F) {
        delay(DELAY_BEFORE_CHANGING_IS_STATUS_BAR_DARK_WHEN_BS_EXPANDED)
        isStatusBarDark = context.isStatusBarDark()
    }

    LaunchedEffect(
        isBottomSheetVisible &&
            isCurrentBottomSheetVisible &&
            bottomSheetState.currentValue == SheetValue.Expanded &&
            bottomSheetState.targetValue == SheetValue.Expanded &&
            bottomSheetState.offset == 0F
    ) {
        if (
            isBottomSheetVisible &&
            isCurrentBottomSheetVisible &&
            bottomSheetState.currentValue == SheetValue.Expanded &&
            bottomSheetState.targetValue == SheetValue.Expanded &&
            bottomSheetState.offset == 0F
        ) {
            context.enableEdgeToEdge(darkStatusBar = isThemeDark)
        } else if (
            isBottomSheetVisible ||
            isCurrentBottomSheetVisible ||
            bottomSheetState.currentValue != SheetValue.Hidden
        ) {
            context.enableEdgeToEdge(darkStatusBar = isStatusBarDark)
        }
    }

    LaunchedEffect(isBottomSheetDisplayable) {
        /**
         * Checks the target state of the bottom sheet.
         *
         * This verification is necessary because the visibility state of the bottom sheet
         * (`bottomSheet.isVisible`) changes asynchronously during the animation process.
         * By confirming the target state, we ensure that we handle the bottom sheet's
         * visibility correctly during the animation.
         */
        if (!isBottomSheetDisplayable && bottomSheetState.isVisible
            && bottomSheetState.targetValue != SheetValue.Hidden
        ) {
            /**
             * Invoked when the bottom sheet is hidden through an action
             * other than the user clicking outside of it or dragging it.
             */
            initiateBottomSheetClosure()
        } else if (isBottomSheetDisplayable) {
            isCurrentBottomSheetVisible = true
        }
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(
                message = it,
                actionLabel = snackbarActionLabel,
                onActionClick = onSnackbarActionClick,
                onDismissed = onSnackbarDismissed,
                duration = snackbarDuration,
            )
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            if (snackbarMessage != null) onSnackbarDismissed()
        }
    }

    CompositionLocalProvider(LocalAccorTestTagPageContext provides testTagPageContext) {
        Scaffold(
            modifier = modifier
                .accorFillMaxSize()
                .semantics { testTagsAsResourceId = true }
                .accorTestTag(
                    type = AccorTestTag.Type.View,
                    component = "screen",
                ),
            topBar = topBar ?: {},
            bottomBar = bottomBar ?: {},
            snackbarHost = {
                AccorSnackbarHost(
                    modifier = Modifier
                        .zIndex(2F)
                        .onlyIf(bottomBar == null) {
                            navigationBarsPaddingBottom()
                        },
                    hostState = snackbarHostState,
                )
            },
            floatingActionButton = {
                if (floatingActionButton != null) {
                    Box(
                        modifier = Modifier
                            .windowInsetsPadding(
                                WindowInsets.systemBars.union(WindowInsets.displayCutout)
                                    .only(WindowInsetsSides.Horizontal)
                            )
                            .onlyIf(bottomBar == null) {
                                navigationBarsPaddingBottom()
                            },
                    ) {
                        floatingActionButton()
                    }
                }
            },
            floatingActionButtonPosition = floatingActionButtonPosition,
            containerColor = backgroundColor,
            contentColor = contentColor,
            contentWindowInsets = WindowInsets.systemBars.union(WindowInsets.displayCutout)
                .only(WindowInsetsSides.Horizontal),
            content = { innerPadding ->
                val viewportBounds = remember { LayoutBoundsHolder() }

                Spacer(
                    Modifier
                        .accorFillMaxSize()
                        .padding(innerPadding)
                        .layoutBounds(viewportBounds)
                        .accorHideFromAccessibility(),
                )
                CompositionLocalProvider(LocalAccorViewportBounds provides viewportBounds) {
                    content(innerPadding)
                }
            },
        )
    }

    if (bottomSheetContent != null && isCurrentBottomSheetVisible) {
        CompositionLocalProvider(LocalAccorTestTagPageContext provides bottomSheetTestTagPageContext) {
            ModalBottomSheet(
                modifier = Modifier.semantics { testTagsAsResourceId = true },
                onDismissRequest = {
                    // This is called after the bottomSheet has been hidden following a user click outside
                    // bottomSheetState.isVisible is now false, calling bottomSheetState.hide() might create a bug
                    // We now just notify the caller that the bottomSheet is hidden
                    handleBottomSheetHidden()
                },
                sheetState = bottomSheetState,
                containerColor = MaterialTheme.colors.surface,
                contentColor = contentColorFor(MaterialTheme.colors.surface),
                shape = RoundedCornerShape(
                    topStart = cornerRadius,
                    topEnd = cornerRadius,
                    bottomEnd = if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.O_MR1) cornerRadius else 0.dp,
                    bottomStart = if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.O_MR1) cornerRadius else 0.dp,
                ),
                dragHandle = {
                    DragHandle(
                        modifier = Modifier.graphicsLayer { alpha = ratioForDragHandle },
                        color = AccorColor.NewColors.OutlineLow,
                    )
                },
                contentWindowInsets = { WindowInsets.safeDrawing.only(WindowInsetsSides.Bottom) },
            ) {
                BottomSheetContent(
                    title = bottomSheetTitle,
                    shouldShowBottomSheetCollapseArrow = shouldShowBottomSheetCollapseArrow,
                    collapseArrowRatio = {
                        if (!shouldShowBottomSheetCollapseArrow) 0F
                        else if (ratio < 1F) ratio
                        else 1F
                    },
                    onCollapseArrowClick = {
                        initiateBottomSheetClosure()
                    },
                    content = bottomSheetContent,
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.BottomSheetContent(
    title: String?,
    shouldShowBottomSheetCollapseArrow: Boolean,
    collapseArrowRatio: () -> Float,
    onCollapseArrowClick: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    val iconSize = LocalViewConfiguration.current.minimumTouchTargetSize.width
    val ratio = collapseArrowRatio()

    if (!title.isNullOrBlank()) {
        Row(
            modifier = Modifier
                .accorFillMaxWidth()
                .onlyIf(shouldShowBottomSheetCollapseArrow) {
                    heightIn(min = TopAppBarHeight).padding(end = 16.dp)
                }
                .onlyIf(!shouldShowBottomSheetCollapseArrow) {
                    padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                },
            verticalAlignment = if (shouldShowBottomSheetCollapseArrow) Alignment.CenterVertically
            else Alignment.Bottom,
        ) {
            if (shouldShowBottomSheetCollapseArrow) {
                AccorIconButton(
                    modifier = Modifier
                        .offset {
                            IntOffset(
                                x = -iconSize
                                    .times(ratio)
                                    .roundToPx(),
                                y = 0,
                            )
                        }
                        .padding(start = 4.dp.times(1F - ratio))
                        .size(iconSize.times(1F - ratio)),
                    iconImageVector = Icons.Filled.ExpandMore,
                    iconContentDescription = null,
                    testTagComponent = "bottomSheetCollapseIcon",
                    onClick = onCollapseArrowClick,
                )
                Spacer(modifier = Modifier.width(lerp(4.dp, 16.dp, ratio)))
            }
            AccorText(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .weight(1F),
                text = AccorTextValue.String(title),
                style = AccorTextStyle.Title2,
                testTagComponent = "bottomSheetTitle",
            )
        }
    } else if (shouldShowBottomSheetCollapseArrow) {
        Box(
            modifier = Modifier.height(lerp(TopAppBarHeight, 16.dp, ratio)),
            contentAlignment = Alignment.CenterStart,
        ) {
            AccorIconButton(
                modifier = Modifier
                    .offset {
                        IntOffset(
                            x = -iconSize
                                .times(ratio)
                                .roundToPx(),
                            y = 0,
                        )
                    }
                    .padding(start = 4.dp.times(1F - ratio))
                    .size(iconSize.times(1F - ratio)),
                iconImageVector = Icons.Filled.ExpandMore,
                iconContentDescription = null,
                testTagComponent = "bottomSheetCollapseIcon",
                onClick = onCollapseArrowClick,
            )
        }
    } else {
        Spacer(modifier = Modifier.height(16.dp))
    }
    content()
}

fun SheetState.isBottomSheetVisible(): Boolean =
    targetValue == SheetValue.Expanded ||
        targetValue == SheetValue.PartiallyExpanded ||
        (targetValue == SheetValue.Hidden && currentValue != SheetValue.Hidden)

val SheetState.offset: Float
    get() = if (isBottomSheetVisible()) {
        try {
            requireOffset()
        } catch (_: IllegalStateException) {
            Float.NaN
        }
    } else {
        Float.NaN
    }

@AccorPreviews
@Composable
private fun AccorScaffoldPreview() {
    AccorTheme {
        AccorScaffold(
            modifier = Modifier.accorFillMaxSize(),
            testTagPageContext = AccorTestTag.Transverse.Preview,
            topBar = {
                AccorSmallTopAppBar(
                    title = "Title",
                    navigationIconMode = AccorTopAppBarNavigationIconMode.Back(onClick = {}),
                    scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(),
                )
            },
            bottomBar = {
                AccorBottomAppBar(
                    mode = AccorBottomAppBarMode.Button(
                        text = "Button",
                        testTagComponent = "",
                        onClick = {},
                    ),
                )
            },
            snackbarMessage = "Snackbar",
            snackbarDuration = SnackbarDuration.Indefinite,
            floatingActionButton = {
                AccorFloatingActionButton(
                    icon = Icons.Filled.Build,
                    testTagComponent = "",
                    onClick = {},
                )
            },
        ) { _ ->
        }
    }
}

private const val STATUS_BAR_NOT_FOUND_HEIGHT_IN_PX = 60
private const val SCROLL_THRESHOLD_FRACTION = 0.01F
private const val DELAY_BEFORE_CHANGING_IS_STATUS_BAR_DARK_WHEN_BS_EXPANDED = 200L
