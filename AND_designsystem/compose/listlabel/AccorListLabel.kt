@file:Suppress("LongParameterList", "LongMethod", "TooManyFunctions", "ForbiddenMergeDescendants")
// TODO DAPP-50559 Remove ForbiddenMergeDescendants
package com.accor.designsystem.compose.listlabel

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Indication
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ContentAlpha
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Lock
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.DefaultAlpha
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor.NewColors.Danger
import com.accor.designsystem.compose.AccorColor.NewColors.Link
import com.accor.designsystem.compose.AccorColor.NewColors.Loyalty
import com.accor.designsystem.compose.AccorColor.NewColors.LoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.Primary
import com.accor.designsystem.compose.AccorColor.NewColors.Success
import com.accor.designsystem.compose.AccorColor.NewColors.Warning
import com.accor.designsystem.compose.AccorColor.getColor
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.checkbox.AccorCheckbox
import com.accor.designsystem.compose.divider.AccorDividerHorizontal
import com.accor.designsystem.compose.dropdownmenu.AccorDropdownMenu
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryIcon
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryImage
import com.accor.designsystem.compose.listlabel.AccorListLabelImage.AccorListLabelPrimaryImage.AccorListLabelPrimaryImageMode
import com.accor.designsystem.compose.listlabel.AccorListLabelPrimaryIconMode.DEFAULT_BIG
import com.accor.designsystem.compose.listlabel.AccorListLabelPrimaryIconMode.DEFAULT_BIG_LARGE
import com.accor.designsystem.compose.listlabel.AccorListLabelPrimaryIconMode.DEFAULT_SMALL
import com.accor.designsystem.compose.listlabel.AccorListLabelPrimaryIconMode.WITH_BACKGROUND
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.modifier.placeholder.AccorPlaceholderMode
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag.Type
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.radiobutton.AccorRadioButton
import com.accor.designsystem.compose.switches.AccorSwitch
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.text.isNullOrBlank
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.animateTextStyleAsState
import com.accor.designsystem.compose.utils.flipHorizontallyIfRtl
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.accor.LogoAccorAllRectangle
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility

@Composable
fun AccorListLabel(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue? = null,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryTextContentDescription: CharSequence? = null,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
    onClickLabel: String? = stringResource(com.accor.translations.R.string.common_see_more_accessibility),
    onClick: (() -> Unit)? = null,
    enableClickableIndicator: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    indication: Indication? = LocalIndication.current,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                onClick?.let {
                    accorClickable(
                        onClick = onClick,
                        enabled = isEnabled,
                        role = Role.Button,
                        indication = indication,
                        interactionSource = interactionSource,
                        onClickLabel = onClickLabel,
                    )
                } ?: this
            }
            .onlyIf(onClick == null) {
                semantics(mergeDescendants = true) {}
            },
        primaryText = primaryText,
        primaryTextStyle = primaryTextStyle,
        primaryTextContentDescription = primaryTextContentDescription,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        leftContent = if (primaryImage != null) {
            {
                when (primaryImage) {
                    is AccorListLabelPrimaryIcon -> LeftIconContent(
                        primaryIcon = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )

                    is AccorListLabelPrimaryImage -> LeftPainterContent(
                        image = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )
                }
            }
        } else {
            null
        },
        rightContent = if (onClick != null && !hasPlaceholder && enableClickableIndicator) {
            {
                AccorIcon(
                    modifier = Modifier.flipHorizontallyIfRtl(),
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = OnSurfaceLow.copy(alpha = if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                    testTagComponent = "${testTagComponent}Arrow",
                )
            }
        } else {
            null
        },
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        testTagComponent = testTagComponent,
    )
}

