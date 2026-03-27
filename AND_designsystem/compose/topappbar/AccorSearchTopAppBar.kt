package com.accor.designsystem.compose.topappbar

import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material.ContentAlpha
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.TopAppBarState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.flipHorizontallyIfRtl
import com.accor.designsystem.compose.utils.isLight
import com.accor.designsystem.utils.enableEdgeToEdge
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

@Suppress("CyclomaticComplexMethod")
@Composable
fun AccorSearchTopAppBar(
    modifier: Modifier = Modifier,
    title: String?,
    search: TextFieldState,
    searchPlaceholder: String? = null,
    onSearchChanged: (value: String) -> Unit,
    isSearchMode: Boolean,
    onSearchModeChanged: (isSearchMode: Boolean) -> Unit,
    navigationIconMode: AccorTopAppBarNavigationIconMode,
    actions: ImmutableList<TopAppBarAction> = persistentListOf(),
    actionsInSearchMode: ImmutableList<TopAppBarAction> = actions,
    colors: AccorSearchTopAppBarColors = AccorSearchTopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior,
    shouldProvideWindowInsets: Boolean = WindowInsets.statusBars.getTop(LocalDensity.current) > 0,
) {
    androidx.compose.material3.MaterialTheme(
        typography = androidx.compose.material3.MaterialTheme.typography.copy(
            titleLarge = AccorTypography.title2,
        ),
    ) {
        val context = LocalContext.current
        val keyboardController = LocalSoftwareKeyboardController.current
        val fraction = if (scrollBehavior.state.overlappedFraction > SCROLL_THRESHOLD_FRACTION) 1F else 0F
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
        val searchColor by animateColorAsState(
            targetValue = lerp(colors.searchColor, colors.scrolledSearchColor, fraction),
            label = "SearchColor",
        )
        val searchPlaceholderColor by animateColorAsState(
            targetValue = lerp(colors.searchPlaceholderColor, colors.scrolledSearchPlaceholderColor, fraction),
            label = "SearchPlaceholderColor",
        )
        val placeholderAlpha = if (search.text.isEmpty()) ContentAlpha.medium else 0F
        val searchAction = TopAppBarAction(
            icon = Icons.Filled.Search,
            contentDescription = stringResource(android.R.string.search_go),
            onClick = { onSearchModeChanged(true) },
            testTagComponent = "topAppBarSearchAction",
        )
        var isSearchTextFieldFocused by rememberSaveable { mutableStateOf(false) }

        LaunchedEffect(fraction == 0F, colors.statusBarIconsDark, colors.scrolledStatusBarIconsDark) {
            context.enableEdgeToEdge(
                darkStatusBar = if (fraction == 0F) !colors.statusBarIconsDark else !colors.scrolledStatusBarIconsDark,
            )
        }

        LaunchedEffect(search) {
            snapshotFlow { search.text.toString() }.collect { onSearchChanged(it) }
        }

        BackHandler(enabled = isSearchMode) {
            onSearchModeChanged(false)
            isSearchTextFieldFocused = false
            keyboardController?.hide()
        }

        TopAppBar(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.TopBar, component = "topAppBar"),
            title = {
                if (isSearchMode) {
                    val focusRequester = remember { FocusRequester() }

                    BasicTextField(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .accorTestTag(type = AccorTestTag.Type.Input, component = "topAppBarSearch")
                            .focusRequester(focusRequester)
                            .onGloballyPositioned {
                                if (!isSearchTextFieldFocused) {
                                    isSearchTextFieldFocused = true
                                    focusRequester.requestFocus()
                                }
                            },
                        state = search,
                        lineLimits = TextFieldLineLimits.SingleLine,
                        textStyle = MaterialTheme.typography.body1.copy(searchColor),
                        cursorBrush = SolidColor(AccorColor.NewColors.Link),
                        decorator = { innerTextField ->
                            Row(
                                modifier = Modifier.accorFillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(modifier = Modifier.weight(1F), contentAlignment = Alignment.CenterStart) {
                                    if (!searchPlaceholder.isNullOrBlank()) {
                                        AccorText(
                                            modifier = Modifier.graphicsLayer { alpha = placeholderAlpha },
                                            text = AccorTextValue.String(searchPlaceholder),
                                            style = AccorTextStyle.Custom(
                                                AccorTypography.subtitle.copy(color = searchPlaceholderColor),
                                            ),
                                            testTagComponent = "searchPlaceholder",
                                        )
                                    }
                                    innerTextField()
                                }
                                IconButton(
                                    modifier = Modifier.graphicsLayer {
                                        alpha = if (search.text.isNotEmpty()) 1F else 0F
                                    },
                                    onClick = { search.clearText() },
                                ) {
                                    Icon(
                                        modifier = Modifier
                                            .flipHorizontallyIfRtl(),
                                        imageVector = Icons.Filled.Cancel,
                                        contentDescription = null,
                                    )
                                }
                            }
                        },
                        onKeyboardAction = { keyboardController?.hide() },
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    )
                } else if (!title.isNullOrBlank()) {
                    Text(
                        modifier = Modifier.accorTestTag(type = AccorTestTag.Type.TopBar, component = "topAppBarTitle"),
                        text = title,
                    )
                }
            },
            navigationIcon = { AccorTopAppBarNavigationIcon(navigationIconMode = navigationIconMode) },
            actions = {
                if (isSearchMode) {
                    AccorTopAppBarActions(
                        actions = actionsInSearchMode,
                        actionBackgroundColor = if (fraction > 0F) colors.scrolledContainerColor
                        else colors.actionIconColor,
                    )
                } else {
                    AccorTopAppBarActions(
                        actions = actions.toMutableList().apply { add(0, searchAction) }.toImmutableList(),
                        actionBackgroundColor = if (fraction > 0F) colors.scrolledContainerColor
                        else colors.actionIconColor,
                    )
                }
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

@Suppress("CyclomaticComplexMethod")
@Deprecated("Use signature with TextFieldState")
@Composable
fun AccorSearchTopAppBar(
    modifier: Modifier = Modifier,
    title: String?,
    search: TextFieldValue,
    searchPlaceholder: String? = null,
    onSearchChanged: (value: TextFieldValue) -> Unit,
    isSearchMode: Boolean,
    onSearchModeChanged: (isSearchMode: Boolean) -> Unit,
    navigationIconMode: AccorTopAppBarNavigationIconMode,
    actions: ImmutableList<TopAppBarAction> = persistentListOf(),
    actionsInSearchMode: ImmutableList<TopAppBarAction> = actions,
    colors: AccorSearchTopAppBarColors = AccorSearchTopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior,
    shouldProvideWindowInsets: Boolean = WindowInsets.statusBars.getTop(LocalDensity.current) > 0,
) {
    androidx.compose.material3.MaterialTheme(
        typography = androidx.compose.material3.MaterialTheme.typography.copy(
            titleLarge = AccorTypography.title2,
        ),
    ) {
        val context = LocalContext.current
        val keyboardController = LocalSoftwareKeyboardController.current
        val onBackPressedDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
        val fraction = if (scrollBehavior.state.overlappedFraction > SCROLL_THRESHOLD_FRACTION) 1F else 0F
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
        val searchColor by animateColorAsState(
            targetValue = lerp(colors.searchColor, colors.scrolledSearchColor, fraction),
            label = "SearchColor",
        )
        val searchPlaceholderColor by animateColorAsState(
            targetValue = lerp(colors.searchPlaceholderColor, colors.scrolledSearchPlaceholderColor, fraction),
            label = "SearchPlaceholderColor",
        )
        val placeholderAlpha = if (search.text.isEmpty()) ContentAlpha.medium else 0F
        val searchAction = TopAppBarAction(
            icon = Icons.Filled.Search,
            contentDescription = stringResource(android.R.string.search_go),
            onClick = { onSearchModeChanged(true) },
            testTagComponent = "topAppBarSearchAction",
        )
        var isSearchTextFieldFocused by rememberSaveable { mutableStateOf(false) }

        LaunchedEffect(fraction == 0F, colors.statusBarIconsDark, colors.scrolledStatusBarIconsDark) {
            context.enableEdgeToEdge(
                darkStatusBar = if (fraction == 0F) !colors.statusBarIconsDark else !colors.scrolledStatusBarIconsDark,
            )
        }

        BackHandler(enabled = isSearchMode) {
            onSearchModeChanged(false)
            isSearchTextFieldFocused = false
            keyboardController?.hide()
        }

        TopAppBar(
            modifier = modifier.accorTestTag(type = AccorTestTag.Type.TopBar, component = "topAppBar"),
            title = {
                if (isSearchMode) {
                    val focusRequester = remember { FocusRequester() }

                    BasicTextField(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .accorTestTag(type = AccorTestTag.Type.Input, component = "topAppBarSearch")
                            .focusRequester(focusRequester)
                            .onGloballyPositioned {
                                if (!isSearchTextFieldFocused) {
                                    isSearchTextFieldFocused = true
                                    focusRequester.requestFocus()
                                }
                            },
                        value = search,
                        onValueChange = onSearchChanged,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.body1.copy(searchColor),
                        cursorBrush = SolidColor(AccorColor.NewColors.Link),
                        decorationBox = @Composable { coreTextField ->
                            Row(
                                modifier = Modifier.accorFillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(modifier = Modifier.weight(1F), contentAlignment = Alignment.CenterStart) {
                                    if (!searchPlaceholder.isNullOrBlank()) {
                                        AccorText(
                                            modifier = Modifier.graphicsLayer { alpha = placeholderAlpha },
                                            text = AccorTextValue.String(searchPlaceholder),
                                            style = AccorTextStyle.Custom(
                                                AccorTypography.subtitle.copy(color = searchPlaceholderColor),
                                            ),
                                            testTagComponent = "searchPlaceholder",
                                        )
                                    }
                                    coreTextField()
                                }
                                IconButton(
                                    modifier = Modifier.graphicsLayer {
                                        alpha = if (search.text.isNotEmpty()) 1F else 0F
                                    },
                                    onClick = { onSearchChanged(TextFieldValue("")) },
                                ) {
                                    Icon(
                                        modifier = Modifier
                                            .flipHorizontallyIfRtl(),
                                        imageVector = Icons.Filled.Cancel,
                                        contentDescription = null,
                                    )
                                }
                            }
                        },
                        keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    )
                } else if (!title.isNullOrBlank()) {
                    Text(
                        modifier = Modifier.accorTestTag(type = AccorTestTag.Type.TopBar, component = "topAppBarTitle"),
                        text = title,
                    )
                }
            },
            navigationIcon = { AccorTopAppBarNavigationIcon(navigationIconMode = navigationIconMode) },
            actions = {
                if (isSearchMode) {
                    AccorTopAppBarActions(
                        actions = actionsInSearchMode,
                        actionBackgroundColor = if (fraction > 0F) colors.scrolledContainerColor
                        else colors.actionIconColor,
                    )
                } else {
                    AccorTopAppBarActions(
                        actions = actions.toMutableList().apply { add(0, searchAction) }.toImmutableList(),
                        actionBackgroundColor = if (fraction > 0F) colors.scrolledContainerColor
                        else colors.actionIconColor,
                    )
                }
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

object AccorSearchTopAppBarDefaults {

    @Composable
    fun transparentTopAppBarColors(
        scrolledContainerColor: Color = SurfaceContainerMid,
        navigationIconColor: Color = defaultColor(null),
        scrolledNavigationIconColor: Color = defaultColor(scrolledContainerColor),
        titleColor: Color = defaultColor(null),
        scrolledTitleColor: Color = defaultColor(scrolledContainerColor),
        actionIconColor: Color = defaultColor(null),
        scrolledActionIconColor: Color = defaultColor(scrolledContainerColor),
        searchColor: Color = defaultColor(null),
        scrolledSearchColor: Color = defaultColor(scrolledContainerColor),
        searchPlaceholderColor: Color = defaultColor(null),
        scrolledSearchPlaceholderColor: Color = defaultColor(scrolledContainerColor),
        statusBarIconsDark: Boolean = false,
        scrolledStatusBarIconsDark: Boolean = scrolledContainerColor.isLight(),
    ): AccorSearchTopAppBarColors = AccorSearchTopAppBarColors(
        containerColor = scrolledContainerColor.copy(alpha = 0F),
        scrolledContainerColor = scrolledContainerColor,
        navigationIconColor = navigationIconColor,
        scrolledNavigationIconColor = scrolledNavigationIconColor,
        titleColor = titleColor,
        scrolledTitleColor = scrolledTitleColor,
        actionIconColor = actionIconColor,
        scrolledActionIconColor = scrolledActionIconColor,
        searchColor = searchColor,
        scrolledSearchColor = scrolledSearchColor,
        searchPlaceholderColor = searchPlaceholderColor,
        scrolledSearchPlaceholderColor = scrolledSearchPlaceholderColor,
        statusBarIconsDark = statusBarIconsDark,
        scrolledStatusBarIconsDark = scrolledStatusBarIconsDark,
    )

    @Composable
    fun topAppBarColors(
        containerColor: Color = MaterialTheme.colors.background,
        scrolledContainerColor: Color = SurfaceContainerMid,
        navigationIconColor: Color = defaultColor(containerColor),
        scrolledNavigationIconColor: Color = defaultColor(scrolledContainerColor),
        titleColor: Color = defaultColor(containerColor),
        scrolledTitleColor: Color = defaultColor(scrolledContainerColor),
        actionIconColor: Color = defaultColor(containerColor),
        scrolledActionIconColor: Color = defaultColor(scrolledContainerColor),
        searchColor: Color = defaultColor(containerColor),
        scrolledSearchColor: Color = defaultColor(scrolledContainerColor),
        searchPlaceholderColor: Color = defaultColor(containerColor),
        scrolledSearchPlaceholderColor: Color = defaultColor(scrolledContainerColor),
        statusBarIconsDark: Boolean = containerColor.isLight(),
        scrolledStatusBarIconsDark: Boolean = scrolledContainerColor.isLight(),
    ): AccorSearchTopAppBarColors = AccorSearchTopAppBarColors(
        containerColor = containerColor,
        scrolledContainerColor = scrolledContainerColor,
        navigationIconColor = navigationIconColor,
        scrolledNavigationIconColor = scrolledNavigationIconColor,
        titleColor = titleColor,
        scrolledTitleColor = scrolledTitleColor,
        actionIconColor = actionIconColor,
        scrolledActionIconColor = scrolledActionIconColor,
        searchColor = searchColor,
        scrolledSearchColor = scrolledSearchColor,
        searchPlaceholderColor = searchPlaceholderColor,
        scrolledSearchPlaceholderColor = scrolledSearchPlaceholderColor,
        statusBarIconsDark = statusBarIconsDark,
        scrolledStatusBarIconsDark = scrolledStatusBarIconsDark,
    )

    @Composable
    fun pinnedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
    ): TopAppBarScrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(
        state = state,
        canScroll = canScroll,
    )

    @Composable
    fun enterAlwaysScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = spring(stiffness = Spring.StiffnessMediumLow),
        flingAnimationSpec: DecayAnimationSpec<Float>? = rememberSplineBasedDecay(),
    ): TopAppBarScrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )

    @Composable
    fun exitUntilCollapsedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = spring(stiffness = Spring.StiffnessMediumLow),
        flingAnimationSpec: DecayAnimationSpec<Float>? = rememberSplineBasedDecay(),
    ): TopAppBarScrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )

    @Composable
    private fun defaultColor(containerColor: Color?) = if (containerColor == null) {
        getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
    } else {
        if (containerColor.isLight()) {
            getColor(light = MaterialTheme.colors.onSurface, dark = MaterialTheme.colors.surface)
        } else {
            getColor(light = MaterialTheme.colors.surface, dark = MaterialTheme.colors.onSurface)
        }
    }
}

data class AccorSearchTopAppBarColors(
    val containerColor: Color,
    val scrolledContainerColor: Color,
    val navigationIconColor: Color,
    val scrolledNavigationIconColor: Color,
    val titleColor: Color,
    val scrolledTitleColor: Color,
    val actionIconColor: Color,
    val scrolledActionIconColor: Color,
    val searchColor: Color,
    val scrolledSearchColor: Color,
    val searchPlaceholderColor: Color,
    val scrolledSearchPlaceholderColor: Color,
    val statusBarIconsDark: Boolean,
    val scrolledStatusBarIconsDark: Boolean,
)

private const val SCROLL_THRESHOLD_FRACTION = 0.01F
