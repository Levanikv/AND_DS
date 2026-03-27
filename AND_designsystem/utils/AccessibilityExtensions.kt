package com.accor.designsystem.utils

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import com.accor.translations.R

fun Modifier.accessibilityLoading(isLoading: Boolean): Modifier =
    composed {
        val localView = LocalView.current
        val loadingAccessibility = stringResource(R.string.common_loading_accessibility)
        val loadedAccessibility = stringResource(R.string.common_loaded_accessibility)
        if (isLoading) {
            LaunchedEffect(Unit) {
                localView.announceForAccessibility(loadingAccessibility)
            }
            accorHideFromAccessibility()
        } else {
            LaunchedEffect(Unit) {
                localView.announceForAccessibility(loadedAccessibility)
            }
            this
        }
    }
