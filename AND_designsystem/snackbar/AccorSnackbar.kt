package com.accor.designsystem.snackbar

import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.annotation.IntDef
import androidx.annotation.IntRange
import androidx.annotation.StringRes
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import com.accor.designsystem.R
import com.accor.designsystem.safeClick.setOnSafeClickListener
import com.accor.designsystem.snackbar.internal.AccorSnackbarView
import com.google.android.material.snackbar.BaseTransientBottomBar

/**
 * Custom Snackbar which have the same behavior as Snackbar
 * but background color and text style can be changed in a easier way
 */
class AccorSnackbar private constructor(
    parent: ViewGroup,
    inContent: AccorSnackbarView,
) : BaseTransientBottomBar<AccorSnackbar>(parent, inContent, inContent) {

    private var accorSnackbarView: AccorSnackbarView = inContent

    init {
        getView().setBackgroundColor(
            ContextCompat.getColor(
                view.context,
                android.R.color.transparent
            )
        )
        getView().setPadding(0, 0, 0, 0)
    }

    @IntDef(LENGTH_INDEFINITE, LENGTH_SHORT, LENGTH_LONG)
    @IntRange(from = 1)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    annotation class Duration

    /**
     * Define the type of the CustomSnackBar
     * Can be Success / Error / Informative
     */
    fun init(): AccorSnackbar {
        accorSnackbarView.manageSnackBarStyle(R.color.TextHeading)
        return this
    }

    /**
     * Set the action to be displayed in this [BaseTransientBottomBar].
     */
    fun setAction(
        @StringRes
        inResId: Int,
        inListener: View.OnClickListener,
    ): AccorSnackbar {
        return setAction(context.getText(inResId), inListener)
    }

    /**
     * Set the action to be displayed in this [BaseTransientBottomBar].
     */
    fun setAction(inText: CharSequence, inListener: View.OnClickListener?): AccorSnackbar {
        if (TextUtils.isEmpty(inText)) {
            accorSnackbarView.actionButton.isVisible = false
            accorSnackbarView.actionButton.setOnClickListener(null)
        } else {
            accorSnackbarView.actionButton.isVisible = true
            accorSnackbarView.actionButton.text = inText.toString()
            accorSnackbarView.actionButton.setOnSafeClickListener { view ->
                inListener?.onClick(view)
                // Now dismiss the Snackbar
                dispatchDismiss(BaseCallback.DISMISS_EVENT_ACTION)
            }
        }
        return this
    }

    /**
     * Callback to check whether if the snackbar is shown or dismissed
     * @see .addCallback
     */
    open class Callback : BaseTransientBottomBar.BaseCallback<AccorSnackbar>() {

        override fun onShown(inCustomSnackBar: AccorSnackbar) {
            // Stub implementation to make API check happy.
        }

        override fun onDismissed(
            inTransientBottomBar: AccorSnackbar,
            @DismissEvent
            inEvent: Int,
        ) {
            // Stub implementation to make API check happy.
        }
    }

    companion object {

        /**
         * Dismiss events categories based on BaseTransientBottomBar.Callback
         * @see .addCallback
         */
        // Indicates that the Snackbar was dismissed via a swipe.
        const val DISMISS_EVENT_SWIPE = BaseTransientBottomBar.BaseCallback.DISMISS_EVENT_SWIPE

        // Indicates that the Snackbar was dismissed via an action click.
        const val DISMISS_EVENT_ACTION = BaseTransientBottomBar.BaseCallback.DISMISS_EVENT_ACTION

        // Indicates that the Snackbar was dismissed via a timeout.
        const val DISMISS_EVENT_TIMEOUT = BaseTransientBottomBar.BaseCallback.DISMISS_EVENT_TIMEOUT

        // Indicates that the Snackbar was dismissed via a call to [.dismiss].
        const val DISMISS_EVENT_MANUAL = BaseTransientBottomBar.BaseCallback.DISMISS_EVENT_MANUAL

        // Indicates that the Snackbar was dismissed from a new Snackbar being shown.
        const val DISMISS_EVENT_CONSECUTIVE = BaseTransientBottomBar.BaseCallback.DISMISS_EVENT_CONSECUTIVE

        /**
         * Duration before the snackbar is automatically dismissed
         * @see .setDuration
         */
        // Show the Snackbar indefinitely
        const val LENGTH_INDEFINITE = BaseTransientBottomBar.LENGTH_INDEFINITE

        // Show the Snackbar for a short period of time.
        const val LENGTH_SHORT = BaseTransientBottomBar.LENGTH_SHORT

        // Show the Snackbar for a long period of time.
        const val LENGTH_LONG = BaseTransientBottomBar.LENGTH_LONG

        /**
         * Initialize the CustomSnackBar
         */
        fun make(
            view: View,
            message: CharSequence?,
            @Duration
            inDuration: Int,
        ):
            AccorSnackbar {
            // First we find a suitable parent for our custom view
            val vParent = view.findSuitableParent() ?: throw IllegalArgumentException(
                "No suitable parent found from the given view. Please provide a valid view."
            )
            // We inflate our custom view
            val vAccorSnackbarView: AccorSnackbarView by lazy {
                LayoutInflater.from(view.context).inflate(
                    R.layout.snackbar_accor,
                    vParent,
                    false
                ) as AccorSnackbarView
            }
            // set snackbar message
            val messageTextView = vAccorSnackbarView.messageView
            messageTextView.text = message
            vAccorSnackbarView.adaptTextPaddingForMultilines()
            // We create and return our Snackbar
            val accorSnackbar = AccorSnackbar(
                vParent,
                vAccorSnackbarView,
            )
            accorSnackbar.init()
            accorSnackbar.duration = inDuration // apply duration
            return accorSnackbar
        }
    }
}

/**
 * Extension function in order to be able to it
 */
internal fun View?.findSuitableParent(): ViewGroup? {
    var view = this
    var fallback: ViewGroup? = null
    do {
        if (view is CoordinatorLayout || (view is FrameLayout && view.id == android.R.id.content)) {
            // We've found a CoordinatorLayout, so use it
            // OR
            // If we've hit the decor content view, then we didn't find a CoL in the hierarchy, so use it.
            return view as ViewGroup
        }
        if (view is FrameLayout && view.id != android.R.id.content) {
            // It's not the content view but we'll use it as our fallback
            fallback = view
        }

        if (view != null) {
            // Else, we will loop and crawl up the view hierarchy and try to find a parent
            val parent = view.parent
            view = if (parent is View) parent else null
        }
    } while (view != null)
    // If we reach here then we didn't find a CoL or a suitable content view so we'll fallback
    return fallback
}
