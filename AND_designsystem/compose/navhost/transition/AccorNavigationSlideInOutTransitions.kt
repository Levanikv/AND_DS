package com.accor.designsystem.compose.navhost.transition

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NavBackStackEntry

object AccorNavigationSlideInOutTransitions : AccorNavigationTransitions {

    override fun enter() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorSlideInOutEnterTransition

    override fun exit() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorSlideInOutExitTransition

    override fun popEnter() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorSlideInOutPopEnterTransition

    override fun popExit() = AnimatedContentTransitionScope<NavBackStackEntry>::innerAccorSlideInOutPopExitTransition
}

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorSlideInOutEnterTransition() =
    slideIntoContainer(towards = AnimatedContentTransitionScope.SlideDirection.Start)

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorSlideInOutExitTransition() =
    ExitTransition.None

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorSlideInOutPopEnterTransition() =
    EnterTransition.None

private fun AnimatedContentTransitionScope<NavBackStackEntry>.innerAccorSlideInOutPopExitTransition() =
    slideOutOfContainer(towards = AnimatedContentTransitionScope.SlideDirection.End)
