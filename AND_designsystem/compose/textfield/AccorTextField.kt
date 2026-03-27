@file:Suppress("ComplexMethod", "LongParameterList", "LongMethod")

package com.accor.designsystem.compose.textfield

import android.os.Build
import androidx.annotation.IntRange
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.ContentAlpha
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.LocalContentColor
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import com.accor.designsystem.BuildConfig
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineLow
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.iconbutton.AccorIconButtonDefaults
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.ButtonMode
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.DefaultMode
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.EmailMode
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.ExpirationDateMode
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.NumberMode
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.PasswordMode
import com.accor.designsystem.compose.textfield.AccorTextFieldMode.PhoneMode
import com.accor.designsystem.compose.textfield.AccorTextFieldState.ERROR
import com.accor.designsystem.compose.textfield.AccorTextFieldState.SUCCESS
import com.accor.designsystem.compose.textfield.transformations.ExpirationDateVisualTransformation
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.flipHorizontallyIfRtl
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import com.accor.translations.R

@Deprecated("Please use signature with AccorTextFieldModeWithState")
@Composable
fun AccorTextField(
    modifier: Modifier = Modifier,
    mode: AccorTextFieldMode,
    isEnabled: Boolean = true,
    label: String? = null,
    labelMaxLines: Int = Int.MAX_VALUE,
    placeholder: String? = null,
    helper: String? = null,
    helperTestTag: AccorTestTag? = null,
    @IntRange(from = 0L)
    counterMaxLength: Int? = null,
    counterTestTag: AccorTestTag? = null,
    state: AccorTextFieldState = AccorTextFieldState.DEFAULT,
    imeAction: ImeAction = ImeAction.Default,
    onImeActionClick: (() -> Boolean)? = null,
    testTag: String,
    backgroundColor: Color = Color.Transparent,
) {
    val shouldShowCounter = (counterMaxLength ?: -1) >= 0

    Column(modifier = modifier) {
        AccorTextField(
            modifier = Modifier
                .accorFillMaxWidth()
                .accorTestTag(type = AccorTestTag.Type.Input, component = testTag),
            isEnabled = isEnabled,
            maxLength = mode.maxLength,
            singleLine = mode.singleLine,
            minLines = mode.minLines,
            maxLines = mode.maxLines,
            label = label,
            labelMaxLines = labelMaxLines,
            placeholder = placeholder,
            state = state,
            mode = mode,
            imeAction = imeAction,
            onImeActionClick = onImeActionClick,
            backgroundColor = backgroundColor,
            testTagComponent = testTag,
        )
        if (!helper.isNullOrBlank() || shouldShowCounter) {
            Spacer(modifier = Modifier.height(4.dp))
        }
        Row(modifier = Modifier.accorFillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            if (!helper.isNullOrBlank()) {
                Spacer(modifier = Modifier.width(12.dp))
                AccorText(
                    modifier = Modifier
                        .weight(1F)
                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                    text = AccorTextValue.String(helper),
                    style = AccorTextStyle.Caption(color = AccorTextColor.Custom(state.getHelperColor())),
                    testTagComponent = helperTestTag?.component ?: "",
                )
            }
            if (!helper.isNullOrBlank() && shouldShowCounter) {
                Spacer(modifier = Modifier.width(8.dp))
            }
            if (shouldShowCounter) {
                AccorText(
                    modifier = Modifier
                        .weight(1F)
                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                    text = AccorTextValue.String(
                        value = stringResource(
                            R.string.accor_text_field_counter,
                            mode.value.text.length,
                            counterMaxLength ?: 0,
                        ),
                        textAlign = TextAlign.End,
                    ),
                    style = AccorTextStyle.Caption(
                        color = AccorTextColor.Custom(
                            state.getCounterColor(isCounterTooBig = mode.value.text.length > (counterMaxLength ?: 0))
                        ),
                    ),
                    testTagComponent = counterTestTag?.component ?: "",
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
        }
    }
}

@Composable
private fun AccorTextField(
    modifier: Modifier,
    isEnabled: Boolean,
    label: String?,
    labelMaxLines: Int,
    placeholder: String?,
    @IntRange(from = 0L)
    maxLength: Int,
    singleLine: Boolean,
    minLines: Int,
    maxLines: Int,
    state: AccorTextFieldState,
    mode: AccorTextFieldMode,
    imeAction: ImeAction,
    onImeActionClick: (() -> Boolean)?,
    backgroundColor: Color,
    testTagComponent: String,
) {
    val density = LocalDensity.current
    val keyboardController = LocalSoftwareKeyboardController.current
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var labelHeight by remember { mutableStateOf(0.dp) }

    CompositionLocalProvider(
        LocalTextSelectionColors provides TextSelectionColors(
            handleColor = state.getCursorColor(),
            backgroundColor = state.getCursorColor().copy(alpha = 0.4F),
        )
    ) {
        Box(
            modifier = modifier
                .accorFillMaxWidth()
                .height(IntrinsicSize.Min),
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .onlyIf(isProdFlavor() && Build.VERSION.SDK_INT < Build.VERSION_CODES.O && mode is PasswordMode) {
                        accorClearAndSetSemantics {}
                    },
                value = mode.value,
                onValueChange = { value ->
                    mode.onValueChange?.run { if (value.text.length <= maxLength) this(value) }
                },
                singleLine = singleLine,
                minLines = minLines,
                maxLines = maxLines,
                textStyle = LocalTextStyle.current.copy(color = Color.Unspecified),
                label = label?.takeIf { it.isNotBlank() }?.let {
                    {
                        AccorText(
                            modifier = Modifier.onSizeChanged {
                                labelHeight = max(labelHeight, density.run { it.height.toDp() })
                            },
                            text = AccorTextValue.String(
                                value = it,
                                maxLines = labelMaxLines,
                            ),
                            style = AccorTextStyle.Custom(LocalTextStyle.current),
                            testTagComponent = "${testTagComponent}Label",
                        )
                    }
                },
                placeholder = placeholder?.takeIf { it.isNotBlank() }?.let {
                    {
                        AccorText(
                            modifier = Modifier.onSizeChanged {
                                labelHeight = max(labelHeight, density.run { it.height.toDp() })
                            },
                            text = AccorTextValue.String(it),
                            style = AccorTextStyle.Custom(LocalTextStyle.current),
                            testTagComponent = "${testTagComponent}Placeholder",
                        )
                    }
                },
                visualTransformation = when {
                    mode is PasswordMode && !passwordVisible -> PasswordVisualTransformation()
                    mode is ExpirationDateMode -> ExpirationDateVisualTransformation()
                    else -> VisualTransformation.None
                },
                keyboardOptions = when (mode) {
                    is DefaultMode -> KeyboardOptions(imeAction = imeAction, capitalization = mode.capitalization)
                    is PasswordMode -> KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = imeAction)
                    is EmailMode -> KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = imeAction)
                    is PhoneMode -> KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = imeAction)
                    is NumberMode,
                    is ExpirationDateMode,
                        -> KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction)

                    is ButtonMode -> KeyboardOptions(imeAction = imeAction)
                },
                keyboardActions = KeyboardActions(
                    onDone = {
                        (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                            if (shouldHideKeyboard) keyboardController?.hide()
                        }
                    },
                    onGo = {
                        (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                            if (shouldHideKeyboard) keyboardController?.hide()
                        }
                    },
                    onNext = { defaultKeyboardAction(ImeAction.Next) },
                    onPrevious = { defaultKeyboardAction(ImeAction.Previous) },
                    onSearch = {
                        (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                            if (shouldHideKeyboard) keyboardController?.hide()
                        }
                    },
                    onSend = {
                        (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                            if (shouldHideKeyboard) keyboardController?.hide()
                        }
                    },
                ),
                trailingIcon = when (mode) {
                    is DefaultMode,
                    is EmailMode,
                    is PhoneMode,
                    is NumberMode,
                    is ExpirationDateMode,
                        -> if (isEnabled && mode.value.text.isNotEmpty()) {
                        {
                            AccorIconButton(
                                iconImageVector = Icons.Filled.Cancel,
                                iconContentDescription = null,
                                colors = AccorIconButtonDefaults.iconButtonColors(
                                    contentColor = LocalContentColor.current.copy(alpha = LocalContentAlpha.current)
                                ),
                                testTagComponent = "textFieldClear",
                                onClick = { mode.onValueChange?.invoke(TextFieldValue("")) },
                            )
                        }
                    } else {
                        null
                    }

                    is PasswordMode -> if (isEnabled) {
                        {
                            AccorIconButton(
                                iconImageVector = if (passwordVisible) Icons.Filled.VisibilityOff
                                else Icons.Filled.Visibility,
                                iconContentDescription = null,
                                colors = AccorIconButtonDefaults.iconButtonColors(
                                    contentColor = LocalContentColor.current.copy(alpha = LocalContentAlpha.current)
                                ),
                                testTagComponent = "textFieldTogglePasswordVisibility",
                                onClick = { passwordVisible = !passwordVisible },
                            )
                        }
                    } else {
                        null
                    }

                    is ButtonMode -> {
                        {
                            Icon(
                                modifier = Modifier.flipHorizontallyIfRtl(),
                                imageVector = Icons.Filled.ChevronRight,
                                contentDescription = null,
                                tint = OnSurfaceLow.copy(
                                    alpha = if (isEnabled) DefaultAlpha else ContentAlpha.disabled,
                                ),
                            )
                        }
                    }
                },
                enabled = isEnabled,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = LocalContentColor.current.copy(LocalContentAlpha.current),
                    unfocusedTextColor = LocalContentColor.current.copy(LocalContentAlpha.current),
                    disabledTextColor = LocalContentColor.current.copy(ContentAlpha.disabled),
                    focusedLabelColor = state.getFocusedLabelColor(),
                    unfocusedLabelColor = state.getUnfocusedLabelColor(),
                    disabledLabelColor = state.getDisabledLabelColor(),
                    focusedBorderColor = state.getFocusedBorderColor(),
                    unfocusedBorderColor = state.getUnfocusedBorderColor(),
                    disabledBorderColor = state.getDisabledBorderColor(),
                    cursorColor = state.getCursorColor(),
                    focusedPlaceholderColor = state.getFocusedPlaceholderColor(),
                    unfocusedPlaceholderColor = state.getUnfocusedPlaceholderColor(),
                    disabledPlaceholderColor = LocalContentColor.current.copy(LocalContentAlpha.current),
                    focusedContainerColor = backgroundColor,
                    disabledContainerColor = backgroundColor,
                    errorContainerColor = backgroundColor,
                    unfocusedContainerColor = backgroundColor,
                ),
            )
            if (mode is ButtonMode) {
                Spacer(
                    modifier = Modifier
                        .accorFillMaxSize()
                        .padding(top = labelHeight.div(CLICKABLE_SPACER_PADDING_TOP_DIV))
                        .clip(OutlinedTextFieldDefaults.shape)
                        .accorClickable(onClick = mode.onClick),
                )
            }
        }
    }
}

