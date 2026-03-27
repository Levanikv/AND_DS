package com.accor.designsystem.compose.navhost

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDeepLink
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import com.accor.designsystem.compose.navhost.route.AccorNavGraphRoute
import com.accor.designsystem.compose.navhost.transition.AccorNavigationBottomUpTransitions
import com.accor.designsystem.compose.navhost.transition.AccorNavigationSlideInOutTransitions
import com.accor.designsystem.compose.utils.LocalAnimatedVisibilityScope
import kotlin.reflect.KType

@Deprecated("Please use TypeSafe signature")
fun NavGraphBuilder.accorNavGraphComposable(
    route: String,
    transitionMode: AccorNavGraphComposableTransitionMode = AccorNavGraphComposableTransitionMode.None,
    arguments: List<NamedNavArgument> = emptyList(),
    deepLinks: List<NavDeepLink> = emptyList(),
    content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit,
) {
    composable(
        route = route,
        arguments = arguments,
        deepLinks = deepLinks,
        enterTransition = transitionMode.enterTransition,
        exitTransition = transitionMode.exitTransition,
        popEnterTransition = transitionMode.popEnterTransition,
        popExitTransition = transitionMode.popExitTransition,
    ) {
        CompositionLocalProvider(LocalAnimatedVisibilityScope provides this) {
            this.content(it)
        }
    }
}

inline fun <reified Route : AccorNavGraphRoute> NavGraphBuilder.accorNavGraphComposable(
    transitionMode: AccorNavGraphComposableTransitionMode = AccorNavGraphComposableTransitionMode.None,
    deepLinks: List<NavDeepLink> = emptyList(),
    typeMap: Map<KType, @JvmSuppressWildcards NavType<*>> = emptyMap(),
    crossinline content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit,
) {
    composable<Route>(
        deepLinks = deepLinks,
        typeMap = typeMap,
        enterTransition = transitionMode.enterTransition,
        exitTransition = transitionMode.exitTransition,
        popEnterTransition = transitionMode.popEnterTransition,
        popExitTransition = transitionMode.popExitTransition,
    ) {
        CompositionLocalProvider(LocalAnimatedVisibilityScope provides this) {
            this.content(it)
        }
    }
}

sealed class AccorNavGraphComposableTransitionMode(
    open val enterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? =
        null,
    open val exitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? =
        null,
    open val popEnterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? =
        enterTransition,
    open val popExitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? =
        exitTransition,
) {

    data object None : AccorNavGraphComposableTransitionMode()

    data object DownUp : AccorNavGraphComposableTransitionMode(
        enterTransition = AccorNavigationBottomUpTransitions.enter(),
        exitTransition = AccorNavigationBottomUpTransitions.exit(),
        popEnterTransition = AccorNavigationBottomUpTransitions.popEnter(),
        popExitTransition = AccorNavigationBottomUpTransitions.popExit(),
    )

    data object EndStart : AccorNavGraphComposableTransitionMode(
        enterTransition = AccorNavigationSlideInOutTransitions.enter(),
        exitTransition = AccorNavigationSlideInOutTransitions.exit(),
        popEnterTransition = AccorNavigationSlideInOutTransitions.popEnter(),
        popExitTransition = AccorNavigationSlideInOutTransitions.popExit(),
    )

    data class Custom(
        override val enterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? =
            null,
        override val exitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? =
            null,
        override val popEnterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? =
            enterTransition,
        override val popExitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? =
            exitTransition,
    ) : AccorNavGraphComposableTransitionMode(
        enterTransition = enterTransition,
        exitTransition = exitTransition,
        popEnterTransition = popEnterTransition,
        popExitTransition = popExitTransition,
    )
}
