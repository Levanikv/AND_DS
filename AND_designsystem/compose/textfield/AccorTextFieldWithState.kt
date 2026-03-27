@file:Suppress("ComplexMethod", "LongParameterList", "LongMethod")

package com.accor.designsystem.compose.textfield

import android.os.Build
import androidx.annotation.IntRange
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.ContentAlpha
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.SecureTextField
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.accor.designsystem.BuildConfig
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceMid
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineHigh
import com.accor.designsystem.compose.AccorColor.NewColors.OutlineLow
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerHigh
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography.body2
import com.accor.designsystem.compose.AccorTypography.captionStrong
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.iconbutton.AccorIconButton
import com.accor.designsystem.compose.iconbutton.AccorIconButtonDefaults
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.textfield.AccorTextFieldModeWithState.DefaultMode
import com.accor.designsystem.compose.textfield.AccorTextFieldModeWithState.EmailMode
import com.accor.designsystem.compose.textfield.AccorTextFieldModeWithState.ExpirationDateMode
import com.accor.designsystem.compose.textfield.AccorTextFieldModeWithState.NumberMode
import com.accor.designsystem.compose.textfield.AccorTextFieldModeWithState.PasswordMode
import com.accor.designsystem.compose.textfield.AccorTextFieldModeWithState.PhoneMode
import com.accor.designsystem.compose.textfield.AccorTextFieldStateWithState.ERROR
import com.accor.designsystem.compose.textfield.AccorTextFieldStateWithState.SUCCESS
import com.accor.designsystem.compose.textfield.transformations.ExpirationDateOutputTransformation
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import com.accor.translations.R

@Composable
fun AccorTextField(
    modifier: Modifier = Modifier,
    mode: AccorTextFieldModeWithState,
    backgroundMode: AccorTextFieldBackgroundModeWithState = AccorTextFieldBackgroundModeWithState.Default,
    isEnabled: Boolean = true,
    label: String,
    labelMaxLines: Int = Int.MAX_VALUE,
    placeholderMode: AccorTextFieldPlaceholderModeWithState,
    helper: String? = null,
    @IntRange(from = 0L)
    counterMaxLength: Int? = null,
    leadingIcon: ImageVector? = null,
    state: AccorTextFieldStateWithState = AccorTextFieldStateWithState.DEFAULT,
    imeAction: ImeAction = ImeAction.Default,
    onImeActionClick: (() -> Boolean)? = null,
    testTagComponent: String,
) {
    LaunchedEffect(mode.state) {
        snapshotFlow { mode.state.text.toString() }.collect { mode.onValueChange?.invoke(it) }
    }

    AccorTextField(
        modifier = modifier,
        mode = mode,
        backgroundMode = backgroundMode,
        isEnabled = isEnabled,
        maxLength = mode.maxLength,
        minLines = mode.minLines,
        maxLines = mode.maxLines,
        label = label,
        labelMaxLines = labelMaxLines,
        placeholderMode = placeholderMode,
        helper = helper,
        counterMaxLength = counterMaxLength,
        state = state,
        imeAction = imeAction,
        onImeActionClick = onImeActionClick,
        testTagComponent = testTagComponent,
        leadingIcon = leadingIcon,
    )
}

