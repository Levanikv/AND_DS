package com.accor.designsystem.compose.topappbar

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.isLight
import com.accor.designsystem.utils.enableEdgeToEdge
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun AccorSmallTopAppBar(
    modifier: Modifier = Modifier,
    title: String?,
    subtitle: String? = null,
    navigationIconMode: AccorTopAppBarNavigationIconMode,
    actions: ImmutableList<TopAppBarAction> = persistentListOf(),
    colors: AccorSmallTopAppBarColors = AccorSmallTopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior,
    shouldProvideWindowInsets: Boolean = WindowInsets.statusBars.getTop(LocalDensity.current) > 0,
) {
    androidx.compose.material3.MaterialTheme(
        typography = androidx.compose.material3.MaterialTheme.typography.copy(
            titleLarge = AccorTypography.title2,
        ),
    ) {
        val context = LocalContext.current
        val fraction by remember {
            derivedStateOf { if (scrollBehavior.state.overlappedFraction > SCROLL_THRESHOLD_FRACTION) 1F else 0F }
        }
        val navigationIconColor by animateColorAsState(
            targetValue = lerp(colors.navigationIconColor, colors.scrolledNavigationIconColor, fraction),
            label = "NavigationIconColor",
        )
        val titleColor by animateColorAsState(
            targetValue = lerp(colors.titleColor, colors.scrolledTitleColor, fraction),
            label = "TitleColor",
        )
        val actionIconColor by animateColorAsState(
            targetValue = lerp(colors.actionIconColor, colors.scrolledActionIconColor, fraction),
            label = "ActionIconColor",
        )

        LaunchedEffect(fraction == 0F, colors.statusBarIconsDark, colors.scrolledStatusBarIconsDark) {
            context.enableEdgeToEdge(
                darkStatusBar = if (fraction == 0F) !colors.statusBarIconsDark else !colors.scrolledStatusBarIconsDark,
            )
        }
        TopAppBar(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.TopBar, component = "topAppBar"),
            title = {
                title?.takeIf { it.isNotBlank() }?.let { title ->
                    if (subtitle.isNullOrBlank()) {
                        Text(
                            modifier = Modifier.accorTestTag(
                                type = AccorTestTag.Type.TopBar,
                                component = "topAppBarTitle",
                            ),
                            text = title,
                            maxLines = 2,
                        )
                    } else {
                        Column {
                            Text(
                                modifier = Modifier.accorTestTag(
                                    type = AccorTestTag.Type.TopBar,
                                    component = "topAppBarTitle",
                                ),
                                text = title,
                                maxLines = 1,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                modifier = Modifier.accorTestTag(
                                    type = AccorTestTag.Type.TopBar,
                                    component = "topAppBarSubtitle",
                                ),
                                text = subtitle,
                                style = AccorTypography.caption,
                                color = AccorColor.NewColors.OnSurfaceMid,
                                maxLines = 1,
                            )
                        }
                    }
                }
            },
            navigationIcon = { AccorTopAppBarNavigationIcon(navigationIconMode = navigationIconMode) },
            actions = {
                AccorTopAppBarActions(
                    actions = actions,
                    actionBackgroundColor = if (fraction > 0F) colors.scrolledContainerColor
                    else colors.actionIconColor,
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colors.containerColor,
                scrolledContainerColor = colors.scrolledContainerColor,
                navigationIconContentColor = navigationIconColor,
                titleContentColor = titleColor,
                actionIconContentColor = actionIconColor,
            ),
            scrollBehavior = scrollBehavior,
            windowInsets = if (shouldProvideWindowInsets) {
                WindowInsets.systemBars.union(WindowInsets.displayCutout)
                    .only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top)
            } else {
                WindowInsets.systemBars.union(WindowInsets.displayCutout)
                    .only(WindowInsetsSides.Horizontal)
            },
        )
    }
}

object AccorSmallTopAppBarDefaults {

    @Composable
    fun transparentTopAppBarColors(
        scrolledContainerColor: Color = SurfaceContainerMid,
        navigationIconColor: Color = getColor(
            light = MaterialTheme.colors.surface,
            dark = MaterialTheme.colors.onSurface,
        ),
        scrolledNavigationIconColor: Color = if (scrolledContainerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        titleColor: Color = getColor(
            light = MaterialTheme.colors.surface,
            dark = MaterialTheme.colors.onSurface,
        ),
        scrolledTitleColor: Color = if (scrolledContainerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        actionIconColor: Color = getColor(
            light = MaterialTheme.colors.surface,
            dark = MaterialTheme.colors.onSurface,
        ),
        scrolledActionIconColor: Color = if (scrolledContainerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        statusBarIconsDark: Boolean = false,
        scrolledStatusBarIconsDark: Boolean = scrolledContainerColor.isLight(),
    ): AccorSmallTopAppBarColors = AccorSmallTopAppBarColors(
        containerColor = scrolledContainerColor.copy(alpha = 0F),
        scrolledContainerColor = scrolledContainerColor,
        navigationIconColor = navigationIconColor,
        scrolledNavigationIconColor = scrolledNavigationIconColor,
        titleColor = titleColor,
        scrolledTitleColor = scrolledTitleColor,
        actionIconColor = actionIconColor,
        scrolledActionIconColor = scrolledActionIconColor,
        statusBarIconsDark = statusBarIconsDark,
        scrolledStatusBarIconsDark = scrolledStatusBarIconsDark,
    )

    @Composable
    fun topAppBarColors(
        containerColor: Color = MaterialTheme.colors.background,
        scrolledContainerColor: Color = SurfaceContainerMid,
        navigationIconColor: Color = if (containerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        scrolledNavigationIconColor: Color = if (scrolledContainerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        titleColor: Color = if (containerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        scrolledTitleColor: Color = if (scrolledContainerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        actionIconColor: Color = if (containerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        scrolledActionIconColor: Color = if (scrolledContainerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        },
        statusBarIconsDark: Boolean = containerColor.isLight(),
        scrolledStatusBarIconsDark: Boolean = scrolledContainerColor.isLight(),
    ): AccorSmallTopAppBarColors = AccorSmallTopAppBarColors(
        containerColor = containerColor,
        scrolledContainerColor = scrolledContainerColor,
        navigationIconColor = navigationIconColor,
        scrolledNavigationIconColor = scrolledNavigationIconColor,
        titleColor = titleColor,
        scrolledTitleColor = scrolledTitleColor,
        actionIconColor = actionIconColor,
        scrolledActionIconColor = scrolledActionIconColor,
        statusBarIconsDark = statusBarIconsDark,
        scrolledStatusBarIconsDark = scrolledStatusBarIconsDark,
    )
}

data class AccorSmallTopAppBarColors(
    val containerColor: Color,
    val scrolledContainerColor: Color,
    val navigationIconColor: Color,
    val scrolledNavigationIconColor: Color,
    val titleColor: Color,
    val scrolledTitleColor: Color,
    val actionIconColor: Color,
    val scrolledActionIconColor: Color,
    val statusBarIconsDark: Boolean,
    val scrolledStatusBarIconsDark: Boolean,
)

private const val SCROLL_THRESHOLD_FRACTION = 0.01F
