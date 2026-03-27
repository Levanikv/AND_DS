package com.accor.designsystem.compose.modifier.accessibility

import androidx.compose.foundation.selection.toggleable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.core.compose.utils.LocalIsTalkBackEnabled

@Suppress("ForbiddenMergeDescendants")
fun Modifier.accorToggleableSemantics(
    enabled: Boolean = true,
    value: Boolean,
    toggleableRole: ToggleableRole? = null,
    onValueChange: (Boolean) -> Unit,
    additionalCustomActions: List<CustomAccessibilityAction> = emptyList(),
): Modifier =
    composed {
        onlyIf(LocalIsTalkBackEnabled.current) {
            toggleable(
                value = value,
                enabled = enabled,
                role = toggleableRole?.role,
                onValueChange = onValueChange,
            ).semantics(mergeDescendants = true) {
                this.customActions = additionalCustomActions
            }
        }
    }

enum class ToggleableRole(
    internal val role: Role,
) {

    CHECKBOX(Role.Checkbox),
    SWITCH(Role.Switch),
}
