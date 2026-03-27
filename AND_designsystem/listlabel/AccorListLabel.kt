package com.accor.designsystem.listlabel

import android.content.Context
import android.util.AttributeSet
import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.AbstractComposeView
import androidx.compose.ui.res.painterResource
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.listlabel.AccorListLabel
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryIcon
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryImage
import com.accor.designsystem.compose.listlabel.AccorListLabelPrimaryIconTint
import com.accor.designsystem.compose.listlabel.AccorListLabelSecondaryIconColor
import com.accor.designsystem.compose.text.AccorTextValue

open class AccorListLabel @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0,
) : AbstractComposeView(context, attrs, defStyle) {

    var testTag: String = ""
        set(value) {
            field = value
            disposeComposition()
        }
    var primaryText: String = ""
        set(value) {
            field = value
            disposeComposition()
        }
    var primaryIcon: ImageVector? = null
        set(value) {
            field = value
            disposeComposition()
        }
    var primaryIconColor: AccorListLabelPrimaryIconTint = AccorListLabelPrimaryIconTint.DEFAULT
        set(value) {
            field = value
            disposeComposition()
        }

    @DrawableRes
    var primaryImageResId: Int? = null
        set(value) {
            field = value
            disposeComposition()
        }
    var secondaryText: String? = null
        set(value) {
            field = value
            disposeComposition()
        }
    var secondaryIcon: ImageVector? = null
        set(value) {
            field = value
            disposeComposition()
        }
    var secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW
        set(value) {
            field = value
            disposeComposition()
        }
    var tertiaryText: String? = null
        set(value) {
            field = value
            disposeComposition()
        }

    init {
        attrs?.let {
            val styledAttrs = context.theme.obtainStyledAttributes(it, R.styleable.AccorListLabel, 0, 0)
            try {
                testTag = styledAttrs.getString(R.styleable.AccorListLabel_all_testTag) ?: ""
                primaryText = styledAttrs.getString(R.styleable.AccorListLabel_all_primaryText) ?: ""
                primaryImageResId = styledAttrs.getResourceId(R.styleable.AccorListLabel_all_primaryImage, 0)
                    .takeIf { resId -> resId != 0 }
                secondaryText = styledAttrs.getString(R.styleable.AccorListLabel_all_secondaryText)
                tertiaryText = styledAttrs.getString(R.styleable.AccorListLabel_all_tertiaryText)
                isEnabled = styledAttrs.getBoolean(R.styleable.AccorListLabel_android_enabled, true)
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
    protected open fun AccorContent() {
        val image = primaryIcon?.let {
            AccorListLabelPrimaryIcon(icon = it, tint = primaryIconColor)
        } ?: run {
            primaryImageResId?.let { AccorListLabelPrimaryImage(image = painterResource(it)) }
        }

        AccorListLabel(
            primaryText = AccorTextValue.String(primaryText),
            primaryImage = image,
            secondaryText = secondaryText?.let { AccorTextValue.String(it) },
            secondaryIcon = secondaryIcon,
            secondaryIconColor = secondaryIconColor,
            tertiaryText = tertiaryText?.let { AccorTextValue.String(it) },
            isEnabled = isEnabled,
            testTagComponent = testTag.takeIf { testTag -> testTag.isNotBlank() } ?: "listLabel",
            onClick = if (hasOnClickListeners()) {
                { callOnClick() }
            } else {
                null
            },
        )
    }
}