@Composable
private fun AccorTextField(
    modifier: Modifier = Modifier,
    mode: AccorTextFieldModeWithState,
    backgroundMode: AccorTextFieldBackgroundModeWithState,
    isEnabled: Boolean,
    label: String,
    labelMaxLines: Int,
    placeholderMode: AccorTextFieldPlaceholderModeWithState,
    helper: String?,
    @IntRange(from = 0L)
    counterMaxLength: Int?,
    @IntRange(from = 0L)
    maxLength: Int,
    minLines: Int,
    maxLines: Int,
    state: AccorTextFieldStateWithState,
    imeAction: ImeAction,
    onImeActionClick: (() -> Boolean)?,
    leadingIcon: ImageVector?,
    testTagComponent: String,
) {
    val density = LocalDensity.current
    val keyboardController = LocalSoftwareKeyboardController.current
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    val shouldShowCounter = (counterMaxLength ?: -1) >= 0
    val interactionSource = remember { MutableInteractionSource() }
    val isInteractionSourceFocused by interactionSource.collectIsFocusedAsState()
    val borderCornerRadius = 8.dp
    val borderColor = when {
        isInteractionSourceFocused -> state.getFocusedBorderColor()
        else -> state.getUnfocusedBorderColor()
    }
    var helperAndCounterHeight by remember { mutableStateOf(0.dp) }
    val borderInsetBottom = if (!helper.isNullOrBlank() || counterMaxLength != null) {
        helperAndCounterHeight + 4.dp
    } else {
        0.dp
    }
    val placeholder = placeholderMode.getPlaceholder()
    val counterContentDescription = stringResource(
        R.string.common_stepper_accessibility,
        mode.state.text.length,
        counterMaxLength ?: 0,
    )
    val placeholderTextFieldState = rememberTextFieldState(placeholder)

    LaunchedEffect(placeholderTextFieldState) {
        snapshotFlow { placeholderTextFieldState.text.toString() }.collect {
            if (it != placeholder) {
                mode.state.setTextAndPlaceCursorAtEnd(it)
                placeholderTextFieldState.setTextAndPlaceCursorAtEnd(placeholder)
            }
        }
    }

    CompositionLocalProvider(
        LocalTextSelectionColors provides TextSelectionColors(
            handleColor = state.getCursorColor(),
            backgroundColor = state.getCursorColor().copy(alpha = 0.4F),
        ),
    ) {
        if (mode is PasswordMode) {
            SecureTextField(
                modifier = modifier
                    .defaultMinSize(minHeight = TextFieldDefaults.MinHeight + borderInsetBottom)
                    .accorTestTag(type = AccorTestTag.Type.Input, component = testTagComponent)
                    .onlyIf(isProdFlavor() && Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                        accorClearAndSetSemantics {}
                    }
                    .drawWithContent {
                        drawContent()
                        inset(left = 0F, top = 0F, right = 0F, bottom = borderInsetBottom.toPx()) {
                            drawRoundRect(
                                color = borderColor,
                                cornerRadius = CornerRadius(borderCornerRadius.toPx()),
                                style = Stroke(width = 1.dp.toPx()),
                            )
                        }
                    },
                state = when {
                    isInteractionSourceFocused -> mode.state
                    mode.state.text.isNotEmpty() -> mode.state
                    else -> placeholderTextFieldState
                },
                shape = RoundedCornerShape(borderCornerRadius),
                textStyle = body2,
                label = {
                    AccorText(
                        text = AccorTextValue.String(value = label, maxLines = labelMaxLines),
                        style = AccorTextStyle.Custom(captionStrong),
                        testTagComponent = "${testTagComponent}Label",
                    )
                },
                placeholder = {
                    AccorText(
                        text = AccorTextValue.String(placeholderMode.getPlaceholder()),
                        style = AccorTextStyle.Custom(body2),
                        testTagComponent = "${testTagComponent}Placeholder",
                    )
                },
                inputTransformation = InputTransformation.maxLength(maxLength = maxLength),
                textObfuscationMode = if (
                    passwordVisible || (!isInteractionSourceFocused && mode.state.text.isEmpty())
                ) {
                    TextObfuscationMode.Visible
                } else {
                    TextObfuscationMode.RevealLastTyped
                },
                keyboardOptions = KeyboardOptions(
                    autoCorrectEnabled = false,
                    keyboardType = KeyboardType.Password,
                    imeAction = imeAction,
                ),
                onKeyboardAction = { performDefaultAction ->
                    when (imeAction) {
                        ImeAction.Go -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        ImeAction.Search -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        ImeAction.Send -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        ImeAction.Done -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        else -> performDefaultAction()
                    }
                },
                leadingIcon = leadingIcon?.let {
                    {
                        AccorIcon(
                            modifier = Modifier.size(24.dp),
                            imageVector = leadingIcon,
                            contentDescription = null,
                            tint = AccorColor.NewColors.Primary,
                            testTagComponent = "welcomeIcon",
                        )
                    }
                },
                trailingIcon = if (isEnabled && mode.state.text.isNotEmpty()) {
                    {
                        AccorIconButton(
                            iconImageVector = if (passwordVisible) Icons.Filled.VisibilityOff
                            else Icons.Filled.Visibility,
                            iconContentDescription = null,
                            colors = AccorIconButtonDefaults.iconButtonColors(
                                contentColor = LocalContentColor.current.copy(alpha = LocalContentAlpha.current),
                            ),
                            testTagComponent = "${testTagComponent}TogglePasswordVisibility",
                            onClick = { passwordVisible = !passwordVisible },
                        )
                    }
                } else {
                    null
                },
                enabled = isEnabled,
                interactionSource = interactionSource,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = OnSurfaceMid,
                    unfocusedTextColor = when {
                        mode.state.text.isNotEmpty() -> OnSurfaceMid
                        else -> OnSurfaceLow
                    },
                    disabledTextColor = LocalContentColor.current.copy(ContentAlpha.disabled),
                    focusedLabelColor = state.getFocusedLabelColor(),
                    unfocusedLabelColor = state.getUnfocusedLabelColor(),
                    disabledLabelColor = state.getDisabledLabelColor(),
                    cursorColor = state.getCursorColor(),
                    focusedPlaceholderColor = state.getFocusedPlaceholderColor(),
                    unfocusedPlaceholderColor = state.getUnfocusedPlaceholderColor(),
                    disabledPlaceholderColor = LocalContentColor.current.copy(LocalContentAlpha.current),
                    focusedContainerColor = backgroundMode.getColor(),
                    disabledContainerColor = backgroundMode.getColor(),
                    errorContainerColor = backgroundMode.getColor(),
                    unfocusedContainerColor = backgroundMode.getColor(),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                ),
                supportingText = if (!helper.isNullOrBlank() || counterMaxLength != null) {
                    {
                        Row(
                            modifier = Modifier
                                .accorFillMaxWidth()
                                .onSizeChanged { helperAndCounterHeight = density.run { it.height.toDp() } },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (!helper.isNullOrBlank()) {
                                AccorText(
                                    modifier = Modifier
                                        .weight(1F)
                                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                                    text = AccorTextValue.String(helper),
                                    style = AccorTextStyle.Caption(
                                        color = AccorTextColor.Custom(
                                            if (isInteractionSourceFocused) state.getFocusedHelperColor()
                                            else state.getUnfocusedHelperColor(),
                                        ),
                                    ),
                                    testTagComponent = "${testTagComponent}Helper",
                                )
                            }
                            if (shouldShowCounter) {
                                AccorText(
                                    modifier = Modifier
                                        .onlyIf(helper.isNullOrBlank()) {
                                            weight(1F)
                                        }
                                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled)
                                        .semantics {
                                            contentDescription = counterContentDescription
                                            liveRegion = LiveRegionMode.Polite
                                        },
                                    text = AccorTextValue.String(
                                        value = stringResource(
                                            R.string.accor_text_field_counter,
                                            mode.state.text.length,
                                            counterMaxLength ?: 0,
                                        ),
                                        textAlign = TextAlign.End,
                                    ),
                                    style = AccorTextStyle.Caption(
                                        color = AccorTextColor.Custom(
                                            color = if (isInteractionSourceFocused) {
                                                state.getFocusedCounterColor(
                                                    isCounterTooBig = mode.state.text.length > (counterMaxLength ?: 0),
                                                )
                                            } else {
                                                state.getUnfocusedCounterColor(
                                                    isCounterTooBig = mode.state.text.length > (counterMaxLength ?: 0),
                                                )
                                            },
                                        ),
                                    ),
                                    testTagComponent = "${testTagComponent}Counter",
                                )
                            }
                        }
                    }
                } else {
                    null
                },
                isError = state == ERROR,
            )
        } else {
            TextField(
                modifier = modifier
                    .defaultMinSize(minHeight = TextFieldDefaults.MinHeight + borderInsetBottom)
                    .accorTestTag(type = AccorTestTag.Type.Input, component = testTagComponent)
                    .drawWithContent {
                        drawContent()
                        inset(left = 0F, top = 0F, right = 0F, bottom = borderInsetBottom.toPx()) {
                            drawRoundRect(
                                color = borderColor,
                                cornerRadius = CornerRadius(borderCornerRadius.toPx()),
                                style = Stroke(width = 1.dp.toPx()),
                            )
                        }
                    },
                state = when {
                    isInteractionSourceFocused -> mode.state
                    mode.state.text.isNotEmpty() -> mode.state
                    else -> placeholderTextFieldState
                },
                lineLimits = if (minLines == 1 && maxLines == 1) TextFieldLineLimits.SingleLine
                else TextFieldLineLimits.MultiLine(minHeightInLines = minLines, maxHeightInLines = maxLines),
                shape = RoundedCornerShape(borderCornerRadius),
                textStyle = body2,
                label = {
                    AccorText(
                        text = AccorTextValue.String(value = label, maxLines = labelMaxLines),
                        style = AccorTextStyle.Custom(captionStrong),
                        testTagComponent = "${testTagComponent}Label",
                    )
                },
                placeholder = {
                    AccorText(
                        text = AccorTextValue.String(placeholderMode.getPlaceholder()),
                        style = AccorTextStyle.Custom(body2),
                        testTagComponent = "${testTagComponent}Placeholder",
                    )
                },
                keyboardOptions = when (mode) {
                    is DefaultMode -> KeyboardOptions(imeAction = imeAction, capitalization = mode.capitalization)
                    is EmailMode -> KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = imeAction)
                    is PhoneMode -> KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = imeAction)
                    is NumberMode,
                    is ExpirationDateMode,
                        -> KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction)
                },
                inputTransformation = InputTransformation.maxLength(maxLength = maxLength),
                outputTransformation = if (
                    mode is ExpirationDateMode && (isInteractionSourceFocused || mode.state.text.isNotEmpty())
                ) {
                    ExpirationDateOutputTransformation()
                } else {
                    null
                },
                onKeyboardAction = { performDefaultAction ->
                    when (imeAction) {
                        ImeAction.Go -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        ImeAction.Search -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        ImeAction.Send -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        ImeAction.Done -> {
                            (onImeActionClick?.invoke() ?: true).let { shouldHideKeyboard ->
                                if (shouldHideKeyboard) keyboardController?.hide()
                            }
                        }

                        else -> performDefaultAction()
                    }
                },
                leadingIcon = leadingIcon?.let {
                    {
                        AccorIcon(
                            modifier = Modifier.size(24.dp),
                            imageVector = leadingIcon,
                            contentDescription = null,
                            tint = AccorColor.NewColors.Primary,
                            testTagComponent = "welcomeIcon",
                        )
                    }
                },
                trailingIcon = when (mode) {
                    is DefaultMode,
                    is EmailMode,
                    is PhoneMode,
                    is NumberMode,
                    is ExpirationDateMode,
                        -> if (isInteractionSourceFocused && isEnabled && mode.state.text.isNotEmpty()) {
                        {
                            AccorIconButton(
                                iconImageVector = Icons.Filled.Cancel,
                                iconContentDescription = null,
                                colors = AccorIconButtonDefaults.iconButtonColors(
                                    contentColor = LocalContentColor.current.copy(alpha = LocalContentAlpha.current),
                                ),
                                testTagComponent = "${testTagComponent}Clear",
                                onClick = { mode.state.clearText() },
                            )
                        }
                    } else {
                        null
                    }

                    else -> null
                },
                enabled = isEnabled,
                interactionSource = interactionSource,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = OnSurfaceMid,
                    unfocusedTextColor = when {
                        mode.state.text.isNotEmpty() -> OnSurfaceMid
                        else -> OnSurfaceLow
                    },
                    disabledTextColor = LocalContentColor.current.copy(ContentAlpha.disabled),
                    focusedLabelColor = state.getFocusedLabelColor(),
                    unfocusedLabelColor = state.getUnfocusedLabelColor(),
                    disabledLabelColor = state.getDisabledLabelColor(),
                    cursorColor = state.getCursorColor(),
                    focusedPlaceholderColor = state.getFocusedPlaceholderColor(),
                    unfocusedPlaceholderColor = state.getUnfocusedPlaceholderColor(),
                    disabledPlaceholderColor = LocalContentColor.current.copy(LocalContentAlpha.current),
                    focusedContainerColor = backgroundMode.getColor(),
                    disabledContainerColor = backgroundMode.getColor(),
                    errorContainerColor = backgroundMode.getColor(),
                    unfocusedContainerColor = backgroundMode.getColor(),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                ),
                supportingText = if (!helper.isNullOrBlank() || counterMaxLength != null) {
                    {
                        Row(
                            modifier = Modifier
                                .accorFillMaxWidth()
                                .onSizeChanged { helperAndCounterHeight = density.run { it.height.toDp() } },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (!helper.isNullOrBlank()) {
                                AccorText(
                                    modifier = Modifier
                                        .weight(1F)
                                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                                    text = AccorTextValue.String(helper),
                                    style = AccorTextStyle.Caption(
                                        color = AccorTextColor.Custom(
                                            if (isInteractionSourceFocused) state.getFocusedHelperColor()
                                            else state.getUnfocusedHelperColor(),
                                        ),
                                    ),
                                    testTagComponent = "${testTagComponent}Helper",
                                )
                            }
                            if (shouldShowCounter) {
                                AccorText(
                                    modifier = Modifier
                                        .onlyIf(helper.isNullOrBlank()) {
                                            weight(1F)
                                        }
                                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled)
                                        .semantics {
                                            contentDescription = counterContentDescription
                                            liveRegion = LiveRegionMode.Polite
                                        },
                                    text = AccorTextValue.String(
                                        value = stringResource(
                                            R.string.accor_text_field_counter,
                                            mode.state.text.length,
                                            counterMaxLength ?: 0,
                                        ),
                                        textAlign = TextAlign.End,
                                    ),
                                    style = AccorTextStyle.Caption(
                                        color = AccorTextColor.Custom(
                                            color = if (isInteractionSourceFocused) {
                                                state.getFocusedCounterColor(
                                                    isCounterTooBig = mode.state.text.length > (counterMaxLength ?: 0),
                                                )
                                            } else {
                                                state.getUnfocusedCounterColor(
                                                    isCounterTooBig = mode.state.text.length > (counterMaxLength ?: 0),
                                                )
                                            },
                                        ),
                                    ),
                                    testTagComponent = "${testTagComponent}Counter",
                                )
                            }
                        }
                    }
                } else {
                    null
                },
                isError = state == ERROR,
            )
        }
    }
}

