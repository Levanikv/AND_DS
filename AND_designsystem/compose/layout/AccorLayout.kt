package com.accor.designsystem.compose.layout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.UiComposable
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Constraints
import com.accor.designsystem.compose.informative.AccorInformative
import com.accor.designsystem.compose.informative.AccorInformativeMode
import com.accor.designsystem.compose.modifier.scroll.accorVerticalScroll
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.utils.LocalAccorTestTagPageContext
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.tools.logger.Logger
import com.accor.translations.R

@Composable
fun AccorLayout(
    modifier: Modifier = Modifier,
    onLayoutCrash: ((informative: @Composable (innerPadding: PaddingValues) -> Unit) -> Unit)? = null,
    content: @Composable @UiComposable () -> Unit,
    measurePolicy: MeasurePolicy,
) {
    var boxZeroConstraintsCounter by rememberSaveable { mutableIntStateOf(0) }
    var layoutZeroConstraintsCounter by rememberSaveable { mutableIntStateOf(0) }

    BoxWithConstraints(modifier = modifier, contentAlignment = Alignment.TopCenter) {
        val context = LocalAccorTestTagPageContext.current
        LaunchedEffect(this.maxWidth, this.maxHeight) {
            if (constraints.isZero) {
                handleZeroConstraints(
                    component = "BoxWithConstraints",
                    counter = "boxZeroConstraintsCounter",
                    context = context,
                    constraints = constraints,
                    zeroConstraintsCounter = boxZeroConstraintsCounter,
                )
                boxZeroConstraintsCounter++
            } else {
                if (boxZeroConstraintsCounter > 0) {
                    Logger.logAndReport(
                        "AccorLayout with constraints",
                        "$context: BoxWithConstraints was fixed by magic." +
                            " Constraints were zero, but not anymore." +
                            "constraints = $constraints. boxZeroConstraintsCounter = $boxZeroConstraintsCounter",
                        IllegalArgumentException(
                            "$context: BoxWithConstraints was fixed by magic. " +
                                "Constraints was zero, but not anymore." +
                                " boxZeroConstraintsCounter = $boxZeroConstraintsCounter"
                        ),
                    )
                }
                boxZeroConstraintsCounter = 0
            }
        }

        if (!constraints.isZero) {
            Layout(
                content = content,
                measurePolicy = { measurables, constraints ->
                    with(measurePolicy) {
                        try {
                            measure(measurables, constraints).also {
                                if (layoutZeroConstraintsCounter > 0) {
                                    Logger.logAndReport(
                                        "AccorLayout with constraints",
                                        "$context: Layout was fixed by magic." +
                                            " Constraints were zero, but not anymore." +
                                            "constraints = $constraints." +
                                            " layoutZeroConstraintsCounter = $layoutZeroConstraintsCounter",
                                        IllegalArgumentException(
                                            "$context: Layout was fixed by magic. " +
                                                "Constraints was zero, but not anymore." +
                                                " layoutZeroConstraintsCounter = $layoutZeroConstraintsCounter"
                                        ),
                                    )
                                }
                                layoutZeroConstraintsCounter = 0
                            }
                        } catch (e: IllegalArgumentException) {
                            onLayoutCrash?.invoke { innerPadding ->
                                Box(modifier = Modifier.accorFillMaxWidth(), contentAlignment = Alignment.TopCenter) {
                                    AccorInformative(
                                        modifier = Modifier
                                            .accorFillMaxWidth(supportLargeScreen = true)
                                            .padding(innerPadding)
                                            .accorVerticalScroll(rememberScrollState()),
                                        mode = AccorInformativeMode.ErrorDefault(
                                            title = stringResource(R.string.common_unknown_error),
                                            message = stringResource(R.string.common_technical_error),
                                        ),
                                        testTagComponent = "accorLayoutZeroConstraints",
                                    )
                                }
                            }
                            handleZeroConstraints(
                                component = "Layout",
                                counter = "layoutZeroConstraintsCounter",
                                context = context,
                                constraints = constraints,
                                zeroConstraintsCounter = layoutZeroConstraintsCounter,
                            )
                            layoutZeroConstraintsCounter++
                            layout(width = 0, height = 0) {}
                        }
                    }
                },
            )
        }
    }
}

private fun handleZeroConstraints(
    component: String,
    counter: String,
    context: AccorTestTag.PageContext?,
    constraints: Constraints,
    zeroConstraintsCounter: Int,
) {
    if (zeroConstraintsCounter == 0) {
        Logger.logAndReport(
            "AccorLayout with constraints",
            """
                $context: $component tries to draw with a zero constraints
                constraint = $constraints", $counter = 0
                We'll wait and hope that the constraints will evolve and fix them by themselves
            """.trimIndent(),
            IllegalArgumentException(
                "$context: $component tries to draw with a zero constraints for the first time. " +
                    "Constraints = $constraints, $counter = 0"
            ),
        )
    } else {
        Logger.logAndReport(
            "AccorLayout with constraints",
            """
                $context: $component tries to draw with a zero constraints: $constraints", for consecutives times !
                Counter: $zeroConstraintsCounter
                The user will probably see a blank screen
            """.trimIndent(),
            IllegalArgumentException(
                "$context: $component tries to draw with a zero constraints. " +
                    "$counter = $zeroConstraintsCounter, Constraints = $constraints"
            ),
        )
    }
}
