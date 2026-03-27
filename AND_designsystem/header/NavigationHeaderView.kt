package com.accor.designsystem.header

import android.content.Context
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.util.TypedValue
import androidx.annotation.ColorInt
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import com.accor.designsystem.R
import com.accor.designsystem.header.internal.HeaderEventsListener
import com.accor.designsystem.internal.getDrawableFromAttrRes

open class NavigationHeaderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : BasicHeaderView(context, attrs, defStyleAttr), HeaderEventsListener {

    private var navigationIcon: Drawable? = null
    private var navigationIconContentDescription: String? = null
    private var iconColor: Int? = null

    init {
        this.setupAttributes(attrs)
    }

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs.let {
            val a = context.theme.obtainStyledAttributes(it, R.styleable.NavigationHeaderView, 0, 0)
            try {
                if (a.hasValue(R.styleable.NavigationHeaderView_navIcon)) {
                    navigationIcon = a.getDrawable(R.styleable.NavigationHeaderView_navIcon)
                }
                iconColor = if (a.hasValue(R.styleable.NavigationHeaderView_navigationIconColor)) {
                    a.getColor(
                        R.styleable.NavigationHeaderView_navigationIconColor,
                        ContextCompat.getColor(context, R.color.ToolbarNavigationIconColor)
                    )
                } else {
                    ContextCompat.getColor(context, R.color.ToolbarNavigationIconColor)
                }
                navigationIconContentDescription = a.getString(
                    R.styleable.NavigationHeaderView_navigationIconContentDescription
                ) ?: context.getString(com.accor.translations.R.string.abc_action_bar_up_description)
            } finally {
                a.recycle()
            }
        }
    }

    override fun inflateHeader() {
        super.inflateHeader()
        navigationIcon?.let { setNavigationIcon(it) } ?: setDefaultNavigationIcon()
        iconColor?.let { setNavigationIconColor(it) }
        navigationIconContentDescription
            ?.let { setNavigationIconContentDescription(it) }
            ?: setDefaultNavigationIconContentDescription()
    }

    fun setDefaultNavigationIcon() {
        getDrawableFromAttrRes(
            android.R.attr.homeAsUpIndicator
        )?.let { setNavigationIcon(it) }
    }

    /**
     * Set navigation icon with resource [navIconRes]
     * @param navIconRes Resource ID of a icon to set as the navigation
     */
    fun setNavigationIcon(
        @DrawableRes
        navIconRes: Int,
    ) {
        getToolbar().setNavigationIcon(navIconRes)
        iconColor?.let { setNavigationIconColor(it) }
    }

    /**
     * Set navigation icon with drawable [icon]
     * @param icon drawable to set as the navigation
     */
    fun setNavigationIcon(icon: Drawable) {
        val typedValue = TypedValue()
        val theme = context.theme
        theme.resolveAttribute(androidx.appcompat.R.attr.colorControlNormal, typedValue, true)
        @ColorInt
        val color = iconColor ?: typedValue.data
        icon.colorFilter = PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP)
        getToolbar().navigationIcon = icon
    }

    fun setNavigationIconColor(
        @ColorInt
        color: Int,
    ) {
        val drawable = getToolbar().navigationIcon
        drawable?.let {
            val wrappedDrawable = DrawableCompat.wrap(it)
            DrawableCompat.setTint(wrappedDrawable, color)
            setNavigationIcon(wrappedDrawable)
        }
    }

    fun setDefaultNavigationIconContentDescription() {
        getToolbar().setNavigationContentDescription(com.accor.translations.R.string.abc_action_bar_up_description)
    }

    fun setNavigationIconContentDescription(
        @StringRes
        textResId: Int,
    ) {
        getToolbar().setNavigationContentDescription(textResId)
    }

    fun setNavigationIconContentDescription(text: String?) {
        getToolbar().navigationContentDescription = text
    }

    override fun onNavigationClick(navClickAction: () -> Unit) {
        getToolbar().setNavigationOnClickListener {
            navClickAction()
        }
    }
}
