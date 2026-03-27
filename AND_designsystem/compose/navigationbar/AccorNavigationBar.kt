package com.accor.designsystem.compose.navigationbar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.AccorColor.NewColors.Danger
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineHigh
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey24
import com.accor.designsystem.compose.AccorColor.Raw.NavalGrey96
import com.accor.designsystem.compose.AccorColor.Raw.Stratos13
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.tooltip.AccorRichTooltip
import com.accor.designsystem.compose.tooltip.AccorTooltip
import com.accor.designsystem.compose.tooltip.AccorTooltipAction
import com.accor.designsystem.compose.tooltip.AccorTooltipPreferredVerticalPosition
import com.accor.designsystem.compose.tooltip.rememberAccorRichTooltipPositionProvider
import com.accor.designsystem.compose.utils.OnSafeClick
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.isLargeFont
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.translations.R

@SuppressWarnings("LongMethod")
@Composable
fun AccorNavigationBar(
    modifier: Modifier = Modifier,
    navigationBarItems: List<AccorNavigationBarItem>,
    selectedNavigationBarItem: AccorNavigationBarItem,
    onNavigationBarItemSelected: (index: Int, item: AccorNavigationBarItem) -> Unit,
) {
    val containerColor = SurfaceContainerMid
    val contentColor = getColor(light = OnSurfaceLow, dark = OutlineHigh)
    val indicatorColor = getColor(light = NavalGrey96, dark = NavalGrey24)

    NavigationBar(
        modifier = modifier
            .accorFillMaxWidth()
            .accorTestTag(
                type = AccorTestTag.Type.BottomBar,
                component = "container",
            ),
        containerColor = containerColor,
        contentColor = contentColor,
        windowInsets = WindowInsets.systemBars.union(WindowInsets.displayCutout)
            .only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom),
    ) {
        navigationBarItems.forEachIndexed { index, item ->
            val interactionSource = remember { MutableInteractionSource() }
            val onSafeClick = remember { OnSafeClick() }
            val isItemSelected = item == selectedNavigationBarItem

            NavigationBarItem(
                modifier = Modifier
                    .onlyIf(item.isHighlighted) {
                        val highlightedContentDescription = stringResource(
                            R.string.nav_account_warning_content_description,
                        )
                        semantics { this.contentDescription = highlightedContentDescription }
                    }
                    .accorTestTag(type = AccorTestTag.Type.BottomBar, component = item.testTagComponent),
                icon = {
                    Tooltip(
                        interactionSource = interactionSource,
                        item = item,
                    ) {
                        Box(contentAlignment = Alignment.TopEnd) {
                            Icon(imageVector = item.icon, contentDescription = item.title)
                            Spacer(
                                modifier = Modifier
                                    .graphicsLayer { alpha = if (item.isHighlighted) 1F else 0F }
                                    .size(10.dp)
                                    .padding(1.dp)
                                    .border(
                                        width = 1.dp,
                                        color = if (isItemSelected) indicatorColor else containerColor,
                                        shape = CircleShape,
                                    )
                                    .padding(1.dp)
                                    .background(color = Danger, shape = CircleShape),
                            )
                        }
                    }
                },
                label = if (!isLargeFont()) {
                    {
                        Text(
                            text = item.title,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            autoSize = TextAutoSize.StepBased(
                                minFontSize = 10.sp,
                                maxFontSize = 12.sp,
                                stepSize = 0.10.sp,
                            ),
                        )
                    }
                } else {
                    null
                },
                selected = isItemSelected,
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = indicatorColor,
                    selectedIconColor = getColor(light = Stratos13, dark = NavalGrey96),
                    selectedTextColor = getColor(light = Stratos13, dark = NavalGrey96),
                    unselectedIconColor = contentColor,
                    unselectedTextColor = contentColor,
                ),
                interactionSource = interactionSource,
                onClick = { onSafeClick.onClick { onNavigationBarItemSelected(index, item) } },
            )
        }
    }
}

@Composable
private fun Tooltip(
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource,
    item: AccorNavigationBarItem,
    content: @Composable () -> Unit,
) {
    val actionText = item.tooltip?.actionText

    AccorTooltip(
        modifier = modifier,
        label = item.title,
        positioning = TooltipAnchorPosition.Above,
        testTagComponent = "${item.testTagComponent}Tooltip",
    ) {
        AccorRichTooltip(
            isVisible = item.tooltip != null,
            title = item.tooltip?.title ?: AccorTextValue.String(""),
            message = item.tooltip?.message ?: AccorTextValue.String(""),
            action = if (actionText.isNullOrBlank() || item.tooltip.onActionClick == null) null
            else AccorTooltipAction(text = actionText, onClick = item.tooltip.onActionClick),
            interactionSource = interactionSource,
            positionProvider = rememberAccorRichTooltipPositionProvider(
                spacingVerticalBetweenTooltipAndAnchor = 20.dp,
                preferredVerticalPosition = AccorTooltipPreferredVerticalPosition.ABOVE,
            ),
            testTagComponent = "${item.testTagComponent}Tooltip",
            onDismiss = item.tooltip?.onDismiss ?: {},
            content = content,
        )
    }
}

@AccorPreviews
@Composable
private fun AccorNavigationBarPreview() {
    AccorTheme {
        val navigationItems = listOf(
            AccorNavigationBarItem(
                title = "Home",
                icon = Icons.Filled.Home,
                isHighlighted = false,
                testTagComponent = "home",
            ),
            AccorNavigationBarItem(
                title = "booking",
                icon = Icons.Filled.Bookmark,
                isHighlighted = false,
                testTagComponent = "booking",
            ),
            AccorNavigationBarItem(
                title = "login",
                icon = Icons.AutoMirrored.Filled.Login,
                isHighlighted = true,
                testTagComponent = "login",
            ),
        )
        var selectedNavigationBarItem by remember { mutableStateOf(navigationItems[0]) }

        AccorNavigationBar(
            navigationBarItems = navigationItems,
            selectedNavigationBarItem = selectedNavigationBarItem,
            onNavigationBarItemSelected = { _, item -> selectedNavigationBarItem = item },
        )
    }
}

data class AccorNavigationBarItem(
    val title: String,
    val icon: ImageVector,
    val isHighlighted: Boolean,
    val tooltip: Tooltip? = null,
    val testTagComponent: String,
) {

    data class Tooltip(
        val title: AccorTextValue,
        val message: AccorTextValue,
        val actionText: String? = null,
        val onActionClick: (() -> Unit)? = null,
        val onDismiss: () -> Unit,
    )
}
