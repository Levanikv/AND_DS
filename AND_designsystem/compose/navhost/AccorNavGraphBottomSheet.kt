package com.accor.designsystem.compose.navhost

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material.navigation.BottomSheetNavigator
import androidx.compose.material.navigation.bottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDeepLink
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.get
import com.accor.designsystem.compose.navhost.route.AccorNavGraphRoute
import com.accor.designsystem.compose.utils.LocalAccorBottomSheetState
import kotlin.reflect.KType

@Deprecated("Please use TypeSafe signature")
fun NavGraphBuilder.accorNavGraphBottomSheet(
    route: String,
    arguments: List<NamedNavArgument> = emptyList(),
    deepLinks: List<NavDeepLink> = emptyList(),
    content: @Composable ColumnScope.(NavBackStackEntry) -> Unit,
) {
    bottomSheet(
        route = route,
        arguments = arguments,
        deepLinks = deepLinks,
    ) { entry ->
        // Workaround: BottomSheetNavigator.sheetContent NPE during Predictive Back (Android 13+).
        // Our BackHandler has higher priority (registered after the lib's handler) and safely pops
        // the back stack before the library's buggy lambda fires. See: BottomSheetNavigator.kt:166.
        val navigator = provider[BottomSheetNavigator::class]
        BackHandler { navigator.popBackStack(entry, false) }
        CompositionLocalProvider(
            LocalAccorBottomSheetState provides navigator.navigatorSheetState,
        ) {
            content(entry)
        }
    }
}

inline fun <reified Route : AccorNavGraphRoute> NavGraphBuilder.accorNavGraphBottomSheet(
    deepLinks: List<NavDeepLink> = emptyList(),
    typeMap: Map<KType, @JvmSuppressWildcards NavType<*>> = emptyMap(),
    crossinline content: @Composable ColumnScope.(NavBackStackEntry) -> Unit,
) {
    bottomSheet<Route>(
        typeMap = typeMap,
        deepLinks = deepLinks,
    ) { entry ->
        // Workaround: BottomSheetNavigator.sheetContent NPE during Predictive Back (Android 13+).
        // Our BackHandler has higher priority (registered after the lib's handler) and safely pops
        // the back stack before the library's buggy lambda fires. See: BottomSheetNavigator.kt:166.
        val navigator = provider[BottomSheetNavigator::class]
        BackHandler { navigator.popBackStack(entry, false) }
        CompositionLocalProvider(
            LocalAccorBottomSheetState provides navigator.navigatorSheetState,
        ) {
            content(entry)
        }
    }
}