sealed interface AccorTextFieldPlaceholderModeWithState {

    data object Mandatory : AccorTextFieldPlaceholderModeWithState

    data object Optional : AccorTextFieldPlaceholderModeWithState

    data class Custom(val text: String) : AccorTextFieldPlaceholderModeWithState

    @Composable
    fun getPlaceholder(): String = when (this) {
        is Mandatory -> stringResource(R.string.common_mandatory)
        is Optional -> stringResource(R.string.common_optional)
        is Custom -> text
    }
}

sealed interface AccorTextFieldBackgroundModeWithState {

    data object Default : AccorTextFieldBackgroundModeWithState

    data class Custom(val color: Color) : AccorTextFieldBackgroundModeWithState

    @Composable
    fun getColor(): Color = when (this) {
        is Default -> SurfaceContainerHigh
        is Custom -> color
    }
}

enum class AccorTextFieldStateWithState {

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
        else -> OnSurfaceHigh
    }

    @Composable
    internal fun getDisabledLabelColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger.copy(ContentAlpha.disabled)
        this == SUCCESS -> AccorColor.NewColors.Success.copy(ContentAlpha.disabled)
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.disabled)
    }

    @Composable
    internal fun getFocusedPlaceholderColor(): Color = OnSurfaceLow

    @Composable
    internal fun getUnfocusedPlaceholderColor(): Color = OnSurfaceLow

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
        else -> Color.Transparent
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
    internal fun getFocusedHelperColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> AccorColor.NewColors.Link
    }

    @Composable
    internal fun getUnfocusedHelperColor(): Color = when {
        this == ERROR -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)
    }

    @Composable
    internal fun getFocusedCounterColor(isCounterTooBig: Boolean): Color = when {
        isCounterTooBig -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> AccorColor.NewColors.Link
    }

    @Composable
    internal fun getUnfocusedCounterColor(isCounterTooBig: Boolean): Color = when {
        isCounterTooBig -> AccorColor.NewColors.Danger
        this == SUCCESS -> AccorColor.NewColors.Success
        else -> MaterialTheme.colors.onSurface.copy(ContentAlpha.medium)
    }
}