@Composable
fun AccorListLabel(
    modifier: Modifier = Modifier,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
    onClickLabel: String? = stringResource(com.accor.translations.R.string.common_see_more_accessibility),
    onClick: (() -> Unit)? = null,
    enableClickableIndicator: Boolean = true,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    indication: Indication? = LocalIndication.current,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                onClick?.let {
                    accorClickable(
                        onClick = onClick,
                        enabled = isEnabled,
                        role = Role.Button,
                        indication = indication,
                        interactionSource = interactionSource,
                        onClickLabel = onClickLabel,
                    )
                } ?: this
            }
            .onlyIf(onClick == null) {
                semantics(mergeDescendants = true) {}
            },
        primaryText = null,
        primaryTextStyle = AccorTextStyle.Subtitle,
        primaryTextContentDescription = null,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        rightContent = if (onClick != null && !hasPlaceholder && enableClickableIndicator) {
            {
                AccorIcon(
                    modifier = Modifier.flipHorizontallyIfRtl(),
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = OnSurfaceLow.copy(alpha = if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                    testTagComponent = "${testTagComponent}Arrow",
                )
            }
        } else {
            null
        },
        testTagComponent = testTagComponent,
    )
}

@Composable
fun AccorListLabelDropDownMenu(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryTextContentDescription: CharSequence? = null,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
    isDropDownMenuExpanded: Boolean,
    dropDownMenuContent: @Composable ColumnScope.() -> Unit,
    onDismiss: () -> Unit,
    onClick: () -> Unit,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                accorClickable(onClick = onClick, enabled = isEnabled, role = Role.DropdownList)
            },
        primaryText = primaryText,
        primaryTextStyle = primaryTextStyle,
        primaryTextContentDescription = primaryTextContentDescription,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        leftContent = if (primaryImage != null) {
            {
                when (primaryImage) {
                    is AccorListLabelPrimaryIcon -> LeftIconContent(
                        primaryIcon = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )

                    is AccorListLabelPrimaryImage -> LeftPainterContent(
                        image = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )
                }
            }
        } else {
            null
        },
        rightContent = if (!hasPlaceholder) {
            {
                Box {
                    AccorIcon(
                        imageVector = Icons.Filled.KeyboardArrowDown,
                        contentDescription = null,
                        tint = OnSurfaceLow.copy(alpha = if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                        testTagComponent = "${testTagComponent}DropDownMenuArrow",
                    )
                    AccorDropdownMenu(
                        expanded = isDropDownMenuExpanded,
                        onDismissRequest = onDismiss,
                        content = dropDownMenuContent,
                    )
                }
            }
        } else {
            null
        },
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        testTagComponent = testTagComponent,
    )
}

@Composable
fun AccorListLabelSwitch(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryTextContentDescription: CharSequence? = null,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    isChecked: Boolean,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
    onCheckedChange: (Boolean) -> Unit,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                toggleable(
                    value = isChecked,
                    onValueChange = onCheckedChange,
                    enabled = isEnabled,
                    role = Role.Switch,
                )
            },
        primaryText = primaryText,
        primaryTextStyle = primaryTextStyle,
        primaryTextContentDescription = primaryTextContentDescription,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        leftContent = if (primaryImage != null) {
            {
                when (primaryImage) {
                    is AccorListLabelPrimaryIcon -> LeftIconContent(
                        primaryIcon = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )

                    is AccorListLabelPrimaryImage -> LeftPainterContent(
                        image = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )
                }
            }
        } else {
            null
        },
        rightContent = {
            AccorSwitch(
                modifier = Modifier
                    .accorHideFromAccessibility()
                    .accorPlaceholder(
                        isVisible = hasPlaceholder,
                        mode = AccorPlaceholderMode.Default(
                            shape = AccorShapes.placeholderRound,
                            padding = PaddingValues(vertical = 14.dp),
                        ),
                    ),
                isChecked = isChecked,
                onCheckedChange = onCheckedChange,
                isEnabled = isEnabled,
                testTagComponent = testTagComponent,
            )
        },
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        testTagComponent = testTagComponent,
    )
}

