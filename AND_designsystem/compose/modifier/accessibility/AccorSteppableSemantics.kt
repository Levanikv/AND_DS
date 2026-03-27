package com.accor.designsystem.compose.modifier.accessibility

import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.core.compose.utils.LocalIsTalkBackEnabled
import com.accor.translations.R

/**
 * To use with [AccorStepper]
 */
@Suppress("LongParameterList", "ForbiddenMergeDescendants")
fun Modifier.accorSteppableSemantics(
    value: Int,
    valueRange: ClosedRange<Int>,
    stepBy: Int = 1,
    // progressionContentDescription have to include the current value and the max value
    progressionContentDescription: String? = null,
    increaseActionContentDescription: String? = null,
    decreaseActionContentDescription: String? = null,
    onValueChange: (value: Int) -> Unit,
    additionalCustomActions: List<CustomAccessibilityAction> = emptyList(),
): Modifier =
    composed {
        this.onlyIf(LocalIsTalkBackEnabled.current) {
            val progressionOrDefault = progressionContentDescription ?: stringResource(
                R.string.common_stepper_accessibility,
                value,
                valueRange.endInclusive
            )
            val increaseActionOrDefault = increaseActionContentDescription ?: stringResource(
                R.string.room_option_add_sementics,
                stepBy
            )
            val decreaseActionOrDefault = decreaseActionContentDescription ?: stringResource(
                R.string.room_option_remove_sementics,
                stepBy
            )
            clickable(
                onClickLabel = increaseActionOrDefault,
                onClick = {
                    val newValue = value + stepBy
                    if (newValue <= valueRange.endInclusive) {
                        onValueChange(newValue)
                    }
                }
            ).semantics(mergeDescendants = true) {
                stateDescription = progressionOrDefault
                this.customActions = buildList {
                    add(
                        CustomAccessibilityAction(
                            decreaseActionOrDefault,
                            action = {
                                val newValue = value - stepBy
                                if (newValue >= valueRange.start) {
                                    onValueChange(newValue)
                                }
                                true
                            },
                        ),
                    )
                    addAll(
                        additionalCustomActions,
                    )
                }
            }
        }
    }
