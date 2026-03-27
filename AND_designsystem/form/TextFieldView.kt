package com.accor.designsystem.form

import android.annotation.SuppressLint
import android.content.Context
import android.content.res.ColorStateList
import android.text.InputFilter
import android.text.InputType
import android.text.method.PasswordTransformationMethod
import android.util.AttributeSet
import android.view.View
import androidx.annotation.LayoutRes
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.widget.doAfterTextChanged
import com.accor.designsystem.R
import com.google.android.material.internal.CheckableImageButton
import com.google.android.material.textfield.TextInputLayout

open class TextFieldView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    @LayoutRes
    private val layoutRes: Int = R.layout.view_textfield,
) : TextInputLayout(context, attrs, defStyleAttr) {

    private var listener: TextEventsListener? = null
    private var inputType: Int = -1
    private var imeOptions: Int = -1
    private var maxLength: Int = -1
    private var autofillHints: String? = null
    private var editTextImportantForAutofill: Int = -1
    private var useDrawableStartTinting: Boolean = true
    internal var text: String? = null
    internal var textfieldEnabled: Boolean = true

    init {
        val a = context.theme.obtainStyledAttributes(attrs, R.styleable.TextFieldView, 0, 0)
        try {
            inputType = a.getInt(R.styleable.TextFieldView_android_inputType, -1)
            imeOptions = a.getInt(R.styleable.TextFieldView_android_imeOptions, -1)
            text = a.getString(R.styleable.TextFieldView_android_text)
            textfieldEnabled = a.getBoolean(R.styleable.TextFieldView_android_enabled, true)
            maxLength = a.getInt(R.styleable.TextFieldView_android_maxLength, -1)
            autofillHints = a.getString(R.styleable.TextFieldView_android_autofillHints)
            editTextImportantForAutofill = a.getInteger(R.styleable.TextFieldView_android_importantForAutofill, -1)
            useDrawableStartTinting = a.getBoolean(R.styleable.TextFieldView_useDrawableStartTinting, true)
        } finally {
            a.recycle()
        }

        this.initLayout()
        this.initField()
        this.adaptIconTint()
    }

    open fun initLayout() {
        inflate(context, layoutRes, this)
        adaptIconsSize()
    }

    open fun initField() {
        isEnabled = textfieldEnabled
        initEditText()
        initInputType()
        initImeOptions()
    }

    /**
     * Set text into field
     * @param text to be displayed into field
     */
    open fun setText(text: String) {
        editText?.apply {
            if (text != getText().toString()) { // to void callback loops doAfterTextChanged()
                setText(text)
                setSelection(getText().length)
            }
        }
    }

    /**
     * Set inputType for field
     * @param type InputType from enum
     */
    fun setInputType(type: Int) {
        editText?.inputType = type
    }

    /**
     * Set error text with resource [errorResId]
     * @param errorResId Resource ID of a string to set as the error
     */
    fun setError(
        @StringRes
        errorResId: Int,
    ) {
        error = context.getString(errorResId)
    }

    /**
     * Set error text with text
     * @param errorText string to set as the error
     */
    fun setError(errorText: String) {
        error = errorText
    }

    fun setTextEventsListener(textEventsListener: TextEventsListener) {
        listener = textEventsListener
    }

    protected fun adaptIconsSize() {
        val endIconView = findViewById<CheckableImageButton>(com.google.android.material.R.id.text_input_end_icon)
        scaleIcon(endIconView)
        val startIconView = findViewById<CheckableImageButton>(com.google.android.material.R.id.text_input_start_icon)
        scaleIcon(startIconView)
    }

    private fun scaleIcon(icon: CheckableImageButton?) {
        val iconHeight = resources.getDimension(R.dimen.text_field_icon_height).toInt()
        val iconWidth = resources.getDimension(R.dimen.text_field_icon_width).toInt()
        val layoutParams = icon?.layoutParams
        layoutParams?.width = iconWidth
        layoutParams?.height = iconHeight
        icon?.layoutParams = layoutParams
    }

    @SuppressLint("WrongConstant")
    private fun initEditText() {
        setSingleLine()
        text?.let { this.setText(it) }
        editText?.apply {
            if (maxLength != -1) {
                this.filters = this.filters?.plus(InputFilter.LengthFilter(maxLength))
            }
            ViewCompat.setAutofillHints(this, this@TextFieldView.autofillHints)
            ViewCompat.setImportantForAutofill(this, editTextImportantForAutofill)
            doAfterTextChanged { listener?.onTextChanged(it?.toString() ?: "") }
        }
    }

    private fun adaptIconTint() {
        if (useDrawableStartTinting) {
            setStartIconTintList(
                if (isEnabled) ColorStateList.valueOf(ContextCompat.getColor(context, R.color.IconBrand))
                else ColorStateList.valueOf(ContextCompat.getColor(context, R.color.StrokeDisabled))
            )
        } else {
            setStartIconTintList(null)
        }
    }

    private fun setSingleLine() {
        setInputType(InputType.TYPE_CLASS_TEXT)
        editText?.maxLines = 1
    }

    private fun initInputType() {
        if (inputType != -1) {
            setInputType(inputType)

            if (editText?.transformationMethod is PasswordTransformationMethod) {
                endIconMode = END_ICON_PASSWORD_TOGGLE
                editText?.textAlignment = View.TEXT_ALIGNMENT_VIEW_START
            }
        }
    }

    private fun initImeOptions() {
        if (imeOptions != -1) {
            editText?.imeOptions = imeOptions
        }
    }
}
