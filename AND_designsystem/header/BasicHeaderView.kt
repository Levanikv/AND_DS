package com.accor.designsystem.header

import android.animation.ObjectAnimator
import android.animation.StateListAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.ViewOutlineProvider
import androidx.annotation.ColorRes
import androidx.annotation.StringRes
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.core.graphics.ColorUtils
import androidx.viewbinding.ViewBinding
import com.accor.designsystem.R
import com.accor.designsystem.databinding.ViewHeaderBinding
import com.accor.designsystem.databinding.ViewHeaderInverseBinding
import com.accor.designsystem.header.internal.HeaderTitleListener
import com.google.android.material.appbar.AppBarLayout

open class BasicHeaderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppBarLayout(context, attrs, defStyleAttr), HeaderTitleListener {

    protected lateinit var binding: ViewBinding
    internal var title: String? = null
    internal var subtitle: String? = null

    @ColorRes
    internal var backgroundColor: Int? = null
    internal var textColor: Int? = null
    internal var textAlpha: Float? = 0f
    internal var inverse: Boolean = false
    internal var menuItemClickListener: HeaderMenuItemListener? = null

    init {
        this.setupAttributes(attrs)
        this.inflateHeader()
        this.adaptHeader()
        outlineProvider = ViewOutlineProvider.BACKGROUND
    }

    open fun inflateHeader() {
        inflate(context, if (!inverse) R.layout.view_header else R.layout.view_header_inverse, this)
        binding = if (!inverse) ViewHeaderBinding.bind(this) else ViewHeaderInverseBinding.bind(this)
    }

    private fun adaptHeader() {
        title?.let { setTitle(it) }
        subtitle?.let { setSubtitle(it) }
        textAlpha?.let { setTextAlpha(it) }
        backgroundColor?.let { setBackgroundColor(it) }
        if (inverse) stateListAnimator = null
        val stateListAnimator = StateListAnimator()
        stateListAnimator.addState(IntArray(0), ObjectAnimator.ofFloat(this, "elevation", 0F))
        setStateListAnimator(stateListAnimator)
    }

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs.let {
            val a = context.theme.obtainStyledAttributes(it, R.styleable.BasicHeaderView, 0, 0)
            try {
                title = a.getString(R.styleable.BasicHeaderView_title)
                subtitle = a.getString(R.styleable.BasicHeaderView_subtitle)
                inverse = a.getBoolean(R.styleable.BasicHeaderView_inverse, false)
                textAlpha = a.getFloat(R.styleable.BasicHeaderView_textAlpha, 1f)
                backgroundColor = a.getColor(
                    R.styleable.BasicHeaderView_backgroundColor,
                    ContextCompat.getColor(context, R.color.ToolbarBackgroundColor)
                )
                textColor = ContextCompat.getColor(
                    context,
                    if (inverse) R.color.TextContrast else R.color.TextHeading
                )
            } finally {
                a.recycle()
            }
        }
    }

    /**
     * Set title text with resource [titleResId]
     * @param titleResId Resource ID of a string to set as the title
     */
    override fun setTitle(
        @StringRes
        titleResId: Int,
    ) {
        setTitle(context.getText(titleResId).toString())
    }

    /**
     * Set title text alpha with value [alpha]
     * @param alpha Alpha float value, between [0...1]
     */
    override fun setTextAlpha(alpha: Float) {
        textAlpha = alpha
        textColor?.let {
            val colorWithAlpha = ColorUtils.setAlphaComponent(it, (MAX_ALPHA_VALUE * alpha).toInt())
            getToolbar().setTitleTextColor(colorWithAlpha)
            getToolbar().setSubtitleTextColor(colorWithAlpha)
        }
    }

    /**
     * Set title text with text
     * @param title string to set as the title
     */
    override fun setTitle(title: String) {
        getToolbar().title = title
        applyTextStyleForSingleLine()
    }

    /**
     * Set subtitle text with resource [subtitleResId]
     * @param subtitleResId Resource ID of a string to set as the subtitle
     */
    override fun setSubtitle(
        @StringRes
        subtitleResId: Int,
    ) {
        setSubtitle(context.getText(subtitleResId).toString())
    }

    /**
     * Set subtitle text with text
     * @param subtitle string to set as the subtitle
     */
    override fun setSubtitle(subtitle: String) {
        getToolbar().subtitle = subtitle
        if (subtitle.isNotEmpty()) {
            applyTextStyleForMultiLine()
        } else {
            applyTextStyleForSingleLine()
        }
    }

    /**
     * Return the Toolbar
     * @return The Toolbar
     * @see Toolbar
     */
    open fun getToolbar(): Toolbar =
        if (!inverse) (binding as ViewHeaderBinding).toolbarView.toolbar
        else (binding as ViewHeaderInverseBinding).toolbarView.toolbar

    private fun applyTextStyleForSingleLine() {
        getToolbar().setTitleTextAppearance(context, R.style.DesignSystem_Theme_ToolbarStyle_Title_Big)
    }

    private fun applyTextStyleForMultiLine() {
        getToolbar().setTitleTextAppearance(
            context,
            R.style.DesignSystem_Theme_ToolbarStyle_Title_Normal
        )
        getToolbar().setSubtitleTextAppearance(context, R.style.DesignSystem_Theme_ToolbarStyle_Subtitle)
    }

    companion object {

        const val MAX_ALPHA_VALUE = 255
    }
}
