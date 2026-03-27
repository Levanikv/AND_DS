package com.accor.designsystem.compose.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.accor.designsystem.accessibility.rememberAccorDatePickerState
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.button.AccorButtonTextLink
import com.accor.designsystem.compose.modifier.scroll.accorVerticalScroll
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccorDatePickerDialog(
    modifier: Modifier = Modifier,
    state: DatePickerState,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    val lightColors = lightColorScheme(
        surface = AccorColor.NewColors.SurfaceContainerLow,
        onSurface = AccorColor.NewColors.OnSurfaceMid,
        primary = AccorColor.NewColors.Link,
    )
    val darkColors = darkColorScheme(
        surface = AccorColor.NewColors.SurfaceContainerLow,
        onSurface = AccorColor.NewColors.OnSurfaceMid,
        primary = AccorColor.NewColors.Link,
    )
    MaterialTheme(
        colorScheme = if (androidx.compose.material.MaterialTheme.colors.isLight) {
            lightColors
        } else {
            darkColors
        }
    ) {
        DatePickerDialog(
            modifier = modifier,
            onDismissRequest = onDismiss,
            confirmButton = {
                AccorButtonTextLink(
                    text = stringResource(android.R.string.ok),
                    testTagComponent = "approveCalendar",
                    onClick = onConfirm,
                )
            },
            dismissButton = {
                AccorButtonTextLink(
                    text = stringResource(android.R.string.cancel),
                    testTagComponent = "cancelCalendar",
                    onClick = onDismiss,
                )
            }
        ) {
            DatePicker(
                modifier = Modifier.accorVerticalScroll(rememberScrollState()),
                state = state,
            )
        }
    }
}

@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        val datePickerState = rememberAccorDatePickerState(
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    return utcTimeMillis > System.currentTimeMillis()
                }
            },
            initialSelectedDateMillis = Date().time,
            yearRange = IntRange(2021, 2025),
        )

        Box(
            modifier = Modifier
                .accorFillMaxSize()
                .background(androidx.compose.material.MaterialTheme.colors.background),
        ) {
            AccorDatePickerDialog(
                state = datePickerState,
                onConfirm = {},
                onDismiss = {},
            )
        }
    }
}