private fun isProdFlavor(): Boolean = BuildConfig.FLAVOR.contains(other = "prod", ignoreCase = true)

private const val CLICKABLE_SPACER_PADDING_TOP_DIV = 3

@AccorPreviews
@Composable
private fun DefaultPreview() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("")) }

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                counterMaxLength = 5,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                counterMaxLength = 5,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                placeholder = "Placeholder",
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Pays",
                placeholder = "Placeholder",
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                isEnabled = false,
                testTag = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun DefaultFilledPreview() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("Text")) }

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp)
        ) {
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                counterMaxLength = 5,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                counterMaxLength = 3,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 3,
                isEnabled = false,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                placeholder = "Placeholder",
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Pays",
                placeholder = "Placeholder",
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                isEnabled = false,
                testTag = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun ErrorPreview() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("")) }

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp)
        ) {
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                counterMaxLength = 5,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                counterMaxLength = 5,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                placeholder = "Placeholder",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Pays",
                placeholder = "Placeholder",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                isEnabled = false,
                state = ERROR,
                testTag = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun ErrorFilledPreview() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("Text")) }

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp)
        ) {
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                counterMaxLength = 5,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                counterMaxLength = 3,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 3,
                isEnabled = false,
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                placeholder = "Placeholder",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Pays",
                placeholder = "Placeholder",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                state = ERROR,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                isEnabled = false,
                state = ERROR,
                testTag = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SuccessPreview() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("")) }

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp)
        ) {
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                counterMaxLength = 5,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                counterMaxLength = 5,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                placeholder = "Placeholder",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Pays",
                placeholder = "Placeholder",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                isEnabled = false,
                state = SUCCESS,
                testTag = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SuccessFilledPreview() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("Text")) }

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp)
        ) {
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                counterMaxLength = 5,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label",
                helper = "Helper text",
                counterMaxLength = 3,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Label disabled",
                helper = "Helper text",
                counterMaxLength = 3,
                isEnabled = false,
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                placeholder = "Placeholder",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    value = textFieldValue,
                    onValueChange = { textFieldValue = it },
                ),
                label = "Pays",
                placeholder = "Placeholder",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                state = SUCCESS,
                testTag = "textField",
            )
            AccorTextField(
                mode = ButtonMode(
                    text = textFieldValue.text,
                    onClick = {},
                ),
                label = "Pays",
                isEnabled = false,
                state = SUCCESS,
                testTag = "textField",
            )
        }
    }
}

