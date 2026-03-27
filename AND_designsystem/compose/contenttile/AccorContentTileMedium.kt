@file:Suppress("LongParameterList", "LongMethod", "ComplexMethod", "TooManyFunctions")

package com.accor.designsystem.compose.contenttile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collapse
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.expand
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import com.accor.designsystem.R
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorColor.NewColors.OnSurfaceLow
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerMid
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.AccorTypography
import com.accor.designsystem.compose.card.AccorCard
import com.accor.designsystem.compose.card.AccorCardDefaults
import com.accor.designsystem.compose.contenttile.AccorContentTileMediumImageMode.AccorContentTileMediumIconBackgroundColor
import com.accor.designsystem.compose.contenttile.AccorContentTileMediumImageMode.AccorContentTileMediumIconShape
import com.accor.designsystem.compose.contenttile.AccorContentTileMediumImageMode.AccorContentTileMediumImageShape
import com.accor.designsystem.compose.divider.AccorDividerHorizontal
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.image.AccorImage
import com.accor.designsystem.compose.modifier.clickable.accorClickable
import com.accor.designsystem.compose.modifier.placeholder.AccorPlaceholderMode
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag.Type
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.painter.coilPainter
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.LocalAccorFontScale
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics

@Composable
fun AccorContentTileMedium(
    modifier: Modifier = Modifier,
    mode: AccorContentTileMediumMode,
    backgroundColor: Color = MaterialTheme.colors.surface,
    height: Dp = Dp.Unspecified,
    title: String,
    subtitle: String? = null,
    description: String? = null,
    descriptionMaxLines: Int = 3,
    elevation: Dp = 6.dp,
    isEnabled: Boolean = true,
    testTagComponent: String,
) {
    Content(
        modifier = modifier,
        mode = mode,
        backgroundColor = backgroundColor,
        height = height,
        title = buildAnnotatedString { append(title) },
        subtitle = subtitle,
        description = description,
        descriptionMaxLines = descriptionMaxLines,
        elevation = elevation,
        isEnabled = isEnabled,
        testTagComponent = testTagComponent,
    )
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    mode: AccorContentTileMediumMode,
    backgroundColor: Color,
    height: Dp,
    title: AnnotatedString,
    subtitle: String?,
    description: String?,
    descriptionMaxLines: Int,
    elevation: Dp,
    isEnabled: Boolean,
    testTagComponent: String,
) {
    val context = LocalContext.current
    var isExpanded by rememberSaveable { mutableStateOf(false) }
    val arrowRotationAnim by animateFloatAsState(
        targetValue = if (isExpanded) -EXPANDABLE_ARROW_ROTATION else EXPANDABLE_ARROW_ROTATION,
        label = "ArrowRotation",
    )
    AccorCard(
        modifier = modifier.accorTestTag(type = Type.View, component = testTagComponent),
        shape = RoundedCornerShape(6.dp),
        colors = AccorCardDefaults.elevatedCardColors(
            containerColor = if (isEnabled) backgroundColor else SurfaceContainerMid,
        ),
        elevation = if (mode is AccorContentTileMediumMode.Loading) 1.dp else elevation,
        testTagComponent = testTagComponent,
    ) {
        Column(
            modifier = Modifier.accorFillMaxWidth(),
            verticalArrangement = Arrangement.Center,
        ) {
            val isRowClickable = when (mode) {
                is AccorContentTileMediumMode.Default -> mode.onClick != null
                is AccorContentTileMediumMode.Expanded -> mode.onClick != null
                is AccorContentTileMediumMode.WithButton,
                is AccorContentTileMediumMode.Expandable,
                is AccorContentTileMediumMode.Error,
                    -> true

                is AccorContentTileMediumMode.Loading -> false
            } && isEnabled
            Row(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .defaultMinSize(minHeight = max(height, 84.dp))
                    .accorClearAndSetSemantics {
                        contentDescription = when (mode) {
                            is AccorContentTileMediumMode.Default,
                            is AccorContentTileMediumMode.Expanded,
                            is AccorContentTileMediumMode.WithButton,
                            is AccorContentTileMediumMode.Expandable,
                                -> buildString {
                                append(title.text)
                                if (!subtitle.isNullOrBlank()) append(" $subtitle")
                                if (!description.isNullOrBlank()) append(" $description")
                            }

                            is AccorContentTileMediumMode.Error -> context.getString(
                                com.accor.translations.R.string.common_unknown_error,
                            )

                            is AccorContentTileMediumMode.Loading -> context.getString(
                                com.accor.translations.R.string.common_loading_accessibility,
                            )
                        }
                        if (isRowClickable) {
                            role = Role.Button
                            when (mode) {
                                is AccorContentTileMediumMode.WithButton -> onClick(label = mode.buttonText) {
                                    mode.onClick()
                                    true
                                }

                                is AccorContentTileMediumMode.Default -> onClick {
                                    mode.onClick?.invoke()
                                    true
                                }

                                is AccorContentTileMediumMode.Expanded -> onClick {
                                    mode.onClick?.invoke()
                                    true
                                }

                                is AccorContentTileMediumMode.Expandable -> if (isExpanded) {
                                    collapse {
                                        isExpanded = false
                                        true
                                    }
                                } else {
                                    expand {
                                        isExpanded = true
                                        true
                                    }
                                }

                                is AccorContentTileMediumMode.Error -> onClick(
                                    label = context.getString(com.accor.translations.R.string.common_error_retry),
                                ) {
                                    mode.onRetry()
                                    true
                                }

                                else -> {}
                            }
                        }
                    }
                    .onlyIf(isRowClickable) {
                        when (mode) {
                            is AccorContentTileMediumMode.Default ->
                                mode.onClick?.let { accorClickable(onClick = it) } ?: this

                            is AccorContentTileMediumMode.WithButton -> accorClickable(
                                interactionSource = mode.interactionSource
                                    ?: remember { MutableInteractionSource() },
                                indication = LocalIndication.current,
                                onClick = mode.onClick,
                            )

                            is AccorContentTileMediumMode.Expandable -> accorClickable { isExpanded = !isExpanded }
                            is AccorContentTileMediumMode.Expanded ->
                                mode.onClick?.let { accorClickable(onClick = it) } ?: this

                            is AccorContentTileMediumMode.Error -> accorClickable(onClick = mode.onRetry)
                            else -> this
                        }
                    }
                    .padding(all = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                if (mode.imageMode.horizontalAlignment == AccorContentTileMediumImageMode.Alignment.START) {
                    Illustration(mode, isEnabled, testTagComponent)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Texts(
                        mode = mode,
                        title = title,
                        subtitle = subtitle,
                        description = description,
                        descriptionMaxLines = descriptionMaxLines,
                        isEnabled = isEnabled,
                        testTagComponent = testTagComponent,
                    )
                }
                if (mode.imageMode.horizontalAlignment == AccorContentTileMediumImageMode.Alignment.END) {
                    Illustration(
                        mode = mode,
                        isEnabled = isEnabled,
                        testTagComponent = testTagComponent,
                    )
                } else if (mode is AccorContentTileMediumMode.Expandable) {
                    AccorIcon(
                        modifier = Modifier.rotate(arrowRotationAnim),
                        imageVector = Icons.Filled.ChevronRight,
                        contentDescription = null,
                        tint = if (isEnabled) AccorColor.NewColors.OutlineHigh else OnSurfaceLow,
                        testTagComponent = "${testTagComponent}ExpandableArrow",
                    )
                }
            }
            if (mode is AccorContentTileMediumMode.Expandable) {
                AnimatedVisibility(visible = isExpanded) {
                    mode.expandedContent()
                }
            } else if (mode is AccorContentTileMediumMode.Expanded) {
                mode.expandedContent()
            }
        }
    }
}

@Composable
private fun Illustration(
    mode: AccorContentTileMediumMode,
    isEnabled: Boolean,
    testTagComponent: String,
) {
    val overridedImageMode = if (LocalAccorFontScale.current.isLarge) {
        AccorContentTileMediumImageMode.None
    } else {
        mode.imageMode
    }
    when (overridedImageMode) {
        is AccorContentTileMediumImageMode.None -> {
            if (mode is AccorContentTileMediumMode.Error) {
                AccorIcon(
                    modifier = Modifier
                        .size(48.dp)
                        .border(width = 1.dp, color = AccorColor.NewColors.OutlineLow, shape = CircleShape)
                        .padding(8.dp),
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = if (isEnabled) AccorColor.NewColors.Link else OnSurfaceLow,
                    testTagComponent = "${testTagComponent}Refresh",
                )
            }
        }

        is AccorContentTileMediumImageMode.Icon -> {
            Icon(
                isLoading = mode is AccorContentTileMediumMode.Loading,
                icon = overridedImageMode.imageVector,
                backgroundColor = overridedImageMode.backgroundColor.getColor(),
                tintColor = if (isEnabled) overridedImageMode.tintColor.getColor() else OnSurfaceLow,
                shape = overridedImageMode.shape.shape,
                testTagComponent = testTagComponent,
            )
        }

        is AccorContentTileMediumImageMode.Image -> {
            Image(
                isLoading = mode is AccorContentTileMediumMode.Loading,
                painter = overridedImageMode.image,
                shape = overridedImageMode.shape.shape,
                testTagComponent = testTagComponent,
            )
        }

        is AccorContentTileMediumImageMode.ImageUrl -> {
            Image(
                isLoading = mode is AccorContentTileMediumMode.Loading,
                painter = coilPainter(
                    imageUrl = overridedImageMode.imageUrl,
                    placeholder = painterResource(R.drawable.placeholder_1_1),
                ),
                shape = overridedImageMode.shape.shape,
                testTagComponent = testTagComponent,
            )
        }
    }
}

@Composable
private fun Texts(
    mode: AccorContentTileMediumMode,
    title: AnnotatedString,
    subtitle: String?,
    description: String?,
    descriptionMaxLines: Int,
    isEnabled: Boolean,
    testTagComponent: String,
) {
    AccorText(
        modifier = Modifier.accorPlaceholder(
            isVisible = mode is AccorContentTileMediumMode.Loading,
            mode = AccorPlaceholderMode.Text(width = 168.dp),
        ),
        text = AccorTextValue.AnnotatedString(
            value = title,
            maxLines = if (LocalAccorFontScale.current.isLarge) Int.MAX_VALUE else TITLE_MAX_LINES,
            overflow = TextOverflow.Ellipsis,
        ),
        style = if (isEnabled) AccorTextStyle.Subtitle
        else AccorTextStyle.Custom(AccorTypography.subtitle.copy(OnSurfaceLow)),
        testTagComponent = "${testTagComponent}Title",
    )
    if (!subtitle.isNullOrBlank()) {
        Spacer(modifier = Modifier.height(4.dp))
        AccorText(
            modifier = Modifier.accorPlaceholder(
                isVisible = mode is AccorContentTileMediumMode.Loading,
                mode = AccorPlaceholderMode.Text(width = 112.dp),
            ),
            text = AccorTextValue.String(
                value = subtitle,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            ),
            style = AccorTextStyle.Chip(AccorTextColor.OnSurfaceLow),
            testTagComponent = "${testTagComponent}Subtitle",
        )
    }
    if (!description.isNullOrBlank()) {
        AccorText(
            modifier = Modifier.accorPlaceholder(
                isVisible = mode is AccorContentTileMediumMode.Loading,
                mode = AccorPlaceholderMode.Text(width = 138.dp),
            ),
            text = AccorTextValue.String(
                value = description,
                maxLines = descriptionMaxLines,
                overflow = TextOverflow.Ellipsis,
            ),
            style = if (isEnabled) AccorTextStyle.Body3()
            else AccorTextStyle.Custom(AccorTypography.body3.copy(OnSurfaceLow)),
            testTagComponent = "${testTagComponent}Description"
        )
    }
    if (mode is AccorContentTileMediumMode.WithButton && mode.buttonText.isNotBlank()) {
        Spacer(modifier = Modifier.height(12.dp))
        AccorText(
            text = AccorTextValue.String(
                value = mode.buttonText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            ),
            style = if (isEnabled) AccorTextStyle.CtaLink()
            else AccorTextStyle.Custom(AccorTypography.ctaLink.copy(OnSurfaceLow)),
            testTagComponent = "${testTagComponent}ButtonText"
        )
    }
}

@Composable
private fun Icon(
    isLoading: Boolean,
    icon: ImageVector,
    backgroundColor: Color?,
    tintColor: Color,
    shape: Shape?,
    testTagComponent: String,
) {
    AccorIcon(
        modifier = Modifier
            .size(48.dp)
            .accorPlaceholder(
                isVisible = isLoading,
                mode = AccorPlaceholderMode.Default(shape = RoundedCornerShape(6.dp)),
            )
            .onlyIfNotNull(backgroundColor) { if (shape != null) background(it, shape) else this }
            .padding(8.dp),
        imageVector = icon,
        contentDescription = null,
        tint = tintColor,
        testTagComponent = "${testTagComponent}Icon",
    )
}

@Composable
private fun Image(
    isLoading: Boolean,
    painter: Painter,
    shape: Shape?,
    testTagComponent: String,
) {
    AccorImage(
        modifier = Modifier
            .size(48.dp)
            .onlyIfNotNull(shape) { clip(it) }
            .accorPlaceholder(
                isVisible = isLoading,
                mode = AccorPlaceholderMode.Default(shape = RoundedCornerShape(6.dp)),
            ),
        painter = painter,
        contentScale = ContentScale.Crop,
        contentDescription = null,
        testTagComponent = "${testTagComponent}Image",
    )
}

sealed class AccorContentTileMediumMode(
    internal open val imageMode: AccorContentTileMediumImageMode = AccorContentTileMediumImageMode.None,
) {

    data class Default(
        override val imageMode: AccorContentTileMediumImageMode = AccorContentTileMediumImageMode.None,
        internal val onClick: (() -> Unit)? = null,
    ) : AccorContentTileMediumMode(imageMode = imageMode)

    data class WithButton(
        override val imageMode: AccorContentTileMediumImageMode = AccorContentTileMediumImageMode.None,
        internal val buttonText: String,
        internal val onClick: () -> Unit,
        internal val interactionSource: MutableInteractionSource? = null,
    ) : AccorContentTileMediumMode(imageMode = imageMode)

    data class Expandable(
        override val imageMode: AccorContentTileMediumImageMode = AccorContentTileMediumImageMode.None,
        internal val expandedContent: @Composable () -> Unit,
    ) : AccorContentTileMediumMode(imageMode = imageMode)

    data class Expanded(
        override val imageMode: AccorContentTileMediumImageMode = AccorContentTileMediumImageMode.None,
        internal val expandedContent: @Composable () -> Unit,
        internal val onClick: (() -> Unit)? = null,
    ) : AccorContentTileMediumMode(imageMode = imageMode)

    data class Loading(
        override val imageMode: AccorContentTileMediumImageMode = AccorContentTileMediumImageMode.None,
    ) : AccorContentTileMediumMode(imageMode = imageMode)

    data class Error(internal val onRetry: () -> Unit) : AccorContentTileMediumMode(
        imageMode = AccorContentTileMediumImageMode.None,
    )
}

sealed class AccorContentTileMediumImageMode(
    internal open val horizontalAlignment: Alignment,
) {

    data object None : AccorContentTileMediumImageMode(horizontalAlignment = Alignment.START)

    data class Icon(
        internal val imageVector: ImageVector,
        internal val backgroundColor: AccorContentTileMediumIconBackgroundColor =
            AccorContentTileMediumIconBackgroundColor.PRIMARY,
        internal val tintColor: AccorContentTileMediumIconTintColor = AccorContentTileMediumIconTintColor.INVERSE,
        internal val shape: AccorContentTileMediumIconShape = AccorContentTileMediumIconShape.ROUNDED_SQUARE,
        override val horizontalAlignment: Alignment = Alignment.START,
    ) : AccorContentTileMediumImageMode(horizontalAlignment = horizontalAlignment)

    data class Image(
        internal val image: Painter,
        internal val shape: AccorContentTileMediumImageShape = AccorContentTileMediumImageShape.CIRCLE,
        override val horizontalAlignment: Alignment = Alignment.START,
    ) : AccorContentTileMediumImageMode(horizontalAlignment = horizontalAlignment)

    data class ImageUrl(
        internal val imageUrl: String,
        internal val shape: AccorContentTileMediumImageShape = AccorContentTileMediumImageShape.CIRCLE,
        override val horizontalAlignment: Alignment = Alignment.START,
    ) : AccorContentTileMediumImageMode(horizontalAlignment = horizontalAlignment)

    enum class AccorContentTileMediumIconShape(internal val shape: Shape?) {
        NONE(null),
        ROUNDED_SQUARE(AccorShapes.small),
        CIRCLE(CircleShape),
    }

    enum class AccorContentTileMediumImageShape(internal val shape: Shape?) {
        NONE(null),
        ROUNDED_SQUARE(AccorShapes.small),
        CIRCLE(CircleShape),
    }

    enum class AccorContentTileMediumIconBackgroundColor {
        NONE,
        PRIMARY,
        LOYALTY;

        @Composable
        internal fun getColor(): Color? = when (this) {
            NONE -> null
            PRIMARY -> AccorColor.getColor(light = AccorColor.NewColors.Primary, dark = AccorColor.NewColors.AllLoyalty)
            LOYALTY -> AccorColor.NewColors.Loyalty
        }
    }

    enum class AccorContentTileMediumIconTintColor {
        INVERSE,
        LOYALTY;

        @Composable
        internal fun getColor(): Color = when (this) {
            INVERSE -> AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
            LOYALTY -> AccorColor.NewColors.Loyalty
        }
    }

    enum class Alignment {

        START,
        END,
    }
}

@AccorPreviews
@Composable
private fun AccorContentTileMediumDefaultPreview() {
    AccorTheme {
        Column {
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.None,
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.LOYALTY,
                        shape = AccorContentTileMediumIconShape.CIRCLE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.PRIMARY,
                        shape = AccorContentTileMediumIconShape.ROUNDED_SQUARE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                        horizontalAlignment = AccorContentTileMediumImageMode.Alignment.END,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.Default(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorContentTileMediumWithButtonPreview() {
    AccorTheme {
        Column {
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.None,
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.LOYALTY,
                        shape = AccorContentTileMediumIconShape.CIRCLE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.PRIMARY,
                        shape = AccorContentTileMediumIconShape.ROUNDED_SQUARE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                        horizontalAlignment = AccorContentTileMediumImageMode.Alignment.END,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.WithButton(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    buttonText = "Button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorContentTileMediumExpandablePreview() {
    AccorTheme {
        Column {
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.None,
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.LOYALTY,
                        shape = AccorContentTileMediumIconShape.CIRCLE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.PRIMARY,
                        shape = AccorContentTileMediumIconShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                        horizontalAlignment = AccorContentTileMediumImageMode.Alignment.END,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.Expandable(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorContentTileMediumExpandedPreview() {
    AccorTheme {
        Column {
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.None,
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.LOYALTY,
                        shape = AccorContentTileMediumIconShape.CIRCLE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.Icon(
                        imageVector = Icons.Filled.Person,
                        backgroundColor = AccorContentTileMediumIconBackgroundColor.PRIMARY,
                        shape = AccorContentTileMediumIconShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.Image(
                        image = painterResource(R.drawable.placeholder_1_1),
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.CIRCLE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                        horizontalAlignment = AccorContentTileMediumImageMode.Alignment.END,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                isEnabled = false,
                mode = AccorContentTileMediumMode.Expanded(
                    imageMode = AccorContentTileMediumImageMode.ImageUrl(
                        imageUrl = "image",
                        shape = AccorContentTileMediumImageShape.ROUNDED_SQUARE,
                    ),
                    expandedContent = {
                        Column(modifier = Modifier.accorFillMaxWidth()) {
                            AccorDividerHorizontal()
                            Spacer(modifier = Modifier.height(16.dp))
                            AccorText(
                                text = AccorTextValue.String("Expanded content"),
                                style = AccorTextStyle.Body1(),
                                testTagComponent = "",
                            )
                        }
                    },
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun AccorContentTileMediumErrorPreview() {
    AccorTheme {
        Column {
            AccorContentTileMedium(
                title = "Ceci est un Titre",
                subtitle = "Ceci est un sous-titre",
                description = "Ceci est une description",
                mode = AccorContentTileMediumMode.Error(onRetry = {}),
                testTagComponent = "",
            )
        }
    }
}

private const val TITLE_MAX_LINES = 3
private const val EXPANDABLE_ARROW_ROTATION = 90F
