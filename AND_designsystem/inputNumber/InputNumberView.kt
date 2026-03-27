package com.accor.designsystem.inputNumber

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageButton
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.accor.designsystem.R
import com.accor.designsystem.databinding.ViewInputNumberBinding
import com.accor.designsystem.inputNumber.internal.InputNumberButton
import com.accor.designsystem.safeClick.setOnSafeClickListener

class InputNumberView
@JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: ViewInputNumberBinding
    private val addNumberButton: InputNumberButton
    private val removeNumberButton: InputNumberButton
    private val inputValueLabel: TextView
    var label: String? = null
        set(value) {
            field = value
            inputValueLabel.text = field
        }
    var addButtonActive = true
        set(value) {
            field = value
            when (field) {
                false -> addNumberButton.setInactive()
                else -> addNumberButton.setActive()
            }
        }
    var removeButtonActive = true
        set(value) {
            field = value
            when (field) {
                false -> removeNumberButton.setInactive()
                else -> removeNumberButton.setActive()
            }
        }
    private var inputNumberListener: InputNumberListener? = null

    init {
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        inflater.inflate(R.layout.view_input_number, this)
        binding = ViewInputNumberBinding.bind(this)
        addNumberButton = binding.addInputNumberButton
        removeNumberButton = binding.removeInputNumberButton
        inputValueLabel = binding.inputNumberValueTextView
        setupAttributes(attrs)
        listenInputChange()
    }

    fun setInputNumberListener(listener: InputNumberListener) {
        inputNumberListener = listener
    }

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs.let {
            val a = context.theme.obtainStyledAttributes(it, R.styleable.InputNumberView, 0, 0)
            try {
                label = a.getString(R.styleable.InputNumberView_label)
                addNumberButton.contentDescription = a.getString(R.styleable.InputNumberView_plusContentDescription)
                removeNumberButton.contentDescription = a.getString(R.styleable.InputNumberView_minusContentDescription)
            } finally {
                a.recycle()
            }
        }
    }

    private fun listenInputChange() {
        addNumberButton.setOnSafeClickListener(0) {
            inputNumberListener?.onAddClicked()
        }

        removeNumberButton.setOnSafeClickListener(0) {
            inputNumberListener?.onRemoveClicked()
        }
    }

    /**
     * For test purpose only
     */
    fun getAddButtonBackground(): Drawable {
        return addNumberButton.background
    }

    /**
     * For test purpose only
     */
    fun getRemoveButtonBackground(): Drawable {
        return removeNumberButton.background
    }

    /**
     * For test purpose only
     */
    fun getAddButtonImageTint(): ColorStateList? {
        return addNumberButton.imageTintList
    }

    /**
     * For test purpose only
     */
    fun getRemoveButtonImageTint(): ColorStateList? {
        return removeNumberButton.imageTintList
    }

    fun getValueLabelText(): String? {
        return inputValueLabel.text?.toString()
    }

    fun getRemoveButton(): ImageButton {
        return removeNumberButton
    }

    fun getAddButton(): ImageButton {
        return addNumberButton
    }

    fun getLabelTextView(): TextView {
        return inputValueLabel
    }
}