@Composable
fun AccorListLabelRadioButton(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryTextContentDescription: CharSequence? = null,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    isSelected: Boolean,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
    onClick: () -> Unit,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                selectable(
                    selected = isSelected,
                    onClick = onClick,
                    enabled = isEnabled,
                    role = Role.RadioButton,
                )
            },
        primaryText = primaryText,
        primaryTextStyle = primaryTextStyle,
        primaryTextContentDescription = primaryTextContentDescription,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        leftContent = if (primaryImage != null) {
            {
                when (primaryImage) {
                    is AccorListLabelPrimaryIcon -> LeftIconContent(
                        primaryIcon = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )

                    is AccorListLabelPrimaryImage -> LeftPainterContent(
                        image = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )
                }
            }
        } else {
            null
        },
        rightContent = {
            if (!hasPlaceholder) {
                AccorRadioButton(
                    modifier = Modifier.accorHideFromAccessibility(),
                    isEnabled = isEnabled,
                    isSelected = isSelected,
                    onClick = onClick,
                    testTagComponent = testTagComponent,
                )
            } else {
                Spacer(
                    modifier = Modifier
                        .size(24.dp)
                        .accorPlaceholder(
                            isVisible = true,
                            mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRound),
                        ),
                )
            }
        },
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        testTagComponent = testTagComponent,
    )
}

@Composable
fun AccorListLabelCheckbox(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryTextContentDescription: CharSequence? = null,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    isChecked: Boolean,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
    onCheckedChange: (Boolean) -> Unit,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                toggleable(
                    value = isChecked,
                    onValueChange = onCheckedChange,
                    enabled = isEnabled,
                    role = Role.Checkbox,
                )
            },
        primaryText = primaryText,
        primaryTextStyle = primaryTextStyle,
        primaryTextContentDescription = primaryTextContentDescription,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        leftContent = if (primaryImage != null) {
            {
                when (primaryImage) {
                    is AccorListLabelPrimaryIcon -> LeftIconContent(
                        primaryIcon = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )

                    is AccorListLabelPrimaryImage -> LeftPainterContent(
                        image = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )
                }
            }
        } else {
            null
        },
        rightContent = {
            AccorCheckbox(
                modifier = Modifier
                    .accorHideFromAccessibility()
                    .accorPlaceholder(hasPlaceholder),
                isChecked = isChecked,
                onCheckedChange = onCheckedChange,
                isEnabled = isEnabled,
                testTagComponent = testTagComponent,
            )
        },
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        testTagComponent = testTagComponent,
    )
}

@Composable
fun AccorListLabelCurrency(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue,
    primaryTextStyle: AccorTextStyle = AccorTextStyle.Subtitle,
    primaryTextContentDescription: CharSequence? = null,
    primaryImage: AccorListLabelImage? = null,
    secondaryText: AccorTextValue? = null,
    secondaryTextStyle: AccorTextStyle = AccorTextStyle.Body2Strong(),
    secondaryIcon: ImageVector? = null,
    secondaryIconColor: AccorListLabelSecondaryIconColor = AccorListLabelSecondaryIconColor.ON_SURFACE_LOW,
    tertiaryText: AccorTextValue? = null,
    tertiaryTextContentDescription: CharSequence? = null,
    tertiaryTextMode: AccorListLabelTertiaryTextMode = AccorListLabelTertiaryTextMode.DEFAULT,
    isEnabled: Boolean = true,
    hasPlaceholder: Boolean = false,
    currency: String,
    testTagComponent: String,
    onClick: (() -> Unit)? = null,
) {
    ListLabel(
        modifier = modifier
            .onlyIf(!hasPlaceholder) {
                onClick?.let { accorClickable(onClick = onClick, enabled = isEnabled, role = Role.Button) } ?: this
            }
            .onlyIf(onClick == null) {
                semantics(mergeDescendants = true) {}
            },
        primaryText = primaryText,
        primaryTextStyle = primaryTextStyle,
        primaryTextContentDescription = primaryTextContentDescription,
        secondaryText = secondaryText,
        secondaryTextStyle = secondaryTextStyle,
        secondaryIcon = secondaryIcon,
        secondaryIconColor = secondaryIconColor.getColor(),
        tertiaryText = tertiaryText,
        tertiaryTextContentDescription = tertiaryTextContentDescription,
        tertiaryTextMode = tertiaryTextMode,
        leftContent = if (primaryImage != null) {
            {
                when (primaryImage) {
                    is AccorListLabelPrimaryIcon -> LeftIconContent(
                        primaryIcon = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )

                    is AccorListLabelPrimaryImage -> LeftPainterContent(
                        image = primaryImage,
                        isEnabled = isEnabled,
                        hasPlaceholder = hasPlaceholder,
                        testTagComponent = testTagComponent,
                    )
                }
            }
        } else {
            null
        },
        rightContent = {
            Spacer(modifier = Modifier.width(24.dp))
            AccorText(
                modifier = Modifier
                    .accorPlaceholder(hasPlaceholder)
                    .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                text = AccorTextValue.String(currency.take(CURRENCY_MAX_CHARS_COUNT).uppercase()),
                style = AccorTextStyle.Body1(),
                testTagComponent = "${testTagComponent}Currency",
            )
        },
        isEnabled = isEnabled,
        hasPlaceholder = hasPlaceholder,
        testTagComponent = testTagComponent,
    )
}

