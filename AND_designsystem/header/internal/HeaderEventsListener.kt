package com.accor.designsystem.header.internal

internal interface HeaderEventsListener {

    /**
     * Called when navigation menu has been clicked.
     */
    fun onNavigationClick(navClickAction: () -> Unit) {}
}
