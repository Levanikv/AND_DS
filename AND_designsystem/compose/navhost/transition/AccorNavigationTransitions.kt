package com.accor.designsystem.compose.navhost.transition

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NavBackStackEntry

interface AccorNavigationTransitions {

    fun enter(): AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition

    fun exit(): AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition

    fun popEnter(): AnimatedContentTransitionScope<NavBackStackEntry>.() -> EnterTransition

    fun popExit(): AnimatedContentTransitionScope<NavBackStackEntry>.() -> ExitTransition
}
