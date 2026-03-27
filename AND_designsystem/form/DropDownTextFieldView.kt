package com.accor.designsystem.form

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import com.accor.designsystem.R
import com.accor.designsystem.databinding.ViewDropdownTextfieldBinding
import com.accor.designsystem.form.internal.DropDownTextFieldAdapter
import com.accor.designsystem.form.internal.DropdownItem

class DropDownTextFieldView
@JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : TextFieldView(context, attrs, defStyleAttr, R.layout.view_dropdown_textfield) {

    private val listValues: MutableList<DropdownItem> = mutableListOf()
    private lateinit var binding: ViewDropdownTextfieldBinding

    override fun initLayout() {
        binding = ViewDropdownTextfieldBinding.inflate(LayoutInflater.from(context), this)
        adaptIconsSize()
    }

    override fun initField() {
        isEnabled = textfieldEnabled
        initText()
    }

    override fun setEnabled(enabled: Boolean) {
        super.setEnabled(enabled)
        if (::binding.isInitialized) binding.autoCompleteTextView.isEnabled = enabled
    }

    /**
     * Set text into field
     * @param text to be displayed into field
     */
    override fun setText(text: String) {
        setInternalText(text)
        setAdapterWithValues()
        clearFocus()
    }

    @Deprecated(message = "Please use setDropDownContent(List<DropdownItem>)")
    fun setContent(content: List<Pair<String, String>>) {
        content.forEach {
            listValues.add(DropdownItem(it.first, it.second))
        }
        setAdapterWithValues()
    }

    fun setDropDownContent(content: List<DropdownItem>) {
        listValues.clear()
        content.forEach {
            listValues.add(
                DropdownItem(
                    it.code,
                    it.value,
                    it.iconRes,
                    it.iconColorRes,
                    it.useDrawableTinting
                )
            )
        }

        setAdapterWithValues()
    }

    @Deprecated("Please use setDropDownItemClickListener")
    fun setDropDownEventsListener(dropDownEventsListener: DropDownEventsListener) {
        binding.autoCompleteTextView.setOnItemClickListener { parent, view, position, _ ->
            (parent.adapter as DropDownTextFieldAdapter).getItem(position)?.let {
                dropDownEventsListener.onItemClick(view, Pair(it.code, it.value))
            }
        }
    }

    fun setDropDownItemClickListener(dropDownEventsListener: DropDownEventsListener) {
        binding.autoCompleteTextView.setOnItemClickListener { parent, view, position, _ ->
            (parent.adapter as DropDownTextFieldAdapter).getItem(position)?.let {
                dropDownEventsListener.onItemClick(view, it)
            }
        }
    }

    private fun initText() {
        text?.let {
            setInternalText(it)
        }
    }

    private fun setInternalText(text: String) {
        binding.autoCompleteTextView.setText(text)
    }

    private fun setAdapterWithValues() {
        binding.autoCompleteTextView.setAdapter(DropDownTextFieldAdapter(context, listValues))
    }

    fun getViewByPosition(pos: Int): View {
        return binding.autoCompleteTextView.adapter.getView(pos, null, this)
    }

    fun setContentDescription(contentDescription: String) {
        binding.autoCompleteTextView.contentDescription = contentDescription
    }
}
