package com.accor.designsystem.button

import android.content.Context
import android.util.AttributeSet
import androidx.compose.runtime.Composable
import com.accor.designsystem.compose.button.AccorButtonTextLink

class AccorButtonTextLink @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : AccorButton(context, attrs, defStyle) {

    @Composable
    override fun AccorContent() {
        AccorButtonTextLink(
            text = text,
            isEnabled = isEnabled,
            testTagComponent = "button",
            onClick = ::callOnClick,
        )
    }
}