sealed class AccorTextFieldModeWithState(
    @IntRange(from = 0L)
    open val maxLength: Int = Int.MAX_VALUE,
    open val minLines: Int = 1,
    open val maxLines: Int = Int.MAX_VALUE,
    open val capitalization: KeyboardCapitalization = KeyboardCapitalization.None,
    open val state: TextFieldState,
    open val onValueChange: ((value: String) -> Unit)? = null,
) {

    data class DefaultMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val minLines: Int = 1,
        override val maxLines: Int = Int.MAX_VALUE,
        override val capitalization: KeyboardCapitalization = KeyboardCapitalization.None,
        override val state: TextFieldState,
        override val onValueChange: ((value: String) -> Unit)? = null,
    ) : AccorTextFieldModeWithState(
        maxLength = maxLength,
        minLines = minLines,
        maxLines = 1,
        capitalization = capitalization,
        state = state,
        onValueChange = onValueChange,
    )

    data class PasswordMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val state: TextFieldState,
        override val onValueChange: ((value: String) -> Unit)? = null,
    ) : AccorTextFieldModeWithState(
        maxLength = maxLength,
        minLines = 1,
        maxLines = 1,
        state = state,
        onValueChange = onValueChange,
    )

    data class EmailMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val state: TextFieldState,
        override val onValueChange: ((value: String) -> Unit)? = null,
    ) : AccorTextFieldModeWithState(
        maxLength = maxLength,
        minLines = 1,
        maxLines = 1,
        state = state,
        onValueChange = onValueChange,
    )

    data class PhoneMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val state: TextFieldState,
        override val onValueChange: ((value: String) -> Unit)? = null,
    ) : AccorTextFieldModeWithState(
        maxLength = maxLength,
        minLines = 1,
        maxLines = 1,
        state = state,
        onValueChange = onValueChange,
    )

    data class NumberMode(
        @IntRange(from = 0L)
        override val maxLength: Int = Int.MAX_VALUE,
        override val state: TextFieldState,
        override val onValueChange: ((value: String) -> Unit)? = null,
    ) : AccorTextFieldModeWithState(
        maxLength = maxLength,
        minLines = 1,
        maxLines = 1,
        state = state,
        onValueChange = onValueChange,
    )

    data class ExpirationDateMode(
        override val state: TextFieldState,
        override val onValueChange: ((value: String) -> Unit)? = null,
    ) : AccorTextFieldModeWithState(
        maxLength = 4,
        minLines = 1,
        maxLines = 1,
        state = state,
        onValueChange = onValueChange,
    )
}