@Composable
@Suppress("ComplexMethod")
private fun ListLabel(
    modifier: Modifier = Modifier,
    primaryText: AccorTextValue?,
    primaryTextStyle: AccorTextStyle,
    primaryTextContentDescription: CharSequence?,
    secondaryText: AccorTextValue?,
    secondaryTextStyle: AccorTextStyle,
    secondaryIcon: ImageVector?,
    secondaryIconColor: Color,
    tertiaryText: AccorTextValue?,
    tertiaryTextContentDescription: CharSequence?,
    tertiaryTextMode: AccorListLabelTertiaryTextMode,
    isEnabled: Boolean,
    hasPlaceholder: Boolean,
    testTagComponent: String,
    leftContent: (@Composable RowScope.() -> Unit)? = null,
    rightContent: (@Composable RowScope.() -> Unit)? = null,
) {
    val annotatedPrimaryText = if (hasPlaceholder) AccorTextValue.String("") else primaryText
    val annotatedSecondaryText = if (hasPlaceholder) AccorTextValue.String("") else secondaryText
    val primaryTextStyleAnim by animateTextStyleAsState(targetValue = primaryTextStyle.textStyle)
    val secondaryTextStyleAnim by animateTextStyleAsState(targetValue = secondaryTextStyle.textStyle)

    Row(
        modifier = modifier
            .accorTestTag(type = Type.ListItem, component = testTagComponent)
            .animateContentSize()
            .defaultMinSize(minHeight = 56.dp)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Spacer(modifier = Modifier.width(16.dp))
        if (leftContent != null) {
            leftContent()
            Spacer(modifier = Modifier.width(16.dp))
        }
        Column(modifier = Modifier.weight(1F), verticalArrangement = Arrangement.Center) {
            AnimatedVisibility(visible = hasPlaceholder || !primaryText.isNullOrBlank()) {
                AccorText(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .accorPlaceholder(
                            isVisible = hasPlaceholder,
                            mode = AccorPlaceholderMode.Text(width = 250.dp),
                        )
                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled)
                        .onlyIfNotNull(primaryTextContentDescription) {
                            semantics { contentDescription = it.toString() }
                        },
                    text = annotatedPrimaryText ?: AccorTextValue.String(""),
                    style = AccorTextStyle.Custom(primaryTextStyleAnim.copy(color = primaryTextStyle.textColor())),
                    testTagComponent = "${testTagComponent}PrimaryText",
                )
            }
            AnimatedVisibility(visible = hasPlaceholder || !secondaryText.isNullOrBlank()) {
                if (secondaryIcon != null) {
                    Row(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .padding(top = if (!annotatedPrimaryText.isNullOrBlank()) 4.dp else 0.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (!hasPlaceholder) {
                            AccorIcon(
                                modifier = Modifier
                                    .size(18.dp)
                                    .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                                imageVector = secondaryIcon,
                                tint = secondaryIconColor,
                                contentDescription = null,
                                testTagComponent = "${testTagComponent}SecondaryIcon",
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        AccorText(
                            modifier = Modifier
                                .weight(1F)
                                .accorPlaceholder(
                                    isVisible = hasPlaceholder,
                                    mode = AccorPlaceholderMode.Text(width = 100.dp),
                                )
                                .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                            text = annotatedSecondaryText ?: AccorTextValue.String(""),
                            style = AccorTextStyle.Custom(
                                secondaryTextStyleAnim.copy(color = secondaryTextStyle.textColor()),
                            ),
                            testTagComponent = "${testTagComponent}SecondaryText",
                        )
                    }
                } else {
                    AccorText(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .padding(top = if (!annotatedPrimaryText.isNullOrBlank()) 4.dp else 0.dp)
                            .accorPlaceholder(
                                isVisible = hasPlaceholder,
                                mode = AccorPlaceholderMode.Text(width = 100.dp),
                            )
                            .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                        text = annotatedSecondaryText ?: AccorTextValue.String(""),
                        style = AccorTextStyle.Custom(
                            secondaryTextStyleAnim.copy(color = secondaryTextStyle.textColor()),
                        ),
                        testTagComponent = "${testTagComponent}SecondaryText",
                    )
                }
            }
            if (!tertiaryText.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                val color = when (tertiaryTextMode) {
                    AccorListLabelTertiaryTextMode.DEFAULT -> AccorTextColor.OnSurfaceMid
                    AccorListLabelTertiaryTextMode.DANGER -> AccorTextColor.OnDangerContainerHigh
                    AccorListLabelTertiaryTextMode.MUTED -> AccorTextColor.OnSurfaceLow
                }
                AccorText(
                    modifier = Modifier
                        .accorPlaceholder(
                            isVisible = hasPlaceholder,
                            mode = AccorPlaceholderMode.Text(width = 152.dp),
                        )
                        .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled)
                        .onlyIfNotNull(tertiaryTextContentDescription) {
                            semantics { contentDescription = it.toString() }
                        },
                    text = tertiaryText,
                    style = AccorTextStyle.Body3(color),
                    testTagComponent = "${testTagComponent}TertiaryText",
                )
            }
        }
        if (rightContent != null) {
            Spacer(modifier = Modifier.width(8.dp))
            rightContent()
        }
        Spacer(modifier = Modifier.width(16.dp))
    }
}

@Composable
private fun LeftIconContent(
    modifier: Modifier = Modifier,
    primaryIcon: AccorListLabelPrimaryIcon,
    isEnabled: Boolean = true,
    hasPlaceholder: Boolean = false,
    testTagComponent: String,
) {
    val backgroundColor = primaryIcon.tint.getBackgroundColor()
    when {
        primaryIcon.mode == WITH_BACKGROUND && backgroundColor != null -> {
            LeftIconWithBackground(
                modifier = modifier,
                imageVector = primaryIcon.icon,
                isEnabled = isEnabled,
                color = primaryIcon.tint.getColor(),
                hasPlaceholder = hasPlaceholder,
                backgroundColor = backgroundColor,
                imageSize = primaryIcon.mode.size,
                testTagComponent = "${testTagComponent}PrimaryIcon",
            )
        }

        else -> {
            LeftIcon(
                modifier = modifier,
                imageVector = primaryIcon.icon,
                isEnabled = isEnabled,
                color = primaryIcon.tint.getColor(),
                hasPlaceholder = hasPlaceholder,
                imageSize = primaryIcon.mode.size,
                mode = primaryIcon.mode,
                testTagComponent = "${testTagComponent}PrimaryIcon",
            )
        }
    }
}

@Composable
private fun LeftIcon(
    modifier: Modifier = Modifier,
    imageVector: ImageVector,
    isEnabled: Boolean,
    color: Color,
    hasPlaceholder: Boolean,
    imageSize: DpSize,
    mode: AccorListLabelPrimaryIconMode,
    testTagComponent: String,
) {
    AccorIcon(
        modifier = modifier
            .size(imageSize)
            .onlyIf(mode == DEFAULT_BIG) {
                clip(RoundedCornerShape(6.dp))
            }
            .accorPlaceholder(
                isVisible = hasPlaceholder,
                mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRound),
            )
            .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
        imageVector = imageVector,
        tint = color,
        contentDescription = null,
        testTagComponent = testTagComponent,
    )
}

