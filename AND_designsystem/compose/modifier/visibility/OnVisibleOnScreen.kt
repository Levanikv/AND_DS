package com.accor.designsystem.compose.modifier.visibility

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LayoutBoundsHolder
import androidx.compose.ui.layout.onVisibilityChanged
import com.accor.designsystem.compose.utils.LocalAccorViewportBounds
import com.accor.designsystem.compose.utils.onlyIf

@Composable
fun Modifier.onVisibleOnScreen(
    viewportBounds: LayoutBoundsHolder? = LocalAccorViewportBounds.current,
    onVisible: () -> Unit,
): Modifier {
    var hasBeenVisible by remember { mutableStateOf(false) }

    return this.onlyIf(!hasBeenVisible) {
        onVisibilityChanged(
            minFractionVisible = 0.5F,
            viewportBounds = viewportBounds,
        ) { isVisible ->
            if (isVisible) {
                hasBeenVisible = true
                onVisible()
            }
        }
    }
}

/*
Only used when you want to animate something and don't want the animation to start again when coming back.
DO NOT USE THIS FOR TRACKING

Eg:
- Arriving on ScreenA, I start Casino when visible.
- I click on it, I'm arriving on ScreenB.
- I go back on ScreenA, I don't want the Casino animation to start again.
 */
@Composable
fun Modifier.onVisibleOnScreenSaveable(
    viewportBounds: LayoutBoundsHolder? = LocalAccorViewportBounds.current,
    onVisible: () -> Unit,
): Modifier {
    var hasBeenVisible by rememberSaveable { mutableStateOf(false) }

    return this.onlyIf(!hasBeenVisible) {
        onVisibilityChanged(
            minFractionVisible = 0.5F,
            viewportBounds = viewportBounds,
        ) { isVisible ->
            if (isVisible) {
                hasBeenVisible = true
                onVisible()
            }
        }
    }
}
