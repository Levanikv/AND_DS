package com.accor.designsystem.inputNumber.internal

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageButton
import androidx.core.content.ContextCompat
import com.accor.designsystem.R

internal class InputNumberButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : AppCompatImageButton(context, attrs) {

    fun setInactive() {
        background = ContextCompat.getDrawable(
            context,
            R.drawable.selector_input_number_inactive
        )
        imageTintList =
            ColorStateList.valueOf(
                ContextCompat.getColor(
                    context,
                    R.color.StrokeDefault
                )
            )
    }

    fun setActive() {
        background = ContextCompat.getDrawable(
            context,
            R.drawable.selector_input_number_active
        )
        imageTintList =
            ColorStateList.valueOf(
                ContextCompat.getColor(
                    context,
                    R.color.Accent
                )
            )
    }
}
