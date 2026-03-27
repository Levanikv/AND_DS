package com.accor.designsystem.compose.navhost

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.Navigator
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.accor.designsystem.compose.navhost.transition.AccorNavigationBottomUpTransitions
import com.accor.designsystem.compose.navhost.transition.AccorNavigationSlideInOutTransitions
import com.accor.designsystem.compose.utils.LocalSharedTransitionScope
import kotlin.reflect.KClass

@Composable
fun rememberAccorNavController(
    vararg navigators: Navigator<out NavDestination>,
): NavHostController = rememberNavController(navigators = navigators)

@Deprecated("Use AccorNavHost with KClass instead")
@Composable
fun AccorNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: String,
    contentAlignment: Alignment = Alignment.Center,
    route: String? = null,
    transitionMode: AccorNavHostTransitionMode = AccorNavHostTransitionMode.Default,
    builder: NavGraphBuilder.() -> Unit,
) {
    SharedTransitionLayout {
        CompositionLocalProvider(LocalSharedTransitionScope provides this) {
            NavHost(
                modifier = modifier,
                navController = navController,
                startDestination = startDestination,
                contentAlignment = contentAlignment,
                route = route,
                enterTransition = transitionMode.enterTransition,
                exitTransition = transitionMode.exitTransition,
                popEnterTransition = transitionMode.popEnterTransition,
                popExitTransition = transitionMode.popExitTransition,
                builder = builder,
            )
        }
    }
}

@Composable
fun AccorNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: KClass<*>,
    contentAlignment: Alignment = Alignment.Center,
    route: KClass<*>? = null,
    transitionMode: AccorNavHostTransitionMode = AccorNavHostTransitionMode.Default,
    builder: NavGraphBuilder.() -> Unit,
) {
    SharedTransitionLayout {
        CompositionLocalProvider(LocalSharedTransitionScope provides this) {
            NavHost(
                modifier = modifier,
                navController = navController,
                startDestination = startDestination,
                contentAlignment = contentAlignment,
                route = route,
                enterTransition = transitionMode.enterTransition,
                exitTransition = transitionMode.exitTransition,
                popEnterTransition = transitionMode.popEnterTransition,
                popExitTransition = transitionMode.popExitTransition,
                builder = builder,
            )
        }
    }
}

sealed class AccorNavHostTransitionMode(
    open val enterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition) =
        { fadeIn(animationSpec = tween(TRANSITION_DURATION_DEFAULT)) },
    open val exitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition) =
        { fadeOut(animationSpec = tween(TRANSITION_DURATION_DEFAULT)) },
    open val popEnterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition) =
        enterTransition,
    open val popExitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition) =
        exitTransition,
) {

    data object Default : AccorNavHostTransitionMode()

    data object None : AccorNavHostTransitionMode(
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None },
    )

    data object DownUp : AccorNavHostTransitionMode(
        enterTransition = AccorNavigationBottomUpTransitions.enter(),
        exitTransition = AccorNavigationBottomUpTransitions.exit(),
        popEnterTransition = AccorNavigationBottomUpTransitions.popEnter(),
        popExitTransition = AccorNavigationBottomUpTransitions.popExit(),
    )

    data object EndStart : AccorNavHostTransitionMode(
        enterTransition = AccorNavigationSlideInOutTransitions.enter(),
        exitTransition = AccorNavigationSlideInOutTransitions.exit(),
        popEnterTransition = AccorNavigationSlideInOutTransitions.popEnter(),
        popExitTransition = AccorNavigationSlideInOutTransitions.popExit(),
    )

    data class Custom(
        override val enterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition) =
            { fadeIn(animationSpec = tween(TRANSITION_DURATION_DEFAULT)) },
        override val exitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition) =
            { fadeOut(animationSpec = tween(TRANSITION_DURATION_DEFAULT)) },
        override val popEnterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition) =
            enterTransition,
        override val popExitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition) =
            exitTransition,
    ) : AccorNavHostTransitionMode(
        enterTransition = enterTransition,
        exitTransition = exitTransition,
        popEnterTransition = popEnterTransition,
        popExitTransition = popExitTransition,
    )
}

private const val TRANSITION_DURATION_DEFAULT = 700
