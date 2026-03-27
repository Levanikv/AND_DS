package com.accor.designsystem.button

import android.content.Context
import android.util.AttributeSet
import androidx.compose.runtime.Composable
import com.accor.designsystem.R
import com.accor.designsystem.compose.button.AccorButtonTertiary

class AccorButtonTertiary @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : AccorButton(context, attrs, defStyle) {

    var isLoading: Boolean = false
        set(value) {
            field = value
            disposeComposition()
        }

    init {
        attrs?.let {
            val styledAttrs = context.theme.obtainStyledAttributes(it, R.styleable.AccorButton, 0, 0)
            try {
                isLoading = styledAttrs.getBoolean(R.styleable.AccorButton_isLoading, false)
            } finally {
                styledAttrs.recycle()
            }
        }
    }

    @Composable
    override fun AccorContent() {
        AccorButtonTertiary(
            text = text,
            isEnabled = isEnabled,
            isLoading = isLoading,
            icon = icon,
            testTagComponent = "button",
            onClick = ::callOnClick,
        )
    }
}
