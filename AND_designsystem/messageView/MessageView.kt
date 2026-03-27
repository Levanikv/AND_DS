package com.accor.designsystem.messageView

import android.content.Context
import android.util.AttributeSet
import androidx.annotation.DrawableRes
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import com.accor.designsystem.R
import com.accor.designsystem.databinding.ViewMessageBinding
import com.accor.designsystem.internal.fromHtml

class MessageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: ViewMessageBinding

    init {
        inflate(context, R.layout.view_message, this)
        binding = ViewMessageBinding.bind(this)
        setupAttributes(attrs)
    }

    private fun setupAttributes(attrs: AttributeSet?) {
        attrs?.let {
            val styledAttrs = context.theme.obtainStyledAttributes(it, R.styleable.MessageView, 0, 0)
            try {
                val logoResId = styledAttrs.getResourceId(R.styleable.MessageView_logo, 0)
                val heading = styledAttrs.getString(R.styleable.MessageView_heading)
                val body = styledAttrs.getString(R.styleable.MessageView_body)
                val ctaText = styledAttrs.getString(R.styleable.MessageView_cta)
                setBody(body)
                setHeading(heading)
                setButtonText(ctaText)
                setLogo(logoResId)
            } finally {
                styledAttrs.recycle()
            }
        }
    }

    fun hideLogo() {
        binding.messageViewIcon.isVisible = false
    }

    fun setLogo(
        @DrawableRes
        imageRes: Int,
    ) {
        binding.messageViewIcon.isVisible = imageRes != 0
        if (imageRes != 0) {
            binding.messageViewIcon.setImageDrawable(
                AppCompatResources.getDrawable(context, imageRes)
            )
        }
    }

    fun setHeading(text: String?) {
        when (text.isNullOrBlank()) {
            true -> binding.messageViewHeading.isVisible = false
            false -> {
                binding.messageViewHeading.isVisible = true
                binding.messageViewHeading.text = text.fromHtml()
            }
        }
    }

    fun setBody(text: String?) {
        text?.let {
            binding.messageViewBody.text = it.fromHtml()
        }
    }

    fun setButtonText(text: String?) {
        binding.messageViewButton.isVisible = !text.isNullOrBlank()
        binding.messageViewButton.text = text
    }

    override fun setOnClickListener(action: OnClickListener?) {
        binding.messageViewButton.setOnClickListener(action)
    }

    fun resizeWidth(customWidth: Int) {
        post {
            val params = layoutParams
            params.width = customWidth
            layoutParams = params
            requestLayout()
        }
    }

    fun getHeadingText(): String = binding.messageViewHeading.text.toString()
    fun getBodyText(): String = binding.messageViewBody.text.toString()
    fun getButtonText(): String = binding.messageViewButton.text.toString()
}
