package com.accor.designsystem.listlabel

import android.content.Context
import android.util.AttributeSet
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.accor.designsystem.R
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryIcon
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryImage
import com.accor.designsystem.compose.listlabel.AccorListLabelSwitch
import com.accor.designsystem.compose.text.AccorTextValue

class AccorListLabelSwitch @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : AccorListLabel(context, attrs, defStyle) {

    var isChecked: Boolean = false
        set(value) {
            field = value
            disposeComposition()
        }
    var onCheckedChange: (isChecked: Boolean) -> Unit = {}

    init {
        attrs?.let {
            val styledAttrs = context.theme.obtainStyledAttributes(it, R.styleable.AccorListLabel, 0, 0)
            try {
                isChecked = styledAttrs.getBoolean(R.styleable.AccorListLabel_android_checked, false)
            } finally {
                styledAttrs.recycle()
            }
        }
    }

    @Composable
    override fun AccorContent() {
        val image = primaryIcon?.let {
            AccorListLabelPrimaryIcon(icon = it, tint = primaryIconColor)
        } ?: run {
            primaryImageResId?.let { AccorListLabelPrimaryImage(image = painterResource(it)) }
        }
        AccorListLabelSwitch(
            primaryText = AccorTextValue.String(primaryText),
            primaryImage = image,
            secondaryText = secondaryText?.let { AccorTextValue.String(it) },
            secondaryIcon = secondaryIcon,
            secondaryIconColor = secondaryIconColor,
            tertiaryText = tertiaryText?.let { AccorTextValue.String(it) },
            isEnabled = isEnabled,
            testTagComponent = testTag.takeIf { testTag -> testTag.isNotBlank() } ?: "listLabelSwitch",
            isChecked = isChecked,
            onCheckedChange = onCheckedChange,
        )
    }
}