enum class AccorTextFieldState {

    DEFAULT,
    ERROR,
    SUCCESS;

    @Composable
    internal fun getFocusedLabelColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> AccorColor.NewColors.Link
    }

    @Composable
    internal fun getUnfocusedLabelColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)
    }

    @Composable
    internal fun getDisabledLabelColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger.copy(ContentAlpha.disabled)
        this == SUCCESS -> AccorColor.NewColors.Success.copy(ContentAlpha.disabled)
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.disabled)
    }

    @Composable
    internal fun getFocusedPlaceholderColor(): Color = MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)

    @Composable
    internal fun getUnfocusedPlaceholderColor(): Color = MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)

    @Composable
    internal fun getFocusedBorderColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> AccorColor.NewColors.Link
    }

    @Composable
    internal fun getUnfocusedBorderColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> getColor(light = OutlineLow, dark = OutlineHigh)
    }

    @Composable
    internal fun getDisabledBorderColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger.copy(ContentAlpha.disabled)
        this == SUCCESS -> AccorColor.NewColors.Success.copy(ContentAlpha.disabled)
        else -> getColor(light = OutlineLow, dark = OutlineHigh).copy(ContentAlpha.disabled)
    }

    @Composable
    internal fun getCursorColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> AccorColor.NewColors.Link
    }

    @Composable
    internal fun getHelperColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)
    }

    @Composable
    internal fun getCounterColor(isCounterTooBig: Boolean): Color = when {
        isCounterTooBig -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)
    }
}

