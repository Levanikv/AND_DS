package com.accor.designsystem.compose.scaffold

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.BottomSheetDefaults.DragHandle
import androidx.compose.material3.SnackbarDuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.modifier.windowinsets.getStatusBarHeightPx
import com.accor.designsystem.compose.scaffold.bottomsheetscaffold.BottomSheetScaffold
import com.accor.designsystem.compose.scaffold.bottomsheetscaffold.BottomSheetScaffoldState
import com.accor.designsystem.compose.scaffold.bottomsheetscaffold.BottomSheetState
import com.accor.designsystem.compose.snackbar.AccorSnackbarHost
import com.accor.designsystem.compose.snackbar.showSnackbar
import com.accor.designsystem.compose.utils.LocalAccorTestTagPageContext
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.isLargeScreen

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AccorBottomSheetScaffold(
    modifier: Modifier = Modifier,
    testTagPageContext: AccorTestTag.PageContext,
    topBar: @Composable (() -> Unit)? = null,
    backgroundColor: Color = MaterialTheme.colors.background,
    snackbarMessage: String? = null,
    snackbarActionLabel: String? = null,
    snackbarDuration: SnackbarDuration = SnackbarDuration.Short,
    onSnackbarActionClick: () -> Unit = {},
    onSnackbarDismissed: () -> Unit = {},
    scaffoldState: BottomSheetScaffoldState<SheetValue>,
    sheetMaxWidth: Dp = BottomSheetDefaults.SheetMaxWidth,
    sheetContentColor: Color = contentColorFor(backgroundColor),
    sheetSwipeEnabled: Boolean = true,
    sheetCornerRadiusAnimationEnabled: Boolean = !isLargeScreen(),
    sheetDragHandleVisible: Boolean = true,
    sheetContent: @Composable ColumnScope.() -> Unit,
    contentColor: Color = contentColorFor(backgroundColor),
    content: @Composable (PaddingValues) -> Unit,
) {
    val statusBarHeightInPxForDragHandle = getStatusBarHeightPx().toInt().takeIf { it > 0 } ?: 0
    val bottomSheetOffset = scaffoldState.bottomSheetState.safeOffset
    val ratioForDragHandle = (if (
        bottomSheetOffset.isNaN() ||
        statusBarHeightInPxForDragHandle <= 0 ||
        bottomSheetOffset > statusBarHeightInPxForDragHandle
    ) {
        1F
    } else {
        bottomSheetOffset.div(statusBarHeightInPxForDragHandle).takeUnless { it.isNaN() } ?: 1F
    }).coerceIn(0F, 1F)

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            scaffoldState.snackbarHostState.showSnackbar(
                message = snackbarMessage,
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

    LaunchedEffect(scaffoldState.bottomSheetState.offset) {
        val minAnchorOffset = scaffoldState.bottomSheetState.draggableState.anchors.minAnchor()
        if (scaffoldState.bottomSheetState.offset == minAnchorOffset) {
            val anchor = scaffoldState.bottomSheetState.draggableState.anchors.closestAnchor(minAnchorOffset)
            if (anchor != null) scaffoldState.bottomSheetState.snapTo(anchor)
        }
    }

    CompositionLocalProvider(LocalAccorTestTagPageContext provides testTagPageContext) {
        BottomSheetScaffold(
            modifier = modifier
                .accorFillMaxSize()
                .semantics { testTagsAsResourceId = true }
                .accorTestTag(
                    type = AccorTestTag.Type.View,
                    component = "screen",
                ),
            scaffoldState = scaffoldState,
            topBar = topBar,
            snackbarHost = { AccorSnackbarHost(hostState = scaffoldState.snackbarHostState) },
            sheetMaxWidth = sheetMaxWidth,
            sheetDragHandle = sheetDragHandleVisible.takeIf { it }?.let {
                {
                    AccorBottomSheetDragHandle(modifier = Modifier.graphicsLayer { alpha = ratioForDragHandle })
                }
            },
            sheetSwipeEnabled = sheetSwipeEnabled,
            sheetContainerColor = backgroundColor,
            sheetContentColor = sheetContentColor,
            sheetCornerRadiusAnimationEnabled = sheetCornerRadiusAnimationEnabled,
            sheetContent = sheetContent,
            containerColor = backgroundColor,
            contentColor = contentColor,
            content = content,
        )
    }
}

@Composable
fun AccorBottomSheetDragHandle(
    modifier: Modifier = Modifier,
) {
    DragHandle(
        modifier = modifier,
        color = AccorColor.NewColors.OutlineLow,
    )
}

@OptIn(ExperimentalFoundationApi::class)
val <T : Any> BottomSheetState<T>.safeOffset: Float
    get() = try {
        requireOffset()
    } catch (e: IllegalStateException) {
        Float.NaN
    }

enum class SheetValue {
    Collapsed,
    PartiallyExpanded,
    Expanded,
}

val DragHandleHeight = 48.dp
