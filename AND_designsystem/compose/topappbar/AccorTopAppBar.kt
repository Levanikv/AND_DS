package com.accor.designsystem.compose.topappbar

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.TopAppBarState
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.accor.designsystem.compose.AccorTypography.caption
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.tooltip.AccorRichTooltip
import com.accor.designsystem.compose.tooltip.AccorTooltip
import com.accor.designsystem.compose.tooltip.AccorTooltipAction
import com.accor.designsystem.compose.utils.OnSafeClick
import com.accor.designsystem.compose.utils.spMaxScale
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import kotlinx.collections.immutable.ImmutableList

@Composable
fun AccorTopAppBarActions(
    modifier: Modifier = Modifier,
    actions: ImmutableList<TopAppBarAction>,
    actionBackgroundColor: Color? = null,
) {
    Row(modifier = modifier) {
        actions.forEach { action ->
            AccorTopAppBarAction(
                action = action,
                actionBackgroundColor = actionBackgroundColor,
            )
        }
    }
}

@Composable
private fun AccorTopAppBarAction(
    modifier: Modifier = Modifier,
    action: TopAppBarAction,
    actionBackgroundColor: Color? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val onSafeClick = remember { OnSafeClick() }

    when (action.backgroundMode) {
        is TopAppBarAction.BackgroundMode.None -> {
            Tooltip(
                modifier = modifier
                    .accorClearAndSetSemantics {
                        role = Role.Button
                        contentDescription = action.contentDescription
                        onClick {
                            onSafeClick.onClick(action.onClick)
                            true
                        }
                    },
                interactionSource = interactionSource,
                action = action,
            ) {
                if (action.label == null) {
                    IconButton(
                        modifier = Modifier
                            .accorTestTag(type = AccorTestTag.Type.Button, component = action.testTagComponent),
                        interactionSource = interactionSource,
                        enabled = action.isEnabled,
                        onClick = { onSafeClick.onClick(action.onClick) },
                    ) {
                        Icon(
                            imageVector = action.icon,
                            contentDescription = action.contentDescription,
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .accorTestTag(type = AccorTestTag.Type.Button, component = action.testTagComponent)
                            .minimumInteractiveComponentSize()
                            .size(40.dp)
                            .clickable(
                                role = Role.Button,
                                enabled = action.isEnabled,
                                interactionSource = interactionSource,
                                indication = ripple(bounded = false, radius = 20.dp),
                                onClick = { onSafeClick.onClick(action.onClick) },
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(
                            modifier = Modifier
                                .weight(1F)
                                .sizeIn(maxHeight = 24.dp),
                            imageVector = action.icon,
                            contentDescription = action.contentDescription,
                        )
                        IconText(
                            label = action.label,
                            testTagComponent = action.testTagComponent,
                        )
                    }
                }
            }
        }

        is TopAppBarAction.BackgroundMode.Circle -> {
            Tooltip(
                modifier = modifier,
                interactionSource = interactionSource,
                action = action,
            ) {
                if (action.label == null) {
                    FilledIconButton(
                        modifier = Modifier
                            .accorTestTag(type = AccorTestTag.Type.Button, component = action.testTagComponent),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = actionBackgroundColor?.copy(alpha = 0.4F) ?: Color.Unspecified,
                        ),
                        enabled = action.isEnabled,
                        interactionSource = interactionSource,
                        onClick = { onSafeClick.onClick(action.onClick) },
                    ) {
                        Icon(
                            modifier = Modifier.padding(action.backgroundMode.paddingValues),
                            imageVector = action.icon,
                            contentDescription = action.contentDescription,
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .accorTestTag(type = AccorTestTag.Type.Button, component = action.testTagComponent)
                            .minimumInteractiveComponentSize()
                            .size(40.dp)
                            .background(
                                color = actionBackgroundColor?.copy(alpha = 0.4F) ?: Color.Unspecified,
                                shape = CircleShape,
                            )
                            .clickable(
                                role = Role.Button,
                                enabled = action.isEnabled,
                                interactionSource = interactionSource,
                                indication = ripple(bounded = false, radius = 20.dp),
                                onClick = { onSafeClick.onClick(action.onClick) },
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(
                            modifier = Modifier
                                .weight(1F)
                                .sizeIn(maxHeight = 24.dp),
                            imageVector = action.icon,
                            contentDescription = action.contentDescription,
                        )
                        IconText(
                            label = action.label,
                            testTagComponent = action.testTagComponent,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun IconText(
    modifier: Modifier = Modifier,
    label: String,
    testTagComponent: String,
) {
    val caption = caption.copy(
        color = LocalContentColor.current,
        fontSize = caption.fontSize.spMaxScale(TOP_APP_BAR_ACTION_LABEL_MAX_FONT_SCALE),
    )
    var textStyle by remember(caption) { mutableStateOf(caption) }
    var readyToDraw by remember { mutableStateOf(false) }
    val fontSizeMax = 10.sp.spMaxScale(TOP_APP_BAR_ACTION_LABEL_MAX_FONT_SCALE)

    Text(
        modifier = modifier
            .accorTestTag(type = AccorTestTag.Type.Text, component = testTagComponent)
            .padding(horizontal = 2.dp)
            .drawWithContent { if (readyToDraw) drawContent() },
        text = label,
        maxLines = 1,
        softWrap = false,
        textAlign = TextAlign.Center,
        onTextLayout = { textLayoutResult ->
            if (textStyle.fontSize > fontSizeMax && textLayoutResult.didOverflowWidth) {
                textStyle = textStyle.copy(fontSize = textStyle.fontSize * 0.9)
            } else {
                readyToDraw = true
            }
        },
        style = textStyle,
    )
}

@Composable
private fun Tooltip(
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource,
    action: TopAppBarAction,
    content: @Composable () -> Unit,
) {
    val actionText = action.tooltip?.actionText

    AccorTooltip(
        modifier = modifier,
        label = action.label ?: action.contentDescription,
        positioning = TooltipAnchorPosition.Below,
        testTagComponent = "${action.testTagComponent}Tooltip",
    ) {
        AccorRichTooltip(
            isVisible = action.tooltip != null,
            title = action.tooltip?.title ?: AccorTextValue.String(""),
            message = action.tooltip?.message ?: AccorTextValue.String(""),
            action = if (actionText.isNullOrBlank() || action.tooltip.onActionClick == null) null
            else AccorTooltipAction(text = actionText, onClick = action.tooltip.onActionClick),
            interactionSource = interactionSource,
            testTagComponent = "${action.testTagComponent}Tooltip",
            onDismiss = action.tooltip?.onDismiss ?: {},
            content = content,
        )
    }
}

object AccorTopAppBarDefaults {

    @Composable
    fun pinnedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
    ): TopAppBarScrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(
        state = state,
        canScroll = canScroll,
    )

    @Composable
    fun enterAlwaysScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = spring(stiffness = Spring.StiffnessMediumLow),
        flingAnimationSpec: DecayAnimationSpec<Float>? = rememberSplineBasedDecay(),
    ): TopAppBarScrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )

    @Composable
    fun exitUntilCollapsedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = null,
        flingAnimationSpec: DecayAnimationSpec<Float>? = rememberSplineBasedDecay(),
    ): TopAppBarScrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        state = state,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
        canScroll = canScroll,
    )
}

data class TopAppBarAction(
    val icon: ImageVector,
    val label: String? = null,
    val backgroundMode: BackgroundMode = BackgroundMode.None,
    val isEnabled: Boolean = true,
    val tooltip: Tooltip? = null,
    val contentDescription: String,
    val testTagComponent: String,
    val onClick: () -> Unit,
) {

    sealed interface BackgroundMode {

        data object None : BackgroundMode

        data class Circle(
            val paddingValues: PaddingValues = PaddingValues(),
        ) : BackgroundMode
    }

    data class Tooltip(
        val title: AccorTextValue,
        val message: AccorTextValue,
        val actionText: String? = null,
        val onActionClick: (() -> Unit)? = null,
        val onDismiss: () -> Unit,
    )
}

private const val TOP_APP_BAR_ACTION_LABEL_MAX_FONT_SCALE = 1.5F
val TopAppBarHeight = 64.dp
val TopAppBarMediumHeight = 112.dp
val TopAppBarLargeHeight = 152.dp
