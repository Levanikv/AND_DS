package com.accor.designsystem.form

import android.view.View
import com.accor.designsystem.form.internal.DropdownItem

interface DropDownEventsListener {

    /**
     * Called when a item has been clicked.
     *
     * @param view The parent view that was clicked
     * @param pair Item clicked
     */
    @Deprecated("Please use onItemClick(View, DropdownItem)")
    fun onItemClick(view: View, pair: Pair<String, String>) {
    }

    /**
     * Called when a item has been clicked.
     *
     * @param view The parent view that was clicked
     * @param item Item clicked
     */
    fun onItemClick(view: View, item: DropdownItem) {}
}
