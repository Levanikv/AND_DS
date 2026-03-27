package com.accor.designsystem.bottomsheetview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import com.accor.designsystem.databinding.ViewBottomSheetBinding
import com.accor.designsystem.safeClick.setOnSafeClickListener
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * Init a [BottomSheetView] with the following values
 * @param headerVisibility Visibility of the header, optionnal, set to True by default
 * @param footerVisibility Visibility of the footer, optionnal, set to True by default
 * @param titleTextHeader Text of the title into the header, mandatory if header visible
 * @param body Inflated view of the body content, mandatory
 * @param buttonTextFooter Text of the button into the footer, mandatory if header visible
 * @param buttonClickListener Listener on the button in footer, mandatory
 * @param shouldDismissAutomatically Possibility of dismissing automatically the dialog after
 * clicking on the button in the footer, optionnal, set to True by default
 */
@Suppress("LongParameterList")
open class BottomSheetView(
    var headerVisibility: Boolean = true,
    var footerVisibility: Boolean = true,
    var titleTextHeader: String? = null,
    var body: View? = null,
    var buttonTextFooter: String? = null,
    var buttonClickListener: ((View) -> (Unit))? = null,
    private var shouldDismissAutomatically: Boolean = true,
    private val onCloseListener: (() -> Unit)? = null,
) : BottomSheetDialogFragment() {

    private var _binding: ViewBottomSheetBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = ViewBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setContent()
        buttonClickListener?.let { setClickListenerToFooterButton(it) }
    }

    override fun onPause() {
        dismiss()
        super.onPause()
    }

    protected fun setContent() {
        setHeaderVisibility()
        setFooterVisibility()

        titleTextHeader?.let { binding.titleBottomSheet.text = it }
        body?.let {
            binding.bodyBottomSheet.removeAllViews()
            binding.bodyBottomSheet.addView(it)
        }
        buttonTextFooter?.let { binding.buttonBottomSheet.text = it }
    }

    private fun setHeaderVisibility() {
        binding.titleBottomSheet.isVisible = headerVisibility && !titleTextHeader.isNullOrBlank()
    }

    private fun setFooterVisibility() {
        binding.footerBottomSheet.isVisible = footerVisibility && !buttonTextFooter.isNullOrBlank()
    }

    /**
     * Set the listener for the button in the footer of the Bottom Sheet
     * @param listener The listener for the button
     */
    private fun setClickListenerToFooterButton(listener: (View) -> (Unit)) {
        binding.buttonBottomSheet.setOnSafeClickListener {
            listener.invoke(it)
            if (shouldDismissAutomatically) {
                dismiss()
            }
        }
    }

    override fun dismiss() {
        super.dismiss()
        onCloseListener?.invoke()
    }

    companion object {

        const val TAG = "BottomSheetView"
    }
}
