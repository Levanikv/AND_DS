package com.accor.designsystem.header.internal

import androidx.annotation.MenuRes

internal interface HeaderMenuSetUpListener {

    fun setUpHeaderMenu(
        @MenuRes
        menuRes: Int,
    )

    fun hideMenu()
}
