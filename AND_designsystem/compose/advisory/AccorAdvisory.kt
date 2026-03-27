@file:Suppress("LongParameterList", "LongMethod", "TooManyFunctions", "CyclomaticComplexMethod")

package com.accor.designsystem.compose.advisory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.advisory.AccorAdvisoryMode.AccorAdvisoryCornerMode
import com.accor.designsystem.compose.button.AccorButtonTextLink
import com.accor.designsystem.compose.icon.AccorIcon
import com.accor.designsystem.compose.layout.AccorLayout
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.text.isNullOrBlank
import com.accor.designsystem.compose.utils.LocalAccorFontScale
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.icons.AccorIcons
import com.accor.designsystem.core.compose.icons.Error
import com.accor.designsystem.core.compose.icons.Info
import com.accor.designsystem.core.compose.icons.Warning

@Composable
fun AccorAdvisory(
    modifier: Modifier = Modifier,
    mode: AccorAdvisoryMode,
    title: AccorTextValue? = null,
    description: AccorTextValue? = null,
    primaryButton: AccorAdvisoryButton? = null,
    secondaryButton: AccorAdvisoryButton? = null,
    testTagComponent: String,
) {
    require(title != null || description != null)

    if (LocalAccorFontScale.current.isLarge) {
        AdvisoryBigFontScale(
            modifier = modifier,
            mode = mode,
            title = title,
            description = description,
            primaryButton = primaryButton,
            secondaryButton = secondaryButton,
            testTagComponent = testTagComponent,
        )
    } else {
        AdvisoryDefaultFontScale(
            modifier = modifier,
            mode = mode,
            title = title,
            description = description,
            primaryButton = primaryButton,
            secondaryButton = secondaryButton,
            testTagComponent = testTagComponent,
        )
    }
}

@Suppress("ForbiddenMergeDescendants")
@Composable
private fun AdvisoryDefaultFontScale(
    modifier: Modifier = Modifier,
    mode: AccorAdvisoryMode,
    title: AccorTextValue?,
    description: AccorTextValue?,
    primaryButton: AccorAdvisoryButton?,
    secondaryButton: AccorAdvisoryButton?,
    testTagComponent: String,
) {
    Column(
        modifier = modifier
            .onlyIfNotNull(mode.cornerShape) { clip(it) }
            .background(mode.backgroundMode.getColor())
            .semantics(mergeDescendants = true) {
                if (primaryButton != null && secondaryButton != null) {
                    customActions = buildList {
                        add(
                            CustomAccessibilityAction(label = primaryButton.text) {
                                primaryButton.onClick()
                                true
                            }
                        )
                        add(
                            CustomAccessibilityAction(label = secondaryButton.text) {
                                secondaryButton.onClick()
                                true
                            }
                        )
                    }
                } else if (primaryButton != null) {
                    role = Role.Button
                    onClick(label = primaryButton.text) {
                        primaryButton.onClick()
                        true
                    }
                } else if (secondaryButton != null) {
                    role = Role.Button
                    onClick(label = secondaryButton.text) {
                        secondaryButton.onClick()
                        true
                    }
                }
            }
            .padding(
                start = 8.dp,
                top = 16.dp,
                end = 8.dp,
                bottom = if (primaryButton != null || secondaryButton != null) 8.dp else 0.dp
            )
            .accorTestTag(type = AccorTestTag.Type.Advisory, component = testTagComponent),
    ) {
        Row(
            modifier = Modifier
                .accorFillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AccorIcon(
                imageVector = mode.icon,
                tint = mode.getIconTint(),
                contentDescription = null,
                testTagComponent = "${testTagComponent}Icon",
            )
            Column(
                modifier = Modifier
                    .weight(1F)
                    .align(Alignment.CenterVertically),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (!title.isNullOrBlank()) {
                    AccorText(
                        modifier = Modifier.accorFillMaxWidth(),
                        text = title,
                        style = AccorTextStyle.Body3Strong(),
                        testTagComponent = "${testTagComponent}Title",
                    )
                }
                if (!description.isNullOrBlank()) {
                    AccorText(
                        modifier = Modifier.accorFillMaxWidth(),
                        text = description,
                        style = AccorTextStyle.Body3(),
                        testTagComponent = "${testTagComponent}Description",
                    )
                }
            }
        }
        Buttons(
            primaryButton = primaryButton,
            secondaryButton = secondaryButton,
            testTagComponent = testTagComponent,
        )
    }
}