@Composable
private fun LeftIconWithBackground(
    modifier: Modifier = Modifier,
    imageVector: ImageVector,
    isEnabled: Boolean,
    color: Color,
    hasPlaceholder: Boolean,
    backgroundColor: Color,
    imageSize: DpSize,
    testTagComponent: String,
) {
    Box(
        modifier = modifier
            .size(40.dp)
            .background(
                color = if (hasPlaceholder) Color.Transparent else backgroundColor,
                shape = AccorShapes.small,
            )
            .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
        contentAlignment = Alignment.Center,
    ) {
        LeftIcon(
            imageVector = imageVector,
            isEnabled = isEnabled,
            color = color,
            hasPlaceholder = hasPlaceholder,
            imageSize = imageSize,
            mode = WITH_BACKGROUND,
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun LeftPainterContent(
    modifier: Modifier = Modifier,
    image: AccorListLabelPrimaryImage,
    isEnabled: Boolean,
    hasPlaceholder: Boolean,
    testTagComponent: String,
) {
    when (image.mode) {
        AccorListLabelPrimaryImageMode.SMALL,
        AccorListLabelPrimaryImageMode.BIG,
        AccorListLabelPrimaryImageMode.BIG_LARGE,
            -> LeftPainter(
            modifier = modifier,
            image = image,
            isEnabled = isEnabled,
            hasPlaceholder = hasPlaceholder,
            testTagComponent = testTagComponent,
        )

        AccorListLabelPrimaryImageMode.WITH_BACKGROUND -> {
            Box(
                modifier = modifier
                    .size(image.mode.size + if (image.isLocked) DpSize(width = 8.dp, height = 0.dp) else DpSize.Zero)
                    .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                contentAlignment = Alignment.Center,
            ) {
                LeftPainter(
                    modifier = Modifier
                        .onlyIf(image.isLocked) {
                            padding(end = 8.dp)
                                .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                                .drawWithContent {
                                    val lockedIconSize = 8.dp.toPx()
                                    drawContent()
                                    drawCircle(
                                        center = Offset(
                                            x = size.width + 2.dp.toPx(),
                                            y = size.height - lockedIconSize + 2.dp.toPx(),
                                        ),
                                        color = Color.Transparent,
                                        radius = lockedIconSize,
                                        style = Fill,
                                        blendMode = BlendMode.Clear,
                                    )
                                }
                        }
                        .clip(image.backgroundShape)
                        .background(color = image.backgroundColor ?: getColor(light = OnInverse, dark = Primary))
                        .onlyIfNotNull(image.backgroundBorder) {
                            border(border = it, shape = image.backgroundShape)
                        }
                        .onlyIf(image.isLocked) {
                            padding(4.dp)
                        },
                    image = image,
                    isEnabled = isEnabled,
                    hasPlaceholder = hasPlaceholder,
                    testTagComponent = testTagComponent,
                )
                if (image.isLocked) {
                    AccorIcon(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(12.dp)
                            .background(
                                color = image.backgroundColor ?: getColor(light = OnInverse, dark = Primary),
                                shape = image.backgroundShape,
                            )
                            .padding(2.dp),
                        imageVector = Icons.Filled.Lock,
                        tint = image.tint ?: LocalContentColor.current,
                        contentDescription = null,
                        testTagComponent = "locked",
                    )
                }
            }
        }

        AccorListLabelPrimaryImageMode.WITH_BACKGROUND_SMALL -> {
            Box(
                modifier = modifier
                    .size(24.dp)
                    .background(
                        color = image.backgroundColor ?: getColor(light = OnInverse, dark = Primary),
                        shape = image.backgroundShape,
                    )
                    .onlyIfNotNull(image.backgroundBorder) {
                        border(it)
                    }
                    .alpha(if (isEnabled) DefaultAlpha else ContentAlpha.disabled),
                contentAlignment = Alignment.Center,
            ) {
                LeftPainter(
                    image = image,
                    isEnabled = isEnabled,
                    hasPlaceholder = hasPlaceholder,
                    testTagComponent = testTagComponent,
                )
            }
        }
    }
}

@Composable
private fun LeftPainter(
    modifier: Modifier = Modifier,
    image: AccorListLabelPrimaryImage,
    isEnabled: Boolean,
    hasPlaceholder: Boolean,
    testTagComponent: String,
) {
    AccorImage(
        modifier = modifier
            .size(image.mode.size)
            .onlyIf(image.mode == AccorListLabelPrimaryImageMode.BIG) {
                clip(RoundedCornerShape(6.dp))
            }
            .accorPlaceholder(
                isVisible = hasPlaceholder,
                mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRectangle),
            ),
        painter = image.image,
        contentScale = image.mode.contentScale,
        alpha = if (isEnabled) DefaultAlpha else ContentAlpha.disabled,
        colorFilter = image.tint?.let { ColorFilter.tint(it) },
        contentDescription = null,
        testTagComponent = "${testTagComponent}LeftImage",
    )
}

@Preview(name = "AccorListLabel (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabel (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelPreview() {
    val hasPlaceholder = false
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label with big icon"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit, mode = DEFAULT_BIG),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label with background icon"),
                primaryImage = AccorListLabelPrimaryIcon(
                    icon = Icons.Filled.Edit,
                    mode = WITH_BACKGROUND,
                    tint = AccorListLabelPrimaryIconTint.INVERSE,
                ),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label with big large icon"),
                primaryImage = AccorListLabelPrimaryIcon(
                    icon = AccorIcons.LogoAccorAllRectangle,
                    mode = DEFAULT_BIG_LARGE,
                ),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label with small image"),
                primaryImage = AccorListLabelPrimaryImage(
                    image = painterResource(id = R.drawable.placeholder_1_1),
                    mode = AccorListLabelPrimaryImageMode.SMALL,
                ),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label with big large image"),
                primaryImage = AccorListLabelPrimaryImage(
                    image = painterResource(id = R.drawable.placeholder_16_9),
                    mode = AccorListLabelPrimaryImageMode.BIG_LARGE,
                ),
                testTagComponent = "",
                onClick = {},
            )
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label with background image"),
                primaryImage = AccorListLabelPrimaryImage(
                    image = painterResource(id = R.drawable.placeholder_16_9),
                    mode = AccorListLabelPrimaryImageMode.WITH_BACKGROUND,
                    backgroundShape = CircleShape,
                    isLocked = true,
                ),
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabel - Secondary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabel - Secondary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelSecondaryPreview() {
    val hasPlaceholder = false
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabel - Tertiary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabel - Tertiary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelTertiaryPreview() {
    val hasPlaceholder = false
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabel(
                hasPlaceholder = hasPlaceholder,
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelSwitch (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelSwitch (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelSwitchPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelSwitch - Secondary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelSwitch - Secondary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelSwitchSecondaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelSwitch - Tertiary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelSwitch - Tertiary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelSwitchTertiaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelSwitch(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelRadioButton (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelRadioButton (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelRadioButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelSwitch - Secondary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelSwitch - Secondary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelRadioButtonSecondaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(
    name = "AccorListLabelRadioButton - Tertiary (Light)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    group = "Light",
)
@Preview(name = "AccorListLabelRadioButton - Tertiary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelRadioButtonTertiaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelRadioButton(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isSelected = false,
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelCheckbox (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelCheckbox (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelCheckboxPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelCheckbox - Secondary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelCheckbox - Secondary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelCheckboxSecondaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelCheckbox - Tertiary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelCheckbox - Tertiary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelCheckboxTertiaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCheckbox(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                isChecked = false,
                testTagComponent = "",
                onCheckedChange = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelCurrency (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelCurrency (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelCurrencyPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelCurrency - Secondary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelCurrency - Secondary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelCurrencySecondaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

@Preview(name = "AccorListLabelCurrency - Tertiary (Light)", uiMode = Configuration.UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "AccorListLabelCurrency - Tertiary (Dark)", uiMode = Configuration.UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun AccorListLabelCurrencyTertiaryPreview() {
    AccorTheme {
        Column(modifier = Modifier.background(MaterialTheme.colors.background)) {
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryIcon(icon = Icons.Filled.Edit),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                tertiaryText = AccorTextValue.String("Tertiary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
            AccorDividerHorizontal()
            AccorListLabelCurrency(
                primaryText = AccorTextValue.String("Label"),
                primaryImage = AccorListLabelPrimaryImage(image = painterResource(id = R.drawable.placeholder_1_1)),
                secondaryText = AccorTextValue.String("Secondary"),
                secondaryIcon = Icons.Filled.Info,
                tertiaryText = AccorTextValue.String("Tertiary"),
                currency = "EUR",
                testTagComponent = "",
                onClick = {},
            )
        }
    }
}

sealed class AccorListLabelImage {

    data class AccorListLabelPrimaryIcon(
        val icon: ImageVector,
        val tint: AccorListLabelPrimaryIconTint = AccorListLabelPrimaryIconTint.DEFAULT,
        val mode: AccorListLabelPrimaryIconMode = DEFAULT_SMALL,
    ) : AccorListLabelImage()

    data class AccorListLabelPrimaryImage(
        val image: Painter,
        val tint: Color? = null,
        val mode: AccorListLabelPrimaryImageMode = AccorListLabelPrimaryImageMode.BIG,
        val backgroundShape: Shape = AccorShapes.small,
        val backgroundColor: Color? = null,
        val backgroundBorder: BorderStroke? = null,
        // Today, only used with WITH_BACKGROUND mode
        val isLocked: Boolean = false,
    ) : AccorListLabelImage() {

        enum class AccorListLabelPrimaryImageMode(val size: DpSize, val contentScale: ContentScale) {
            SMALL(DpSize(width = 24.dp, height = 24.dp), ContentScale.Crop),
            BIG(DpSize(width = 40.dp, height = 40.dp), ContentScale.Crop),
            BIG_LARGE(DpSize(width = Dp.Unspecified, height = 58.dp), ContentScale.FillHeight),
            WITH_BACKGROUND(DpSize(width = 24.dp, height = 24.dp), ContentScale.FillHeight),
            WITH_BACKGROUND_SMALL(DpSize(width = 16.dp, height = 16.dp), ContentScale.FillHeight),
        }
    }
}

enum class AccorListLabelSecondaryIconColor {

    ON_SURFACE_LOW,
    FOCUS,
    LOYALTY,
    LOYALTY_CONTAINER_LOW,
    WARNING,
    SUCCESS,
    DANGER;

    @Composable
    internal fun getColor(): Color = when (this) {
        ON_SURFACE_LOW -> OnSurfaceLow
        FOCUS -> Link
        LOYALTY -> Loyalty
        LOYALTY_CONTAINER_LOW -> LoyaltyContainerLow
        WARNING -> Warning
        SUCCESS -> Success
        DANGER -> Danger
    }
}

enum class AccorListLabelTertiaryTextMode {
    DEFAULT,
    DANGER,
    MUTED,
}

private const val CURRENCY_MAX_CHARS_COUNT = 3
