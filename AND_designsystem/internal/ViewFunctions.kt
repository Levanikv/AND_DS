package com.accor.designsystem.internal

import android.graphics.drawable.Drawable
import android.view.View
import androidx.core.graphics.drawable.DrawableCompat

internal fun Drawable.tint(color: Int): Drawable = DrawableCompat.wrap(this)
    .also {
        DrawableCompat.setTint(it.mutate(), color)
    }

internal fun View.getDrawableFromAttrRes(attrRes: Int): Drawable? {
    val a = this.context.obtainStyledAttributes(intArrayOf(attrRes))
    try {
        return a.getDrawable(0)
    } finally {
        a.recycle()
    }
}
