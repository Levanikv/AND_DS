@file:Suppress("LongParameterList", "LongMethod", "DestructuringDeclarationWithTooManyEntries")

package com.accor.designsystem.compose.voucher

import androidx.compose.animation.core.EaseOutQuart
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.max
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.constraintlayout.compose.atLeastWrapContent
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorColor.NewColors.OnInverse
import com.accor.designsystem.compose.AccorColor.NewColors.OnLoyaltyContainerLow
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.aspectRatio.AccorAspectRatio
import com.accor.designsystem.compose.modifier.scroll.accorVerticalScroll
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.shape.VoucherShape
import com.accor.designsystem.compose.shape.VoucherShape.Mode.OnlyBottom
import com.accor.designsystem.compose.shape.VoucherShape.Mode.OnlyEnd
import com.accor.designsystem.compose.shape.VoucherShape.Mode.OnlyStart
import com.accor.designsystem.compose.shape.VoucherShape.Mode.OnlyTop
import com.accor.designsystem.compose.shape.VoucherShape.Mode.StartAndEnd
import com.accor.designsystem.compose.shape.VoucherShape.Mode.TopAndBottom
import com.accor.designsystem.compose.surface.AccorSurface
import com.accor.designsystem.compose.utils.VibrationType
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.onlyIf
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.compose.utils.toDp
import com.accor.designsystem.compose.utils.toPx
import com.accor.designsystem.compose.utils.vibrate
import com.accor.designsystem.core.compose.utils.accorAnimateTo
import com.accor.designsystem.core.compose.utils.rememberAnimatable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AccorVoucher(
    modifier: Modifier = Modifier,
    mode: AccorVoucherMode,
    elevation: Dp = 2.dp,
    testTagComponent: String,
) {
    when (mode) {
        is AccorVoucherMode.VerticalRedeemable -> {
            AccorVoucherVerticalRedeemable(
                modifier = modifier.accorTestTag(type = AccorTestTag.Type.View, component = testTagComponent),
                mode = mode,
                elevation = elevation,
            )
        }

        is AccorVoucherMode.VerticalNotRedeemable -> {
            AccorVoucherVerticalNotRedeemable(
                modifier = modifier.accorTestTag(type = AccorTestTag.Type.View, component = testTagComponent),
                mode = mode,
                elevation = elevation,
            )
        }

        is AccorVoucherMode.HorizontalRedeemable -> {
            AccorVoucherHorizontalRedeemable(
                modifier = modifier.accorTestTag(type = AccorTestTag.Type.View, component = testTagComponent),
                mode = mode,
                elevation = elevation,
            )
        }

        is AccorVoucherMode.HorizontalNotRedeemable -> {
            AccorVoucherHorizontalNotRedeemable(
                modifier = modifier.accorTestTag(type = AccorTestTag.Type.View, component = testTagComponent),
                mode = mode,
                elevation = elevation,
            )
        }
    }
}

