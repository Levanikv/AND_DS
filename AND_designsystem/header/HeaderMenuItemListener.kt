package com.accor.designsystem.header

import android.view.MenuItem

interface HeaderMenuItemListener {

    fun onHeaderMenuClick(item: MenuItem?): Boolean
}
