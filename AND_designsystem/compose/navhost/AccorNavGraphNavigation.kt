package com.accor.designsystem.compose.navhost

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDeepLink
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.navigation
import com.accor.designsystem.compose.navhost.route.AccorNavGraphRoute
import com.accor.designsystem.compose.navhost.transition.AccorNavigationBottomUpTransitions
import com.accor.designsystem.compose.navhost.transition.AccorNavigationSlideInOutTransitions
import kotlin.reflect.KClass

@Suppress("LongParameterList")
@Deprecated("Please use TypeSafe signature")
fun NavGraphBuilder.accorNavGraphNavigation(
    startDestination: String,
    route: String,
    transitionMode: AccorNavGraphNavigationTransitionMode = AccorNavGraphNavigationTransitionMode.None,
    arguments: List<NamedNavArgument> = emptyList(),
    deepLinks: List<NavDeepLink> = emptyList(),
    builder: NavGraphBuilder.() -> Unit,
) {
    navigation(
        startDestination = startDestination,
        route = route,
        arguments = arguments,
        deepLinks = deepLinks,
        enterTransition = transitionMode.enterTransition,
        exitTransition = transitionMode.exitTransition,
        popEnterTransition = transitionMode.popEnterTransition,
        popExitTransition = transitionMode.popExitTransition,
        builder = builder,
    )
}

inline fun <reified Route : AccorNavGraphRoute> NavGraphBuilder.accorNavGraphNavigation(
    startDestination: KClass<*>,
    transitionMode: AccorNavGraphNavigationTransitionMode = AccorNavGraphNavigationTransitionMode.None,
    deepLinks: List<NavDeepLink> = emptyList(),
    noinline builder: NavGraphBuilder.() -> Unit,
) {
    navigation<Route>(
        startDestination = startDestination,
        deepLinks = deepLinks,
        enterTransition = transitionMode.enterTransition,
        exitTransition = transitionMode.exitTransition,
        popEnterTransition = transitionMode.popEnterTransition,
        popExitTransition = transitionMode.popExitTransition,
        builder = builder,
    )
}

sealed class AccorNavGraphNavigationTransitionMode(
    open val enterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? =
        null,
    open val exitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? =
        null,
    open val popEnterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition?)? =
        enterTransition,
    open val popExitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition?)? =
        exitTransition,
) {

    data object None : AccorNavGraphNavigationTransitionMode()

    data object DownUp : AccorNavGraphNavigationTransitionMode(
        enterTransition = AccorNavigationBottomUpTransitions.enter(),
        exitTransition = AccorNavigationBottomUpTransitions.exit(),
        popEnterTransition = AccorNavigationBottomUpTransitions.popEnter(),
        popExitTransition = AccorNavigationBottomUpTransitions.popExit(),
    )

    data object EndStart : AccorNavGraphNavigationTransitionMode(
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
    ) : AccorNavGraphNavigationTransitionMode(
        enterTransition = enterTransition,
        exitTransition = exitTransition,
        popEnterTransition = popEnterTransition,
        popExitTransition = popExitTransition,
    )
}
