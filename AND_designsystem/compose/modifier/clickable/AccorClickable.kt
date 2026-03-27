package com.accor.designsystem.compose.modifier.clickable

import androidx.compose.foundation.Indication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.semantics.Role
import com.accor.designsystem.compose.utils.OnSafeClick

@Suppress("LongParameterList")
fun Modifier.accorClickable(
    interactionSource: MutableInteractionSource,
    indication: Indication?,
    enabled: Boolean = true,
    onClickLabel: String? = null,
    role: Role? = null,
    onClick: () -> Unit,
) = composed {
    val onSafeClick = remember { OnSafeClick() }

    Modifier.clickable(
        enabled = enabled,
        onClickLabel = onClickLabel,
        onClick = { onSafeClick.onClick(onClick) },
        role = role,
        indication = indication,
        interactionSource = interactionSource,
    )
}

fun Modifier.accorClickable(
    enabled: Boolean = true,
    onClickLabel: String? = null,
    role: Role? = null,
    onClick: () -> Unit,
) = composed {
    val onSafeClick = remember { OnSafeClick() }

    Modifier.clickable(
        enabled = enabled,
        onClickLabel = onClickLabel,
        onClick = { onSafeClick.onClick(onClick) },
        role = role,
    )
}