@Composable
private fun AccorVoucherVerticalRedeemable(
    modifier: Modifier = Modifier,
    mode: AccorVoucherMode.VerticalRedeemable,
    elevation: Dp = 2.dp,
) {
    val context = LocalContext.current
    val maxSpacingHeight = 24.dp.toPx()
    val separatorHeight = 2.dp.toPx()
    val separatorDashSpacing = 6.dp.toPx()
    val separatorColor: Color = mode.separatorColorMode.getColor()
    val scaleY by rememberAnimatable(initialValue = 1F)
    val spacingHeight by rememberAnimatable(initialValue = 0F)
    val rotation by rememberAnimatable(initialValue = 0F)
    var hasPlayedAnimation by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(mode.isRedeemed) {
        if (hasPlayedAnimation) {
            scaleY.snapTo(REDEEM_ANIMATION_FINAL_VALUE)
            spacingHeight.snapTo(maxSpacingHeight)
            rotation.snapTo(REDEEM_ANIMATION_FINAL_VALUE)
        } else if (mode.isRedeemed) {
            hasPlayedAnimation = true
            launch {
                delay((REDEEM_ANIMATION_DELAY + REDEEM_ANIMATION_SCALE_DURATION).toLong())
                context.vibrate(VibrationType.Success)
            }
            delay(REDEEM_ANIMATION_DELAY.toLong())
            launch {
                scaleY.accorAnimateTo(
                    targetValue = 1.07F,
                    animationSpec = tween(
                        durationMillis = REDEEM_ANIMATION_SCALE_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
                scaleY.accorAnimateTo(
                    targetValue = REDEEM_ANIMATION_FINAL_VALUE,
                    animationSpec = tween(
                        durationMillis = REDEEM_ANIMATION_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
            }
            launch {
                spacingHeight.accorAnimateTo(
                    targetValue = maxSpacingHeight,
                    animationSpec = tween(
                        delayMillis = REDEEM_ANIMATION_SCALE_DURATION,
                        durationMillis = REDEEM_ANIMATION_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
            }
            launch {
                rotation.accorAnimateTo(
                    targetValue = REDEEM_ANIMATION_FINAL_VALUE,
                    animationSpec = tween(
                        delayMillis = REDEEM_ANIMATION_SCALE_DURATION,
                        durationMillis = REDEEM_ANIMATION_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
            }
        } else {
            scaleY.snapTo(1F)
            spacingHeight.snapTo(0F)
            rotation.snapTo(0F)
        }
    }

    ConstraintLayout(modifier = modifier) {
        val (
            topBackgroundVoucher,
            bottomBackgroundVoucher,
            topContentVoucher,
            bottomContentVoucher,
            spacing,
        ) = createRefs()

        AccorSurface(
            modifier = Modifier.constrainAs(topBackgroundVoucher) {
                this.start.linkTo(topContentVoucher.start)
                this.top.linkTo(topContentVoucher.top)
                this.end.linkTo(topContentVoucher.end)
                this.bottom.linkTo(topContentVoucher.bottom)

                this.width = Dimension.fillToConstraints
                this.height = Dimension.fillToConstraints
            },
            shape = VoucherShape(
                OnlyTop(
                    topCornerRadius = mode.topCornerRadius,
                    bottomCornerRadius = mode.middleCornerRadius,
                )
            ),
            elevation = elevation,
            content = {},
        )

        AccorSurface(
            modifier = Modifier
                .constrainAs(bottomBackgroundVoucher) {
                    this.start.linkTo(bottomContentVoucher.start)
                    this.top.linkTo(bottomContentVoucher.top)
                    this.end.linkTo(bottomContentVoucher.end)
                    this.bottom.linkTo(bottomContentVoucher.bottom)

                    this.width = Dimension.fillToConstraints
                    this.height = Dimension.fillToConstraints
                }
                .graphicsLayer {
                    transformOrigin = TransformOrigin(pivotFractionX = 0F, pivotFractionY = 0F)
                    this.rotationZ = rotation.value
                    this.scaleY = scaleY.value
                },
            shape = VoucherShape(
                OnlyBottom(
                    topCornerRadius = mode.middleCornerRadius,
                    bottomCornerRadius = mode.bottomCornerRadius,
                )
            ),
            elevation = elevation,
            content = {},
        )

        BoxWithConstraints(
            modifier = Modifier
                .constrainAs(topContentVoucher) {
                    this.start.linkTo(parent.start)
                    this.top.linkTo(parent.top)
                    this.end.linkTo(parent.end)

                    this.width = Dimension.fillToConstraints.atLeastWrapContent
                    this.height = Dimension.wrapContent
                }
                .clip(
                    shape = VoucherShape(
                        OnlyTop(
                            topCornerRadius = mode.topCornerRadius,
                            bottomCornerRadius = mode.middleCornerRadius,
                        )
                    )
                )
                .background(MaterialTheme.colors.surface)
                .drawWithContent {
                    drawContent()
                    drawLine(
                        color = separatorColor,
                        start = Offset(x = 0F, y = this.size.height),
                        end = Offset(x = this.size.width, y = this.size.height),
                        pathEffect = PathEffect.dashPathEffect(
                            intervals = floatArrayOf(separatorDashSpacing, separatorDashSpacing),
                        ),
                        strokeWidth = separatorHeight,
                    )
                },
        ) {
            mode.topContent(
                Modifier
                    .accorFillMaxWidth()
                    .defaultMinSize(minHeight = this.maxWidth.div(mode.topContentRatio.value)),
            )
        }

        Spacer(
            modifier = Modifier
                .constrainAs(spacing) {
                    this.start.linkTo(parent.start)
                    this.top.linkTo(topContentVoucher.bottom)
                    this.end.linkTo(parent.end)
                }
                .height(spacingHeight.value.toDp()),
        )

        Box(
            modifier = Modifier
                .constrainAs(bottomContentVoucher) {
                    this.start.linkTo(parent.start)
                    this.top.linkTo(spacing.bottom)
                    this.end.linkTo(parent.end)

                    this.width = Dimension.fillToConstraints.atLeastWrapContent
                    this.height = Dimension.wrapContent
                }
                .graphicsLayer {
                    transformOrigin = TransformOrigin(pivotFractionX = 0F, pivotFractionY = 0F)
                    this.rotationZ = rotation.value
                    this.scaleY = scaleY.value
                }
                .clip(
                    shape = VoucherShape(
                        OnlyBottom(
                            topCornerRadius = mode.middleCornerRadius,
                            bottomCornerRadius = mode.bottomCornerRadius,
                        )
                    )
                )
                .drawWithContent {
                    drawContent()
                    drawLine(
                        color = separatorColor,
                        start = Offset(x = 0F, y = 0F),
                        end = Offset(x = this.size.width, y = 0F),
                        pathEffect = PathEffect.dashPathEffect(
                            intervals = floatArrayOf(separatorDashSpacing, separatorDashSpacing),
                        ),
                        strokeWidth = separatorHeight,
                    )
                },
        ) {
            mode.bottomContent(
                Modifier
                    .accorFillMaxWidth()
                    .defaultMinSize(minHeight = 64.dp),
            )
        }
    }
}

@Composable
private fun AccorVoucherVerticalNotRedeemable(
    modifier: Modifier = Modifier,
    mode: AccorVoucherMode.VerticalNotRedeemable,
    elevation: Dp = 2.dp,
) {
    AccorSurface(
        modifier = modifier,
        shape = VoucherShape(
            mode = TopAndBottom(
                topCornerRadius = mode.topCornerRadius,
                middleCornerRadius = mode.middleCornerRadius,
                bottomCornerRadius = mode.bottomCornerRadius,
            ),
        ),
        elevation = elevation,
        content = mode.content,
    )
}

@Suppress("ModifierReused")
@Composable
private fun AccorVoucherHorizontalRedeemable(
    modifier: Modifier = Modifier,
    mode: AccorVoucherMode.HorizontalRedeemable,
    elevation: Dp = 2.dp,
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    val isLtr = LocalLayoutDirection.current == LayoutDirection.Ltr
    val maxSpacingWidth = 24.dp.toPx()
    val separatorWidth = 2.dp.toPx()
    val separatorDashSpacing = 6.dp.toPx()
    val separatorColor: Color = mode.separatorColorMode.getColor()
    val scaleX by rememberAnimatable(initialValue = 1F)
    val spacingWidth by rememberAnimatable(initialValue = 0F)
    var hasPlayedAnimation by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(mode.isRedeemed) {
        if (hasPlayedAnimation) {
            scaleX.snapTo(REDEEM_ANIMATION_FINAL_VALUE)
            spacingWidth.snapTo(maxSpacingWidth)
        } else if (mode.isRedeemed) {
            hasPlayedAnimation = true
            launch {
                delay(REDEEM_ANIMATION_DELAY.plus(REDEEM_ANIMATION_SCALE_DURATION).toLong())
                context.vibrate(VibrationType.Success)
            }
            delay(REDEEM_ANIMATION_DELAY.toLong())
            launch {
                scaleX.accorAnimateTo(
                    targetValue = 1.1F,
                    animationSpec = tween(
                        durationMillis = REDEEM_ANIMATION_SCALE_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
                scaleX.accorAnimateTo(
                    targetValue = REDEEM_ANIMATION_FINAL_VALUE,
                    animationSpec = tween(
                        durationMillis = REDEEM_ANIMATION_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
            }
            launch {
                spacingWidth.accorAnimateTo(
                    targetValue = maxSpacingWidth,
                    animationSpec = tween(
                        delayMillis = REDEEM_ANIMATION_SCALE_DURATION,
                        durationMillis = REDEEM_ANIMATION_DURATION,
                        easing = EaseOutQuart,
                    ),
                )
            }
        } else {
            scaleX.snapTo(1F)
            spacingWidth.snapTo(0F)
        }
    }

    Box {
        var startHeight by remember { mutableStateOf(Dp.Unspecified) }
        var endHeight by remember { mutableStateOf(Dp.Unspecified) }
        var height by remember { mutableStateOf(Dp.Unspecified) }

        Row(modifier = modifier) {
            mode.startContent(
                Modifier
                    .onlyIf(height.isSpecified) { requiredHeight(height) }
                    .shadow(
                        elevation = elevation, shape = VoucherShape(
                            OnlyStart(
                                startCornerRadius = mode.startCornerRadius,
                                endCornerRadius = mode.middleCornerRadius,
                            )
                        )
                    )
                    .clip(
                        shape = VoucherShape(
                            OnlyStart(
                                startCornerRadius = mode.startCornerRadius,
                                endCornerRadius = mode.middleCornerRadius,
                            )
                        )
                    )
                    .background(MaterialTheme.colors.surface),
            )
            Spacer(modifier = Modifier.width(spacingWidth.value.toDp()))
            mode.endContent(
                Modifier
                    .onlyIf(height.isSpecified) { requiredHeight(height) }
                    .graphicsLayer {
                        transformOrigin = TransformOrigin(pivotFractionX = 0F, pivotFractionY = 0F)
                        this.scaleX = scaleX.value
                    }
                    .shadow(
                        elevation = elevation, shape = VoucherShape(
                            OnlyEnd(
                                startCornerRadius = mode.middleCornerRadius,
                                endCornerRadius = mode.endCornerRadius,
                            )
                        )
                    )
                    .clip(
                        shape = VoucherShape(
                            OnlyEnd(
                                startCornerRadius = mode.middleCornerRadius,
                                endCornerRadius = mode.endCornerRadius,
                            )
                        )
                    )
                    .background(MaterialTheme.colors.surface),
            )
        }
        Row(modifier = modifier) {
            mode.startContent(
                Modifier
                    .onPlaced {
                        startHeight = density.run { it.size.height.toDp() }
                        if (endHeight.isSpecified) height = max(startHeight, endHeight)
                    }
                    .onlyIf(height.isSpecified) { requiredHeight(height) }
                    .clip(
                        shape = VoucherShape(
                            OnlyStart(
                                startCornerRadius = mode.startCornerRadius,
                                endCornerRadius = mode.middleCornerRadius,
                            )
                        )
                    )
                    .background(MaterialTheme.colors.surface)
                    .drawWithContent {
                        drawContent()
                        drawLine(
                            color = separatorColor,
                            start = Offset(x = if (isLtr) this.size.width else 0F, y = 0F),
                            end = Offset(x = if (isLtr) this.size.width else 0F, y = this.size.height),
                            pathEffect = PathEffect.dashPathEffect(
                                intervals = floatArrayOf(separatorDashSpacing, separatorDashSpacing),
                            ),
                            strokeWidth = separatorWidth,
                        )
                    },
            )
            Spacer(modifier = Modifier.width(spacingWidth.value.toDp()))
            mode.endContent(
                Modifier
                    .onPlaced {
                        endHeight = density.run { it.size.height.toDp() }
                        if (startHeight.isSpecified) height = max(startHeight, endHeight)
                    }
                    .onlyIf(height.isSpecified) { requiredHeight(height) }
                    .graphicsLayer {
                        transformOrigin = TransformOrigin(pivotFractionX = 0F, pivotFractionY = 0F)
                        this.scaleX = scaleX.value
                    }
                    .clip(
                        shape = VoucherShape(
                            OnlyEnd(
                                startCornerRadius = mode.middleCornerRadius,
                                endCornerRadius = mode.endCornerRadius,
                            )
                        )
                    )
                    .background(MaterialTheme.colors.surface)
                    .drawWithContent {
                        drawContent()
                        drawLine(
                            color = separatorColor,
                            start = Offset(x = if (isLtr) 0F else this.size.width, y = 0F),
                            end = Offset(x = if (isLtr) 0F else this.size.width, y = this.size.height),
                            pathEffect = PathEffect.dashPathEffect(
                                intervals = floatArrayOf(separatorDashSpacing, separatorDashSpacing),
                            ),
                            strokeWidth = separatorWidth,
                        )
                    },
            )
        }
    }
}

@Composable
private fun AccorVoucherHorizontalNotRedeemable(
    modifier: Modifier = Modifier,
    mode: AccorVoucherMode.HorizontalNotRedeemable,
    elevation: Dp = 2.dp,
) {
    AccorSurface(
        modifier = modifier,
        shape = VoucherShape(
            mode = StartAndEnd(
                startCornerRadius = mode.startCornerRadius,
                middleCornerRadius = mode.middleCornerRadius,
                endCornerRadius = mode.endCornerRadius,
            ),
        ),
        elevation = elevation,
        content = mode.content,
    )
}

sealed interface AccorVoucherMode {

    data class VerticalRedeemable(
        val topCornerRadius: Dp = 16.dp,
        val middleCornerRadius: Dp = 12.dp,
        val bottomCornerRadius: Dp = 16.dp,
        val isRedeemed: Boolean = false,
        val separatorColorMode: AccorVoucherRedeemableSeparatorColorMode =
            AccorVoucherRedeemableSeparatorColorMode.Inverse,
        val topContentRatio: AccorAspectRatio = AccorAspectRatio.RATIO_1_1,
        val topContent: @Composable (Modifier) -> Unit,
        val bottomContent: @Composable (Modifier) -> Unit,
    ) : AccorVoucherMode

    data class VerticalNotRedeemable(
        val topCornerRadius: Dp = 16.dp,
        val middleCornerRadius: Dp = 12.dp,
        val bottomCornerRadius: Dp = 16.dp,
        val content: @Composable () -> Unit,
    ) : AccorVoucherMode

    data class HorizontalRedeemable(
        val startCornerRadius: Dp = 16.dp,
        val middleCornerRadius: Dp = 12.dp,
        val endCornerRadius: Dp = 16.dp,
        val isRedeemed: Boolean = false,
        val separatorColorMode: AccorVoucherRedeemableSeparatorColorMode =
            AccorVoucherRedeemableSeparatorColorMode.Inverse,
        val startContent: @Composable (Modifier) -> Unit,
        val endContent: @Composable (Modifier) -> Unit,
    ) : AccorVoucherMode

    data class HorizontalNotRedeemable(
        val startCornerRadius: Dp = 16.dp,
        val middleCornerRadius: Dp = 12.dp,
        val endCornerRadius: Dp = 16.dp,
        val content: @Composable () -> Unit,
    ) : AccorVoucherMode

    sealed interface AccorVoucherRedeemableSeparatorColorMode {

        object Inverse : AccorVoucherRedeemableSeparatorColorMode

        data class Custom(val color: Color) : AccorVoucherRedeemableSeparatorColorMode

        @Composable
        fun getColor(): Color = when (this) {
            is Inverse -> AccorColor.getColor(light = OnInverse, dark = OnLoyaltyContainerLow)
            is Custom -> this.color
        }
    }
}

private const val REDEEM_ANIMATION_DELAY: Int = 300
private const val REDEEM_ANIMATION_SCALE_DURATION: Int = 800
private const val REDEEM_ANIMATION_DURATION: Int = 500
private const val REDEEM_ANIMATION_FINAL_VALUE: Float = 1F

@AccorPreviews
@Composable
private fun RedeemablePreview() {
    AccorTheme {
        var isRedeemed by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .accorVerticalScroll(rememberScrollState())
                .background(MaterialTheme.colors.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AccorVoucher(
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { isRedeemed = !isRedeemed },
                mode = AccorVoucherMode.VerticalRedeemable(
                    isRedeemed = isRedeemed,
                    topContent = { modifier ->
                        Spacer(
                            modifier = Modifier
                                .background(AccorColor.NewColors.SurfaceContainerHigh)
                                .then(modifier),
                        )
                    },
                    bottomContent = { modifier ->
                        Spacer(
                            modifier = Modifier
                                .background(AccorColor.NewColors.SurfaceContainerHigh)
                                .then(modifier),
                        )
                    },
                ),
                testTagComponent = "",
            )
            AccorVoucher(
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { isRedeemed = !isRedeemed },
                mode = AccorVoucherMode.HorizontalRedeemable(
                    isRedeemed = isRedeemed,
                    startContent = { modifier ->
                        Spacer(
                            modifier = Modifier
                                .then(modifier)
                                .size(width = 100.dp, height = 120.dp)
                                .background(AccorColor.NewColors.SurfaceContainerHigh),
                        )
                    },
                    endContent = { modifier ->
                        Spacer(
                            modifier = Modifier
                                .then(modifier)
                                .height(120.dp)
                                .weight(1F)
                                .background(AccorColor.NewColors.SurfaceContainerHigh),
                        )
                    },
                ),
                testTagComponent = "",
            )
        }
    }
}

@AccorPreviews
@Composable
private fun NotRedeemablePreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colors.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            AccorVoucher(
                mode = AccorVoucherMode.VerticalNotRedeemable {
                    Spacer(
                        modifier = Modifier
                            .height(200.dp)
                            .accorFillMaxWidth()
                            .background(AccorColor.NewColors.LoyaltyContainerLow),
                    )
                },
                testTagComponent = "",
            )
            AccorVoucher(
                mode = AccorVoucherMode.HorizontalNotRedeemable {
                    Spacer(
                        modifier = Modifier
                            .height(200.dp)
                            .accorFillMaxWidth()
                            .background(AccorColor.NewColors.LoyaltyContainerLow),
                    )
                },
                testTagComponent = "",
            )
        }
    }
}
