package com.accor.designsystem.form

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.LayoutRes
import androidx.core.content.ContextCompat
import com.accor.designsystem.R
import com.accor.designsystem.internal.getDrawableFromAttrRes
import com.accor.designsystem.safeClick.setOnSafeClickListener

class ChoiceListTextFieldView
@JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    @LayoutRes
    private val layoutRes: Int = R.layout.view_choice_list_textfield,
) : TextFieldView(context, attrs, defStyleAttr, layoutRes) {

    override fun initField() {
        text?.let { this.setText(it) }

        getDrawableFromAttrRes(
            android.R.attr.selectableItemBackground
        )?.let {
            editText?.foreground = it
        }

        setCustomAccessory(R.drawable.ic_arrow_right)

        editText?.keyListener = null
        isEnabled = textfieldEnabled
    }

    override fun setEnabled(enabled: Boolean) {
        super.setEnabled(enabled)
        editText?.isEnabled = enabled
    }

    fun onClick(clickAction: () -> Unit) {
        editText?.setOnSafeClickListener { clickAction() }
    }

    fun setCustomAccessory(
        @DrawableRes
        iconRes: Int,
        @ColorRes
        colorRes: Int = R.color.selector_textfield_icon,
    ) {
        endIconMode = END_ICON_CUSTOM
        endIconDrawable = ContextCompat.getDrawable(context, iconRes)
        setEndIconTintList(ColorStateList.valueOf(ContextCompat.getColor(context, colorRes)))
    }

    fun hideAccessory() {
        endIconDrawable = null
    }
}
