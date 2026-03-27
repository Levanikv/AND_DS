package com.accor.designsystem.compose.navhost.route

interface AccorNavGraphRoute

interface RouteWithVisibleNavigationBar : AccorNavGraphRoute {

    val routeKey: String
}
