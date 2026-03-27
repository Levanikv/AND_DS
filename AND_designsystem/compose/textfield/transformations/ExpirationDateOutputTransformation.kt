package com.accor.designsystem.compose.textfield.transformations

import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.foundation.text.input.insert

/**
 * Output transformation for formatting expiration dates in the format "MM/YY".
 * It automatically adds a slash after the second digit.
 */
internal class ExpirationDateOutputTransformation : OutputTransformation {

    override fun TextFieldBuffer.transformOutput() {
        val text = asCharSequence().toString()
        if (text.length >= 2) insert(2, "/")
    }
}
