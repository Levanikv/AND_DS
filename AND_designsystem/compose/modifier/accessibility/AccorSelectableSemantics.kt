package com.accor.designsystem.compose.modifier.accessibility

import androidx.compose.foundation.selection.selectable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.core.compose.utils.LocalIsTalkBackEnabled

@Suppress("ForbiddenMergeDescendants")
fun Modifier.accorSelectableSemantics(
    enabled: Boolean = true,
    selected: Boolean,
    selectableRole: SelectableRole? = null,
    onClick: () -> Unit,
    additionalCustomActions: List<CustomAccessibilityAction> = emptyList(),
): Modifier =
    composed {
        onlyIf(LocalIsTalkBackEnabled.current) {
            selectable(
                enabled = enabled,
                selected = selected,
                role = selectableRole?.role,
                onClick = onClick,
            ).semantics(mergeDescendants = true) {
                this.customActions = additionalCustomActions
            }
        }
    }

enum class SelectableRole(
    internal val role: Role,
) {

    RADIO_BUTTON(Role.RadioButton),
    TAB(Role.Tab),
}
