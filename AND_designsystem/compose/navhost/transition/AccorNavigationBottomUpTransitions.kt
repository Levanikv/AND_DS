package com.accor.designsystem.compose.navhost.transition

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NavBackStackEntry

object AccorNavigationBottomUpTransitions : AccorNavigationTransitions {

    override fun enter() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorBottomUpEnterTransition

    override fun exit() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorBottomUpExitTransition

    override fun popEnter() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorBottomUpPopEnterTransition

    override fun popExit() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorBottomUpPopExitTransition
}

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorBottomUpEnterTransition() =
    slideIntoContainer(towards = AnimatedContentTransitionScope.SlideDirection.Up)

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorBottomUpExitTransition() =
    ExitTransition.None

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorBottomUpPopEnterTransition() =
    EnterTransition.None

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorBottomUpPopExitTransition() =
    slideOutOfContainer(towards = AnimatedContentTransitionScope.SlideDirection.Down)