sealed class AccorTextFieldMode(
    @IntRange(from = 0L)
    open val maxLength: Int = Int.MAX_VALUE,
    open val singleLine: Boolean = false,
    open val minLines: Int = 1,
    open val maxLines: Int = Int.MAX_VALUE,
    open val capitalization: KeyboardCapitalization = KeyboardCapitalization.None,
    open val value: TextFieldValue,
    open val onValueChange: ((value: TextFieldValue) -> Unit)?,
) {

    data class DefaultMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val singleLine: Boolean = false,
        override val minLines: Int = 1,
        override val maxLines: Int = Int.MAX_VALUE,
        override val capitalization: KeyboardCapitalization = KeyboardCapitalization.None,
        override val value: TextFieldValue,
        override val onValueChange: (value: TextFieldValue) -> Unit,
    ) : AccorTextFieldMode(singleLine = singleLine, value = value, onValueChange = onValueChange)

    data class PasswordMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val value: TextFieldValue,
        override val onValueChange: (value: TextFieldValue) -> Unit,
    ) : AccorTextFieldMode(maxLength = maxLength, singleLine = true, value = value, onValueChange = onValueChange)

    data class EmailMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val value: TextFieldValue,
        override val onValueChange: (value: TextFieldValue) -> Unit,
    ) : AccorTextFieldMode(maxLength = maxLength, singleLine = true, value = value, onValueChange = onValueChange)

    data class PhoneMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val value: TextFieldValue,
        override val onValueChange: (value: TextFieldValue) -> Unit,
    ) : AccorTextFieldMode(maxLength = maxLength, singleLine = true, value = value, onValueChange = onValueChange)

    data class NumberMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val value: TextFieldValue,
        override val onValueChange: (value: TextFieldValue) -> Unit,
    ) : AccorTextFieldMode(maxLength = maxLength, singleLine = true, value = value, onValueChange = onValueChange)

    data class ExpirationDateMode(
        override val value: TextFieldValue,
        override val onValueChange: (value: TextFieldValue) -> Unit,
    ) : AccorTextFieldMode(maxLength = 4, singleLine = true, value = value, onValueChange = onValueChange)

    data class ButtonMode(
        val text: String,
        val onClick: () -> Unit,
    ) : AccorTextFieldMode(singleLine = true, value = TextFieldValue(text = text), onValueChange = null)
}
