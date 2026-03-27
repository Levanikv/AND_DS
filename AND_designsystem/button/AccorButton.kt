package com.accor.designsystem.button

import android.content.Context
import android.util.AttributeSet
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.AbstractComposeView
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorTheme

abstract class AccorButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : AbstractComposeView(context, attrs, defStyle) {

    var text: String = ""
        set(value) {
            field = value
            disposeComposition()
        }
    var icon: ImageVector? = null
        set(value) {
            field = value
            disposeComposition()
        }

    init {
        attrs?.let {
            val styledAttrs = context.theme.obtainStyledAttributes(it, R.styleable.AccorButton, 0, 0)
            try {
                text = styledAttrs.getString(R.styleable.AccorButton_android_text) ?: ""
                isEnabled = styledAttrs.getBoolean(R.styleable.AccorButton_android_enabled, true)
            } finally {
                styledAttrs.recycle()
            }
        }
    }

    override fun setEnabled(enabled: Boolean) {
        super.setEnabled(enabled)
        disposeComposition()
    }

    @Composable
    final override fun Content() {
        AccorTheme { AccorContent() }
    }

    @Composable
    protected abstract fun AccorContent()
}
