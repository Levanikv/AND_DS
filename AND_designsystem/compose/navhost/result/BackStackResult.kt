package com.accor.designsystem.compose.navhost.result

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import kotlinx.coroutines.flow.onEach

// Set result
fun <RESULT> NavController.popBackStack(
    results: Map<String, RESULT> = emptyMap(),
): Boolean = popBackStack().also {
    results.forEach { (key, value) ->
        currentBackStackEntry?.savedStateHandle?.set(key, value)
    }
}

fun <RESULT> NavController.popBackStack(
    route: String,
    inclusive: Boolean,
    saveState: Boolean = false,
    results: Map<String, RESULT> = emptyMap(),
): Boolean = popBackStack(
    route = route,
    inclusive = inclusive,
    saveState = saveState,
).also {
    results.forEach { (key, value) ->
        currentBackStackEntry?.savedStateHandle?.set(key, value)
    }
}

inline fun <reified T : Any, RESULT> NavController.popBackStack(
    inclusive: Boolean,
    saveState: Boolean = false,
    results: Map<String, RESULT> = emptyMap(),
): Boolean = popBackStack<T>(
    inclusive = inclusive,
    saveState = saveState,
).also {
    results.forEach { (key, value) ->
        currentBackStackEntry?.savedStateHandle?.set(key, value)
    }
}

fun <T : Any, RESULT> NavController.popBackStack(
    route: T,
    inclusive: Boolean,
    saveState: Boolean = false,
    results: Map<String, RESULT> = emptyMap(),
): Boolean = popBackStack(
    route = route,
    inclusive = inclusive,
    saveState = saveState,
).also {
    results.forEach { (key, value) ->
        currentBackStackEntry?.savedStateHandle?.set(key, value)
    }
}

// Get result
@Composable
fun <RESULT> NavBackStackEntry.popResult(
    key: String,
): State<RESULT?> = savedStateHandle.getStateFlow<RESULT?>(key, null)
    .onEach { if (it != null) savedStateHandle.remove<RESULT>(key) }
    .collectAsStateWithLifecycle(initialValue = null)
