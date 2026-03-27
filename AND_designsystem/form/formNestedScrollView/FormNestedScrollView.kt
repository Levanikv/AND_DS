package com.accor.designsystem.form.formNestedScrollView

import android.content.Context
import android.graphics.Canvas
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.core.widget.NestedScrollView
import com.accor.designsystem.R

class FormNestedScrollView
@JvmOverloads constructor(context: Context, attrs: AttributeSet? = null) : NestedScrollView(context, attrs) {

    private var stateChangeListener: OnScrollStateChangeListener? = null
    private var isDown = true
    private var directionDistanceConsumed = 0
    private var initialScrollAvailable: Int = 0
    private var ratio: Double = 0.0
    var screenLimit = 0
        private set
    private var scrollLimit = 0
    private var oldPos = 0
    private var totalDistance = 0
    var relativeThreshold = DEFAULT_RELATIVE_THRESHOLD
    var absoluteThreshold = DEFAULT_ABSOLUTE_THRESHOLD
    var fixedChildHeight = false
    private var offset = 0f
        get() {
            var value = field
            if (!fixedChildHeight) {
                value = -1f
            }
            return value
        }

    init {
        setupAttributes(attrs)
        val displayMetrics = context.resources.displayMetrics
        screenLimit = displayMetrics.heightPixels / 2
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        getAvailableScroll()
        scrollLimit = if (initialScrollAvailable - screenLimit > 0) {
            screenLimit
        } else {
            initialScrollAvailable
        }
    }

    override fun onScrollChanged(l: Int, t: Int, oldl: Int, oldt: Int) {
        if (t - oldt > 0) {
            manageDirectionScroll(0, oldt, t)
        }
        if (oldt - t > 0) {
            manageDirectionScroll(1, oldt, t)
        }
        super.onScrollChanged(l, t, oldl, oldt)
    }

    override fun onOverScrolled(scrollX: Int, scrollY: Int, clampedX: Boolean, clampedY: Boolean) {
        super.onOverScrolled(scrollX, scrollY, clampedX, clampedY)
        if (clampedY && scrollY == 0) {
            stateChangeListener?.onThresholdReached()
        } else if (clampedY && scrollY > 0) {
            stateChangeListener?.onThresholdReached()
        }
    }

    override fun stopNestedScroll() {
        directionDistanceConsumed = 0
        super.stopNestedScroll()
    }

    override fun onDetachedFromWindow() {
        directionDistanceConsumed = 0
        super.onDetachedFromWindow()
    }

    private fun dispatchScrollState(int: Int, ratio: Double, offset: Float) {
        stateChangeListener?.onStateChange(int, ratio, offset)

        if (fixedChildHeight) {
            if (scrollLimit == screenLimit) {
                if (ratio >= absoluteThreshold) {
                    stateChangeListener?.onThresholdReached()
                }
            } else {
                if (ratio >= relativeThreshold) {
                    stateChangeListener?.onThresholdReached()
                }
            }
        } else {
            if (ratio >= absoluteThreshold) {
                stateChangeListener?.onThresholdReached()
            }
        }
    }

    private fun manageDirectionScroll(direction: Int, oldt: Int, t: Int) {
        when (direction) {
            SCROLL_DIRECTION_DOWN -> {
                if (!isDown) {
                    directionDistanceConsumed = 0
                    oldPos = directionDistanceConsumed
                }
                isDown = true
                directionDistanceConsumed += (t - oldt)
            }

            SCROLL_DIRECTION_UP -> {
                if (isDown) {
                    directionDistanceConsumed = 0
                    oldPos = directionDistanceConsumed
                }
                isDown = false
                directionDistanceConsumed += (oldt - t)
            }
        }
        totalDistance = oldPos + scrollY
        offset = (totalDistance.toFloat() / initialScrollAvailable.toFloat())
        ratio = directionDistanceConsumed.toDouble() / scrollLimit.toDouble()
        dispatchScrollState(direction, ratio, offset)
    }

    private fun getAvailableScroll() {
        val childHeight = this.getChildAt(0).measuredHeight
        +this.getChildAt(0).marginBottom
        +this.getChildAt(0).marginTop
        initialScrollAvailable = childHeight - this.measuredHeight
    }

    fun setScrollStateChangeListener(listener: OnScrollStateChangeListener) {
        stateChangeListener = listener
    }

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs.let {
            val a = context.theme.obtainStyledAttributes(it, R.styleable.FormNestedScrollView, 0, 0)
            try {
                relativeThreshold = a.getFloat(
                    R.styleable.FormNestedScrollView_relative_threshold,
                    relativeThreshold
                )
                absoluteThreshold = a.getFloat(
                    R.styleable.FormNestedScrollView_absolute_threshold,
                    absoluteThreshold
                )
                fixedChildHeight = a.getBoolean(R.styleable.FormNestedScrollView_child_fixed_height, false)
            } finally {
                a.recycle()
            }
        }
    }

    interface OnScrollStateChangeListener {

        fun onStateChange(direction: Int, ratio: Double, offset: Float)
        fun onThresholdReached()
    }

    companion object {

        const val SCROLL_DIRECTION_DOWN = 0
        const val SCROLL_DIRECTION_UP = 1
        private const val DEFAULT_RELATIVE_THRESHOLD = 0.15f
        private const val DEFAULT_ABSOLUTE_THRESHOLD = 0.10f
    }
}

/**
 * Returns the top margin if this view's [LayoutParams] is a [ViewGroup.MarginLayoutParams],
 * otherwise 0.
 *
 * @see ViewGroup.MarginLayoutParams
 */
private inline val View.marginTop: Int
    get() = (layoutParams as? ViewGroup.MarginLayoutParams)?.topMargin ?: 0

/**
 * Returns the bottom margin if this view's [LayoutParams] is a [ViewGroup.MarginLayoutParams],
 * otherwise 0.
 *
 * @see ViewGroup.MarginLayoutParams
 */
private inline val View.marginBottom: Int
    get() = (layoutParams as? ViewGroup.MarginLayoutParams)?.bottomMargin ?: 0

/**
 * Method to close keyboard
 */
fun View.hideKeyboard() {
    val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.hideSoftInputFromWindow(windowToken, 0)
}
