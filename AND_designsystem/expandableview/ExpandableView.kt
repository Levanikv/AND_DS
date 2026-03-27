package com.accor.designsystem.expandableview

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import androidx.annotation.ColorInt
import androidx.annotation.StringRes
import androidx.constraintlayout.motion.widget.MotionLayout
import androidx.core.content.ContextCompat
import com.accor.designsystem.R
import com.accor.designsystem.databinding.ViewExpandableBinding

class ExpandableView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : MotionLayout(context, attrs, defStyleAttr) {

    private val binding: ViewExpandableBinding

    init {
        inflate(context, R.layout.view_expandable, this)
        binding = ViewExpandableBinding.bind(this)

        attrs?.let {
            val styledAttrs = context.theme.obtainStyledAttributes(it, R.styleable.ExpandableView, 0, 0)
            try {
                setTitle(styledAttrs.getString(R.styleable.ExpandableView_ev_title))
                setDescription(styledAttrs.getString(R.styleable.ExpandableView_ev_description))
                setArrowColor(
                    styledAttrs.getColor(
                        R.styleable.ExpandableView_ev_arrowTint,
                        ContextCompat.getColor(context, R.color.IconBrand)
                    )
                )
            } finally {
                styledAttrs.recycle()
            }
        }
    }

    fun expand() {
        transitionToState(R.id.expandedState)
    }

    fun collapse() {
        transitionToState(R.id.collapsedState)
    }

    fun setTitle(
        @StringRes
        titleResId: Int,
    ) {
        binding.titleTextView.setText(titleResId)
    }

    fun setTitle(title: String?) {
        binding.titleTextView.text = title
    }

    fun setDescription(
        @StringRes
        descriptionResId: Int,
    ) {
        binding.descriptionTextView.setText(descriptionResId)
    }

    fun setDescription(description: String?) {
        binding.descriptionTextView.text = description
    }

    fun setArrowColor(
        @ColorInt
        color: Int,
    ) {
        binding.arrowImageView.imageTintList = ColorStateList.valueOf(color)
    }
}
