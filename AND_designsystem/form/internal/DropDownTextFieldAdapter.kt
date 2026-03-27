package com.accor.designsystem.form.internal

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.LayoutRes
import androidx.core.content.ContextCompat
import com.accor.designsystem.R
import com.accor.designsystem.internal.tint
import java.io.Serializable

internal class DropDownTextFieldAdapter(
    context: Context,
    val data: List<DropdownItem>,
    @LayoutRes
    private val layoutRes: Int = R.layout.item_dropdown_menu,
) : ArrayAdapter<DropdownItem>(context, layoutRes, data) {

    private var hasAtLeastOneIcon = false

    init {
        hasAtLeastOneIcon = data.any { it.iconRes != null }
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createViewFromResource(position, convertView, parent)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup?): View {
        return createViewFromResource(position, convertView, parent)
    }

    private fun createViewFromResource(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: TextView = convertView as TextView? ?: LayoutInflater.from(context).inflate(
            layoutRes,
            parent,
            false
        ) as TextView
        view.text = data[position].value
        setIcon(data[position], view)
        return view
    }

    private fun setIcon(item: DropdownItem, textView: TextView) {
        if (item.iconRes != null) {
            val iconDrawable = ContextCompat.getDrawable(context, item.iconRes)
            iconDrawable?.let {
                scaleIcon(it, context)
                if (item.useDrawableTinting == true) {
                    tintItemIcon(item, iconDrawable)
                }
                textView.setCompoundDrawables(iconDrawable, null, null, null)
            }
        } else {
            if (hasAtLeastOneIcon) {
                val blankIconDrawable = ContextCompat.getDrawable(context, R.drawable.blank_drawable)
                blankIconDrawable?.let {
                    scaleIcon(it, context)
                    textView.setCompoundDrawables(it, null, null, null)
                }
            }
        }
    }

    private fun tintItemIcon(item: DropdownItem, iconDrawable: Drawable) {
        item.iconColorRes?.let {
            iconDrawable.tint(ContextCompat.getColor(context, item.iconColorRes))
        }
    }

    private fun scaleIcon(drawable: Drawable, context: Context) {
        val height = drawable.intrinsicHeight
        val width = drawable.intrinsicWidth
        val scaleFactor = (height / width).toFloat()
        val desiredDrawableSize = context.resources.getDimension(R.dimen.icon_size_big).toInt()
        var desiredWidth = desiredDrawableSize
        var desiredHeight = desiredDrawableSize

        if (desiredDrawableSize > 0) {
            // save scale factor of image : width here
            if (desiredWidth > desiredDrawableSize) {
                desiredWidth = desiredDrawableSize
                desiredHeight = (desiredWidth * scaleFactor).toInt()
            }
            // save scale factor of image : height here
            if (desiredHeight > desiredDrawableSize) {
                desiredHeight = desiredDrawableSize
                desiredWidth = (desiredHeight * scaleFactor).toInt()
            }
        }
        drawable.setBounds(
            0,
            0,
            Math.round(desiredWidth.toDouble()).toInt(),
            Math.round(desiredHeight.toDouble()).toInt()
        )
    }
}

data class DropdownItem(
    val code: String,
    val value: String,
    @DrawableRes
    val iconRes: Int? = null,
    @ColorRes
    val iconColorRes: Int? = R.color.IconBrand,
    val useDrawableTinting: Boolean? = true,
) : Serializable {

    override fun toString(): String = value
}
