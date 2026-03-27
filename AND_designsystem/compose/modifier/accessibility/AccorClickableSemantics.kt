package com.accor.designsystem.compose.modifier.accessibility

import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.core.compose.utils.LocalIsTalkBackEnabled

@Suppress("ForbiddenMergeDescendants")
fun Modifier.accorClickableSemantics(
    enabled: Boolean = true,
    clickableRole: ClickableRole? = null,
    onClickLabel: String? = null,
    onClick: () -> Unit,
    additionalCustomActions: List<CustomAccessibilityAction> = emptyList(),
): Modifier =
    composed {
        onlyIf(LocalIsTalkBackEnabled.current) {
            clickable(
                enabled = enabled,
                role = clickableRole?.role,
                onClickLabel = onClickLabel,
                onClick = onClick,
            ).semantics(mergeDescendants = true) {
                this.customActions = additionalCustomActions
            }
        }
    }

enum class ClickableRole(
    internal val role: Role,
) {

    BUTTON(Role.Button),
    IMAGE(Role.Image),
    DROPDOWN_LIST(Role.DropdownList),
}
