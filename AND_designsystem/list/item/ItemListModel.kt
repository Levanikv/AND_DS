package com.accor.designsystem.list.item

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import com.accor.designsystem.R
import java.io.Serializable

interface ListItem : Serializable {

    val title: String?
    val caption: String?
    val description: String?
    val accessoryItem: AccessoryItem?
    val isEnabled: Boolean
}

data class BasicListItem(
    override val title: String? = "",
    override val caption: String? = "",
    override val description: String? = "",
    override val accessoryItem: AccessoryItem? = null,
    override val isEnabled: Boolean = true,
) : ListItem

data class AccessoryItem(
    @DrawableRes
    val iconRes: Int,
    @ColorRes
    val iconColorRes: Int = R.color.IconBrand,
) : Serializable