@Suppress("ForbiddenMergeDescendants")
@Composable
private fun AdvisoryBigFontScale(
    modifier: Modifier = Modifier,
    mode: AccorAdvisoryMode,
    title: AccorTextValue?,
    description: AccorTextValue?,
    primaryButton: AccorAdvisoryButton?,
    secondaryButton: AccorAdvisoryButton?,
    testTagComponent: String,
) {
    Column(
        modifier = modifier
            .onlyIfNotNull(mode.cornerShape) { clip(it) }
            .background(mode.backgroundMode.getColor())
            .semantics(mergeDescendants = true) {
                if (primaryButton != null && secondaryButton != null) {
                    customActions = buildList {
                        add(
                            CustomAccessibilityAction(label = primaryButton.text) {
                                primaryButton.onClick()
                                true
                            }
                        )
                        add(
                            CustomAccessibilityAction(label = secondaryButton.text) {
                                secondaryButton.onClick()
                                true
                            }
                        )
                    }
                } else if (primaryButton != null) {
                    role = Role.Button
                    onClick(label = primaryButton.text) {
                        primaryButton.onClick()
                        true
                    }
                } else if (secondaryButton != null) {
                    role = Role.Button
                    onClick(label = secondaryButton.text) {
                        secondaryButton.onClick()
                        true
                    }
                }
            }
            .padding(
                start = 8.dp,
                top = 16.dp,
                end = 8.dp,
                bottom = if (primaryButton != null || secondaryButton != null) 8.dp else 0.dp
            )
            .accorTestTag(type = AccorTestTag.Type.Advisory, component = testTagComponent),
    ) {
        AccorIcon(
            modifier = Modifier.size(48.dp),
            imageVector = mode.icon,
            tint = mode.getIconTint(),
            contentDescription = null,
            testTagComponent = "${testTagComponent}Icon",
        )
        Spacer(modifier = Modifier.height(8.dp))
        if (!title.isNullOrBlank()) {
            AccorText(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .padding(start = 8.dp),
                text = title,
                style = AccorTextStyle.Body3Strong(),
                testTagComponent = "${testTagComponent}Title",
            )
        }
        if (!description.isNullOrBlank()) {
            AccorText(
                modifier = Modifier
                    .accorFillMaxWidth()
                    .padding(start = 8.dp),
                text = description,
                style = AccorTextStyle.Body3(),
                testTagComponent = "${testTagComponent}Description",
            )
        }
        Buttons(
            primaryButton = primaryButton,
            secondaryButton = secondaryButton,
            testTagComponent = testTagComponent,
        )
    }
}

@Composable
private fun Buttons(
    primaryButton: AccorAdvisoryButton? = null,
    secondaryButton: AccorAdvisoryButton? = null,
    testTagComponent: String,
) {
    val density = LocalDensity.current
    val minHeight = density.run { 16.dp.roundToPx() }

    AccorLayout(
        content = {
            if (primaryButton != null && primaryButton.text.isNotBlank()) {
                Box(modifier = Modifier.layoutId("primaryButton")) {
                    AccorButtonTextLink(
                        text = primaryButton.text,
                        testTagComponent = "${testTagComponent}Primary",
                        onClick = primaryButton.onClick,
                    )
                }
            }
            if (secondaryButton != null && secondaryButton.text.isNotBlank()) {
                Box(modifier = Modifier.layoutId("secondaryButton")) {
                    AccorButtonTextLink(
                        text = secondaryButton.text,
                        testTagComponent = "${testTagComponent}Secondary",
                        onClick = secondaryButton.onClick,
                    )
                }
            }
        },
    ) { measurables, constraints ->
        val primaryButtonPlaceable = measurables
            .firstOrNull { it.layoutId == "primaryButton" }
            ?.measure(constraints)
        val secondaryButtonPlaceable = measurables
            .firstOrNull { it.layoutId == "secondaryButton" }
            ?.measure(constraints)
        val buttonsSpacing = density.run { 8.dp.roundToPx() }
        val buttonsWidth = when {
            primaryButtonPlaceable != null && secondaryButtonPlaceable != null ->
                primaryButtonPlaceable.width + buttonsSpacing + secondaryButtonPlaceable.width

            primaryButtonPlaceable != null && secondaryButtonPlaceable == null -> primaryButtonPlaceable.width
            primaryButtonPlaceable == null && secondaryButtonPlaceable != null -> secondaryButtonPlaceable.width
            else -> 0
        }
        val areButtonsTooLarge = buttonsWidth > constraints.maxWidth

        layout(
            width = constraints.maxWidth,
            height = when {
                primaryButtonPlaceable != null && secondaryButtonPlaceable != null ->
                    primaryButtonPlaceable.height + if (areButtonsTooLarge) secondaryButtonPlaceable.height else 0

                primaryButtonPlaceable != null && secondaryButtonPlaceable == null -> primaryButtonPlaceable.height
                primaryButtonPlaceable == null && secondaryButtonPlaceable != null -> secondaryButtonPlaceable.height
                else -> minHeight
            },
        ) {
            if (!areButtonsTooLarge) {
                primaryButtonPlaceable?.placeRelative(
                    x = constraints.maxWidth - primaryButtonPlaceable.width,
                    y = 0,
                )
                secondaryButtonPlaceable?.placeRelative(
                    x = constraints.maxWidth - buttonsWidth,
                    y = 0,
                )
            } else {
                primaryButtonPlaceable?.placeRelative(
                    x = constraints.maxWidth - primaryButtonPlaceable.width,
                    y = 0,
                )
                secondaryButtonPlaceable?.placeRelative(
                    x = constraints.maxWidth - secondaryButtonPlaceable.width,
                    y = primaryButtonPlaceable?.height ?: 0,
                )
            }
        }
    }
}