private fun isProdFlavor(): Boolean = BuildConfig.FLAVOR.contains(other = "prod", ignoreCase = true)

@AccorPreviews
@Composable
private fun DefaultPreview() {
    val textFieldState = rememberTextFieldState()

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                counterMaxLength = 5,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Pays",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                testTagComponent = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun DefaultFilledPreview() {
    val textFieldState = rememberTextFieldState("Text")

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                counterMaxLength = 5,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 3,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 3,
                isEnabled = false,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Pays",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                testTagComponent = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun ErrorPreview() {
    val textFieldState = rememberTextFieldState()

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                counterMaxLength = 5,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Pays",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = ERROR,
                testTagComponent = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun ErrorFilledPreview() {
    val textFieldState = rememberTextFieldState("Text")

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                counterMaxLength = 5,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 3,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 3,
                isEnabled = false,
                state = ERROR,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Pays",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = ERROR,
                testTagComponent = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SuccessPreview() {
    val textFieldState = rememberTextFieldState()

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                counterMaxLength = 5,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Pays",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = SUCCESS,
                testTagComponent = "textField",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SuccessFilledPreview() {
    val textFieldState = rememberTextFieldState("Text")

    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                counterMaxLength = 5,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 3,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 5,
                isEnabled = false,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Label disabled",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                helper = "Helper text",
                counterMaxLength = 3,
                isEnabled = false,
                state = SUCCESS,
                testTagComponent = "textField",
            )
            AccorTextField(
                mode = DefaultMode(
                    state = textFieldState,
                ),
                label = "Pays",
                placeholderMode = AccorTextFieldPlaceholderModeWithState.Mandatory,
                state = SUCCESS,
                testTagComponent = "textField",
            )
        }
    }
}
