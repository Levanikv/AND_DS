package com.accor.designsystem.compose.textfield.transformations

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

/**
 * Visual transformation for formatting expiration dates in the format "MM/YY".
 * It automatically adds a slash after the second digit.
 */
@SuppressWarnings("MagicNumber")
internal class ExpirationDateVisualTransformation : VisualTransformation {

    override fun filter(text: AnnotatedString): TransformedText {
        val transformed = if (text.text.length < 2) {
            text
        } else {
            val expirationMonth = text.text.take(2)
            val expirationYear = text.text.substringAfter(expirationMonth)
            AnnotatedString("$expirationMonth/$expirationYear")
        }
        return TransformedText(transformed, ExpirationDateOffsetMapping())
    }

    private class ExpirationDateOffsetMapping : OffsetMapping {

        override fun originalToTransformed(offset: Int) =
            if (offset <= 1) offset
            else offset + 1

        override fun transformedToOriginal(offset: Int) =
            if (offset <= 2) offset
            else offset - 1
    }
}