data class AccorAdvisoryButton(
    val text: String,
    val onClick: () -> Unit,
)

sealed class AccorAdvisoryMode(
    open val icon: ImageVector,
    open val backgroundMode: AccorAdvisoryBackgroundMode,
    val cornerShape: CornerBasedShape?,
) {

    data class Information(
        override val backgroundMode: AccorAdvisoryBackgroundMode = AccorAdvisoryBackgroundMode.SECONDARY,
        val cornerMode: AccorAdvisoryCornerMode,
    ) : AccorAdvisoryMode(
        icon = AccorIcons.Info,
        backgroundMode = backgroundMode,
        cornerShape = cornerMode.cornerShape,
    )

    data class Warning(
        override val backgroundMode: AccorAdvisoryBackgroundMode = AccorAdvisoryBackgroundMode.SECONDARY,
        val cornerMode: AccorAdvisoryCornerMode,
    ) : AccorAdvisoryMode(
        icon = AccorIcons.Warning,
        backgroundMode = backgroundMode,
        cornerShape = cornerMode.cornerShape,
    )

    data class Error(
        override val backgroundMode: AccorAdvisoryBackgroundMode = AccorAdvisoryBackgroundMode.SECONDARY,
        val cornerMode: AccorAdvisoryCornerMode,
    ) : AccorAdvisoryMode(
        icon = AccorIcons.Error,
        backgroundMode = backgroundMode,
        cornerShape = cornerMode.cornerShape,
    )

    data class Custom(
        override val icon: ImageVector,
        override val backgroundMode: AccorAdvisoryBackgroundMode = AccorAdvisoryBackgroundMode.SECONDARY,
        val iconTint: Color,
        val cornerMode: AccorAdvisoryCornerMode,
    ) : AccorAdvisoryMode(
        icon = icon,
        backgroundMode = backgroundMode,
        cornerShape = cornerMode.cornerShape,
    )

    @Composable
    fun getIconTint() = when (this) {
        is Information -> AccorColor.NewColors.Primary
        is Warning -> Color.Unspecified
        is Error -> AccorColor.NewColors.Danger
        is Custom -> iconTint
    }

    enum class AccorAdvisoryCornerMode(val cornerShape: CornerBasedShape?) {

        SQUARE(null),
        ROUNDED(RoundedCornerShape(6.dp)),
    }

    enum class AccorAdvisoryBackgroundMode {

        PRIMARY,
        SECONDARY,
        TERTIARY,
        ;

        @Composable
        fun getColor() = when (this) {
            PRIMARY -> AccorColor.NewColors.Surface
            SECONDARY -> AccorColor.NewColors.SurfaceContainerMid
            TERTIARY -> AccorColor.NewColors.SurfaceContainerHigh
        }
    }
}

@AccorPreviews
@Composable
private fun SquareCornerWithShortTextWithNoButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.Html("Short <i>title</i> with <b> HTML </b>"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.Markdown(
                    value = "Short [title with markdown]()",
                    contentDescription = "Short title with markdown",
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                description = AccorTextValue.String("Short description"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                description = AccorTextValue.String("Short description"),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SquareCornerWithLongTextWithNoButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String("Short description"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SquareCornerWithShortTextWithOneButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SquareCornerWithLongTextWithOneButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SquareCornerWithShortTextWithTwoButtonsPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String("Short title"),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun SquareCornerWithLongTextWithTwoButtonsPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.SQUARE,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun RoundedCornerWithShortTextWithNoButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                description = AccorTextValue.String("Short description"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                description = AccorTextValue.String("Short description"),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun RoundedCornerWithLongTextWithNoButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String("Short description"),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun RoundedCornerWithShortTextWithOneButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun RoundedCornerWithLongTextWithOneButtonPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun RoundedCornerWithShortTextWithTwoButtonsPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String("Short title"),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun RoundedCornerWithLongTextWithTwoButtonsPreview() {
    AccorTheme {
        Column(modifier = Modifier.accorFillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AccorAdvisory(
                mode = AccorAdvisoryMode.Information(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Warning(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String("Short description"),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Error(
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
            AccorAdvisory(
                mode = AccorAdvisoryMode.Custom(
                    icon = Icons.Filled.Home,
                    iconTint = AccorColor.NewColors.Accent,
                    backgroundMode = AccorAdvisoryMode.AccorAdvisoryBackgroundMode.SECONDARY,
                    cornerMode = AccorAdvisoryCornerMode.ROUNDED,
                ),
                title = AccorTextValue.String(
                    "Very long title - Very long title - Very long title - Very long title\n" +
                        "Very long title - Very long title - Very long title - Very long title"
                ),
                description = AccorTextValue.String(
                    "Very long description - Very long description - Very long description" +
                        " - Very long description"
                ),
                primaryButton = AccorAdvisoryButton(
                    text = "Very very long primary button",
                    onClick = {},
                ),
                secondaryButton = AccorAdvisoryButton(
                    text = "Very very long secondary button",
                    onClick = {},
                ),
                testTagComponent = "",
            )
        }
    }
}
