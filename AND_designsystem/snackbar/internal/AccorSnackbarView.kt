package com.accor.designsystem.snackbar.internal

import android.content.Context
import android.util.AttributeSet
import android.view.ViewTreeObserver
import android.util.TypedValue
import android.view.View
import android.widget.TextView
import androidx.annotation.ColorRes
import androidx.core.content.ContextCompat
import com.accor.designsystem.R
import com.accor.designsystem.button.AccorButton
import com.accor.designsystem.databinding.ViewAccorSnackbarBinding
import com.google.android.material.card.MaterialCardView
import com.google.android.material.snackbar.ContentViewCallback

/**
 * SnackbarView which is an extend of MaterialCardView
 */
internal class AccorSnackbarView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : MaterialCardView(context, attrs, defStyleAttr), ContentViewCallback {

    private val view: View = View.inflate(context, R.layout.view_accor_snackbar, this)
    private val binding = ViewAccorSnackbarBinding.bind(view)
    val actionButton: AccorButton by lazy { binding.mSnackBarBtn as AccorButton }
    val messageView: TextView by lazy { binding.mSnackBarMessage }

    override fun animateContentIn(delay: Int, duration: Int) {
        // Do nothing
    }

    override fun animateContentOut(delay: Int, duration: Int) {
        // Do nothing
    }

    /**
     * Change SnackBar style according to the type set from @Type
     */
    internal fun manageSnackBarStyle(
        @ColorRes
        inBackgroundColor: Int,
    ) {
        val accorSnackBarRadius = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            SNACKBAR_RADIUS,
            this.context.resources.displayMetrics
        )
        this.radius = accorSnackBarRadius
        this.setCardBackgroundColor(
            ContextCompat.getColor(
                context,
                inBackgroundColor
            )
        )
    }

    /**
     *  manage text padding according the line count.
     *  if the lineCount is > 1 the message padding top and bottom must be increased
     */
    internal fun adaptTextPaddingForMultilines() {
        messageView.viewTreeObserver.addOnPreDrawListener(object : ViewTreeObserver.OnPreDrawListener {
            override fun onPreDraw(): Boolean {
                if (messageView.lineCount > 1) {
                    messageView.setPadding(
                        messageView.paddingStart,
                        context.resources.getDimensionPixelSize(R.dimen.space_l),
                        messageView.paddingEnd,
                        context.resources.getDimensionPixelSize(R.dimen.space_l),
                    )
                }
                messageView.viewTreeObserver.removeOnPreDrawListener(this)
                return true
            }
        })
    }

    companion object {

        private const val SNACKBAR_RADIUS = 4f
    }
}
