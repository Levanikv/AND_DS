package com.accor.designsystem.header.internal

import androidx.annotation.StringRes

internal interface HeaderTitleListener {

    fun setTextAlpha(alpha: Float)

    fun setTitle(title: String)

    fun setTitle(
        @StringRes
        titleResId: Int,
    )

    fun setSubtitle(subtitle: String)

    fun setSubtitle(
        @StringRes
        subtitleResId: Int,
    )
}
