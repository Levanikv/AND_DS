package com.accor.designsystem.compose.stay

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorShapes
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.divider.AccorDividerHorizontal
import com.accor.designsystem.compose.divider.AccorDividerMode
import com.accor.designsystem.compose.divider.AccorDividerVertical
import com.accor.designsystem.compose.modifier.placeholder.AccorPlaceholderMode
import com.accor.designsystem.compose.modifier.placeholder.accorPlaceholder
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics

@Composable
fun AccorStayDates(
    modifier: Modifier = Modifier,
    isLoading: Boolean,
    backgroundColor: Color,
    checkInDate: String,
    checkOutDate: String,
    checkInHourLabel: String,
    checkInHour: String? = "",
    checkOutHourLabel: String,
    checkOutHour: String? = "",
    stayDatesContentDescription: String,
    isCheckout: Boolean = false,
) {
    ConstraintLayout(
        modifier = modifier
            .accorPlaceholder(
                isVisible = isLoading,
                mode = AccorPlaceholderMode.Default(shape = AccorShapes.placeholderRectangle),
            )
            .accorFillMaxWidth()
            .accorTestTag(type = AccorTestTag.Type.View, component = "accorStayDates")
            .accorClearAndSetSemantics {
                this.contentDescription = stayDatesContentDescription
            }
            .background(backgroundColor),
    ) {
        val (firstDot, secondDot, lineDots, checkInBloc, checkOutBloc) = createRefs()
        val dotColor = AccorColor.NewColors.OnSurfaceHigh
        val secondDotStrokeWidth = with(LocalDensity.current) { 1.dp.toPx() }
        val checkInOutLineColor = AccorColor.NewColors.SurfaceContainerHigh

        Column(
            modifier = Modifier.constrainAs(checkInBloc) {
                start.linkTo(parent.start, 33.dp)
                top.linkTo(parent.top, 16.dp)
                end.linkTo(parent.end, 16.dp)
                bottom.linkTo(checkOutBloc.top)
                width = Dimension.fillToConstraints
            },
        ) {
            AccorText(
                modifier = Modifier
                    .accorFillMaxWidth(),
                text = AccorTextValue.String(value = checkInDate),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "checkInDate",
            )
            CheckInOutHour(
                label = checkInHourLabel,
                labelTestTag = "checkInFromLabel",
                hour = checkInHour,
                hourTestTag = "checkInHour",
                backgroundColor = backgroundColor,
                lineColor = checkInOutLineColor,
            )
        }
        Column(
            modifier = Modifier.constrainAs(checkOutBloc) {
                start.linkTo(parent.start, 33.dp)
                top.linkTo(checkInBloc.bottom, if (checkInHour != null) 28.dp else 16.dp)
                end.linkTo(parent.end, 16.dp)
                bottom.linkTo(parent.bottom, 16.dp)
                width = Dimension.fillToConstraints
            },
        ) {
            AccorText(
                modifier = Modifier
                    .accorFillMaxWidth(),
                text = AccorTextValue.String(checkOutDate),
                style = AccorTextStyle.Subtitle,
                testTagComponent = "checkOutDate"
            )
            CheckInOutHour(
                label = checkOutHourLabel,
                labelTestTag = "departureByLabel",
                hour = checkOutHour,
                hourTestTag = "checkOutHour",
                backgroundColor = backgroundColor,
                lineColor = checkInOutLineColor,
            )
        }
        Canvas(
            modifier = Modifier
                .constrainAs(firstDot) {
                    start.linkTo(parent.start, 16.dp)
                    top.linkTo(checkInBloc.top)
                    bottom.linkTo(checkInBloc.bottom)
                    width = Dimension.value(9.dp)
                    height = Dimension.value(9.dp)
                },
        ) {
            drawCircle(dotColor)
            if (isCheckout) {
                inset(secondDotStrokeWidth) { drawCircle(backgroundColor) }
            }
        }
        AccorDividerVertical(
            modifier = Modifier
                .constrainAs(lineDots) {
                    start.linkTo(firstDot.start)
                    top.linkTo(firstDot.bottom)
                    end.linkTo(firstDot.end)
                    bottom.linkTo(secondDot.top)
                    width = Dimension.value(1.dp)
                    height = Dimension.fillToConstraints
                },
            mode = AccorDividerMode.DASH,
            color = dotColor,
        )
        Canvas(
            modifier = Modifier
                .constrainAs(secondDot) {
                    start.linkTo(firstDot.start)
                    top.linkTo(checkOutBloc.top)
                    end.linkTo(firstDot.end)
                    bottom.linkTo(checkOutBloc.bottom)
                    width = Dimension.value(9.dp)
                    height = Dimension.value(9.dp)
                },
        ) {
            drawCircle(dotColor)
            if (!isCheckout) {
                inset(secondDotStrokeWidth) { drawCircle(backgroundColor) }
            }
        }
    }
}

@Suppress("LongMethod")
@Composable
private fun CheckInOutHour(
    modifier: Modifier = Modifier,
    label: String,
    labelTestTag: String,
    hour: String?,
    hourTestTag: String,
    backgroundColor: Color,
    lineColor: Color,
) {
    if (hour.isNullOrBlank()) {
        return
    }
    ConstraintLayout(modifier = modifier.accorFillMaxWidth()) {
        val (labelRef, dotsRef, hourRef) = createRefs()
        AccorDividerHorizontal(
            modifier = Modifier
                .constrainAs(dotsRef) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                    width = Dimension.fillToConstraints
                },
            mode = AccorDividerMode.DASH,
            color = lineColor,
        )
        AccorText(
            modifier = Modifier
                .constrainAs(labelRef) {
                    linkTo(start = parent.start, end = hourRef.start, endMargin = 16.dp, bias = 0F)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    width = Dimension.preferredWrapContent
                }
                .background(backgroundColor)
                .padding(end = 8.dp),
            text = AccorTextValue.String(
                value = label,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            ),
            style = AccorTextStyle.Chip(),
            testTagComponent = labelTestTag,
        )
        AccorText(
            modifier = Modifier
                .constrainAs(hourRef) {
                    top.linkTo(parent.top)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                }
                .background(backgroundColor)
                .padding(start = 8.dp)
                .background(MaterialTheme.colors.surface, AccorShapes.button)
                .padding(vertical = 4.dp, horizontal = 8.dp),
            text = AccorTextValue.String(hour),
            style = AccorTextStyle.CaptionStrong(AccorTextColor.OnSurfaceHigh),
            testTagComponent = hourTestTag,
        )
    }
}

@Composable
@AccorPreviews
private fun Preview() {
    AccorTheme {
        AccorStayDates(
            isLoading = false,
            backgroundColor = AccorColor.NewColors.SurfaceContainerMid,
            checkInDate = "Du lundi 02 janvier 2023",
            checkOutDate = "Au mercredi 04 janvier 2024",
            checkInHour = "12:00",
            checkInHourLabel = "CHECK-IN A PARTIR DE ",
            checkOutHour = "14:00",
            checkOutHourLabel = "CHECK-OUT JUSQU'A",
            stayDatesContentDescription = "contentDescription",
        )
    }
}
