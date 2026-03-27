@file:Suppress("BadComposeImport")

package com.accor.designsystem.accessibility

import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import com.accor.designsystem.core.compose.utils.LocalIsTalkBackEnabled

@Composable
fun rememberAccorDatePickerState(
    @Suppress("AutoBoxing")
    initialSelectedDateMillis: Long? = null,
    @Suppress("AutoBoxing")
    initialDisplayedMonthMillis: Long? = initialSelectedDateMillis,
    yearRange: IntRange = DatePickerDefaults.YearRange,
    selectableDates: SelectableDates = DatePickerDefaults.AllDates,
): DatePickerState = rememberDatePickerState(
    initialSelectedDateMillis = initialSelectedDateMillis,
    initialDisplayedMonthMillis = initialDisplayedMonthMillis,
    yearRange = yearRange,
    initialDisplayMode = if (LocalIsTalkBackEnabled.current) DisplayMode.Input else DisplayMode.Picker,
    selectableDates = selectableDates,
)
