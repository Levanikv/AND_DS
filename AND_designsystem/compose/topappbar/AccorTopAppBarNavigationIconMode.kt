package com.accor.designsystem.compose.topappbar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.graphics.vector.ImageVector
import com.accor.translations.R

sealed interface AccorTopAppBarNavigationIconMode {

    data object None : AccorTopAppBarNavigationIconMode

    data class Back(
        val onClick: () -> Unit,
    ) : AccorTopAppBarNavigationIconMode {

        val icon: ImageVector = Icons.AutoMirrored.Filled.ArrowBack
        val contentDescription = R.string.abc_action_bar_back_description
        val tooltipLabel = R.string.abc_action_bar_back_description
        val testTagComponent = "topAppBarBack"
    }

    data class Close(
        val onClick: () -> Unit,
    ) : AccorTopAppBarNavigationIconMode {

        val icon: ImageVector = Icons.Filled.Close
        val contentDescription = R.string.abc_action_bar_close_description
        val tooltipLabel = R.string.abc_action_bar_close_description
        val testTagComponent = "topAppBarClose"
    }
}
