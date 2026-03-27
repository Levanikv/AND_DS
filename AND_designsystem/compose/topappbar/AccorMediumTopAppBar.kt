@file:SuppressWarnings("LongMethod", "ComplexMethod", "LongParameterList")

package com.accor.designsystem.compose.topappbar

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.TopAppBarState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.isFontScaleExtraLarge
import com.accor.designsystem.compose.utils.isFontScaleLarge
import com.accor.designsystem.compose.utils.isLight
import com.accor.designsystem.utils.enableEdgeToEdge
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Composable
fun AccorMediumTopAppBar(
    modifier: Modifier = Modifier,
    title: String?,
    isTitleLoading: Boolean = false,
    navigationIconMode: AccorTopAppBarNavigationIconMode,
    actions: ImmutableList<TopAppBarAction> = persistentListOf(),
    colors: AccorMediumTopAppBarColors = AccorMediumTopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior,
    shouldProvideWindowInsets: Boolean = WindowInsets.statusBars.getTop(LocalDensity.current) > 0,
) {
    androidx.compose.material3.MaterialTheme(
        typography = androidx.compose.material3.MaterialTheme.typography.copy(
            titleLarge = AccorTypography.title2.copy(
                fontSize = if (isFontScaleExtraLarge()) 13.sp
                else if (isFontScaleLarge()) 16.sp
                else AccorTypography.title2.fontSize,
            ),
            headlineSmall = AccorTypography.h2.copy(
                fontSize = if (isFontScaleExtraLarge()) 18.sp
                else if (isFontScaleLarge()) 25.sp
                else AccorTypography.h2.fontSize,
            ),
        ),
    ) {
        val context = LocalContext.current
        val fraction = scrollBehavior.state.collapsedFraction
        val navigationIconColor by rememberUpdatedState(
            lerp(colors.navigationIconColor, colors.scrolledNavigationIconColor, fraction),
        )
        val titleColor by rememberUpdatedState(
            lerp(
                colors.titleColor,
                colors.scrolledTitleColor,
                fraction,
            ),
        )
        val actionIconColor by rememberUpdatedState(
            lerp(
                colors.actionIconColor,
                colors.scrolledActionIconColor,
                fraction,
            ),
        )

        LaunchedEffect(fraction == 0F, colors.statusBarIconsDark, colors.scrolledStatusBarIconsDark) {
            context.enableEdgeToEdge(
                darkStatusBar = if (fraction == 0F) !colors.statusBarIconsDark else !colors.scrolledStatusBarIconsDark,
            )
        }

        MediumTopAppBar(
            modifier = modifier.accorTestTag(
                type = AccorTestTag.Type.TopBar,
                component = "topAppBar",
            ),
            title = {
                if (isTitleLoading) {
                    Box(
                        modifier = Modifier
                            .requiredWidth(140.dp)
                            .accorTestTag(
                                type = AccorTestTag.Type.TopBar,
                                component = "topAppBarTitle",
                            ),
                    ) {
                        Text(text = "")
                        Spacer(
                            modifier = Modifier
                                .matchParentSize()
                                .padding(vertical = 2.dp)
                                .accorPlaceholder(isVisible = true),
                        )
                    }
                } else {
                    title?.takeIf { it.isNotBlank() }?.let {
                        Text(
                            modifier = Modifier.accorTestTag(
                                type = AccorTestTag.Type.TopBar,
                                component = "topAppBarTitle",
                            ),
                            text = title,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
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

object AccorMediumTopAppBarDefaults {

    @Composable
    fun transparentTopAppBarColors(
        scrolledContainerColor: Color = AccorColor.NewColors.SurfaceContainerMid,
        navigationIconColor: Color = defaultColor(null),
        scrolledNavigationIconColor: Color = defaultColor(scrolledContainerColor),
        titleColor: Color = defaultColor(null),
        scrolledTitleColor: Color = defaultColor(scrolledContainerColor),
        actionIconColor: Color = defaultColor(null),
        scrolledActionIconColor: Color = defaultColor(scrolledContainerColor),
        statusBarIconsDark: Boolean = false,
        scrolledStatusBarIconsDark: Boolean = scrolledContainerColor.isLight(),
    ): AccorMediumTopAppBarColors = AccorMediumTopAppBarColors(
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
        scrolledContainerColor: Color = AccorColor.NewColors.SurfaceContainerMid,
        navigationIconColor: Color = defaultColor(containerColor),
        scrolledNavigationIconColor: Color = defaultColor(scrolledContainerColor),
        titleColor: Color = defaultColor(containerColor),
        scrolledTitleColor: Color = defaultColor(scrolledContainerColor),
        actionIconColor: Color = defaultColor(containerColor),
        scrolledActionIconColor: Color = defaultColor(scrolledContainerColor),
        statusBarIconsDark: Boolean = containerColor.isLight(),
        scrolledStatusBarIconsDark: Boolean = scrolledContainerColor.isLight(),
    ): AccorMediumTopAppBarColors = AccorMediumTopAppBarColors(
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

    @Composable
    fun exitUntilCollapsedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = spring(stiffness = Spring.StiffnessMediumLow),
        flingAnimationSpec: DecayAnimationSpec<Float>? = rememberSplineBasedDecay(),
    ): TopAppBarScrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        state = state,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
        canScroll = canScroll,
    )

    @Composable
    private fun defaultColor(containerColor: Color?) = if (containerColor == null) {
        AccorColor.getColor(
            light = MaterialTheme.colors.surface,
            dark = MaterialTheme.colors.onSurface,
        )
    } else {
        if (containerColor.isLight()) {
            AccorColor.getColor(
                light = MaterialTheme.colors.onSurface,
                dark = MaterialTheme.colors.surface,
            )
        } else {
            AccorColor.getColor(
                light = MaterialTheme.colors.surface,
                dark = MaterialTheme.colors.onSurface,
            )
        }
    }
}

data class AccorMediumTopAppBarColors(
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
