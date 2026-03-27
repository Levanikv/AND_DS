package com.accor.designsystem.compose.calendar

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.calendar.CalendarDefaults.flingBehavior
import com.accor.designsystem.compose.modifier.aspectRatio.AccorAspectRatio
import com.accor.designsystem.compose.modifier.aspectRatio.accorAspectRatio
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth
import com.accor.designsystem.compose.utils.getEnd
import com.accor.designsystem.compose.utils.getStart
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import java.text.SimpleDateFormat
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun AccorCalendar(
    modifier: Modifier = Modifier,
    stickyHeaderBackgroundColor: Color = AccorColor.NewColors.Surface,
    dateRange: AccorCalendarDateRange,
    nightsRange: AccorCalendarNightsRange? = null,
    selectedDates: AccorCalendarSelectedDateRange,
    onDateSelect: (date: Long) -> Unit,
    userScrollEnabled: Boolean = true,
    shouldScrollToSelectedDate: Boolean,
    onScrollToSelectedDate: () -> Unit,
) {
    val dateContentDescriptionFormat by remember {
        mutableStateOf(SimpleDateFormat("EEEE dd MMMM yyyy", Locale.getDefault()))
    }
    val dateTestTagFormat by remember {
        mutableStateOf(SimpleDateFormat("dd-MM-yy", Locale.getDefault()))
    }
    val state = rememberCalendarState(
        startMonth = dateRange.getStartDate().let {
            YearMonth.of(it.get(Calendar.YEAR), it.get(Calendar.MONTH) + 1)
        },
        endMonth = dateRange.getEndDate().let {
            YearMonth.of(it.get(Calendar.YEAR), it.get(Calendar.MONTH) + 1)
        },
    )
    var minSelectionnableDay by remember { mutableStateOf<Long?>(null) }
    var maxSelectionnableDay by remember { mutableStateOf<Long?>(null) }
    val startSelectedDate = selectedDates.getStartSelectedDate()
    val endSelectedDate = selectedDates.getEndSelectedDate()

    LaunchedEffect(shouldScrollToSelectedDate) {
        if (shouldScrollToSelectedDate && startSelectedDate != null) {
            val month = minOf(MAX_MONTH, startSelectedDate.get(Calendar.MONTH) + 2)
            state.animateScrollToMonth(
                YearMonth.of(startSelectedDate.get(Calendar.YEAR), month)
            )
            onScrollToSelectedDate()
        }
    }
    LaunchedEffect((startSelectedDate?.hashCode() ?: 0) + (nightsRange?.hashCode() ?: 0)) {
        minSelectionnableDay = startSelectedDate?.let { getMinSelectionnableDay(nightsRange, it) }
        maxSelectionnableDay = startSelectedDate?.let { getMaxSelectionnableDay(nightsRange, it, endSelectedDate) }
    }

    LazyColumn(
        modifier = modifier.accorTestTag(type = AccorTestTag.Type.View, component = "calendar"),
        state = state.listState,
        flingBehavior = flingBehavior(isPaged = false, state = state.listState),
        userScrollEnabled = userScrollEnabled,
    ) {
        AccorCalendarMonths(
            monthCount = state.monthIndexCount,
            monthData = { offset -> state.store[offset] },
            dayContent = { day ->
                val date = Date.from(day.date.atStartOfDay(ZoneId.systemDefault()).toInstant()).time

                if (day.position == DayPosition.MonthDate) {
                    AccorCalendarDay(
                        dateContentDescription = dateContentDescriptionFormat.format(date),
                        date = date,
                        value = day.date.dayOfMonth.toString(),
                        status = getDayStatus(
                            startSelectedDate = startSelectedDate,
                            endSelectedDate = endSelectedDate,
                            day = date,
                            dateRange = dateRange,
                            minSelectionnableDay = minSelectionnableDay,
                            maxSelectionnableDay = maxSelectionnableDay,
                        ),
                        testTagComponent = "calendarDay_${dateTestTagFormat.format(date)}",
                        onClick = { dateSelected -> onDateSelect(dateSelected) },
                    )
                } else {
                    Spacer(modifier = Modifier.accorAspectRatio(AccorAspectRatio.RATIO_1_1))
                }
            },
            stickyHeader = { daysOfWeek ->
                Row(
                    modifier = Modifier
                        .accorFillMaxWidth()
                        .background(stickyHeaderBackgroundColor)
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    daysOfWeek.forEach { dayOfWeek ->
                        AccorText(
                            modifier = Modifier
                                .accorHideFromAccessibility()
                                .weight(1F),
                            text = AccorTextValue.String(
                                value = dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                                textAlign = TextAlign.Center,
                            ),
                            style = AccorTextStyle.Body3(),
                            testTagComponent = "dayOfWeek#${dayOfWeek.name}",
                        )
                    }
                }
            },
            monthHeader = { monthData ->
                AccorCalendarMonth(
                    monthLabel = monthData.yearMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                    testTagComponent = "month#${monthData.yearMonth.year}-${monthData.yearMonth.month.value}",
                )
            },
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Suppress("FunctionName")
private fun LazyListScope.AccorCalendarMonths(
    monthCount: Int,
    monthData: (offset: Int) -> CalendarMonth,
    dayContent: @Composable BoxScope.(CalendarDay) -> Unit,
    stickyHeader: (@Composable (List<DayOfWeek>) -> Unit)?,
    monthHeader: (@Composable ColumnScope.(CalendarMonth) -> Unit)?,
) {
    stickyHeader?.let { header ->
        stickyHeader(key = "stickyHeader", contentType = header.hashCode()) {
            val daysOfWeek by remember { mutableStateOf(monthData(0).weekDays.first().map { it.date.dayOfWeek }) }
            header(daysOfWeek)
        }
    }
    items(
        count = monthCount,
        key = { offset -> monthData(offset).yearMonth },
    ) { offset ->
        val month = monthData(offset)
        defaultMonthContainer(month) {
            Column(
                modifier = Modifier
                    .then(Modifier.fillParentMaxWidth())
                    .then(Modifier.wrapContentHeight()),
            ) {
                monthHeader?.invoke(this, month)
                defaultMonthBody(month) {
                    Column(
                        modifier = Modifier
                            .accorFillMaxWidth()
                            .then(Modifier.wrapContentHeight()),
                    ) {
                        for (week in month.weekDays) {
                            Row(
                                modifier = Modifier
                                    .accorFillMaxWidth()
                                    .then(Modifier.wrapContentHeight()),
                            ) {
                                for (day in week) {
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clipToBounds(),
                                    ) {
                                        dayContent(day)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ColumnScope.AccorCalendarMonth(
    monthLabel: String,
    testTagComponent: String,
) {
    Spacer(modifier = Modifier.height(32.dp))
    AccorText(
        modifier = Modifier
            .semantics { heading() }
            .align(Alignment.CenterHorizontally),
        text = AccorTextValue.String(monthLabel),
        style = AccorTextStyle.Body2Strong(),
        testTagComponent = testTagComponent,
    )
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun BoxScope.AccorCalendarDay(
    value: String,
    date: Long,
    dateContentDescription: String,
    status: DayStatus,
    testTagComponent: String,
    onClick: (date: Long) -> Unit,
) {
    val startPadding = status.padding.getStart()
    val endPadding = status.padding.getEnd()

    AccorText(
        modifier = Modifier
            .accorAspectRatio(AccorAspectRatio.RATIO_1_1)
            .padding(
                start = startPadding,
                top = 3.dp,
                end = endPadding,
                bottom = 3.dp,
            )
            .clip(status.shape)
            .run {
                if (status == DayStatus.TODAY) {
                    border(width = 1.dp, color = status.getBackgroundColor(), shape = status.shape)
                } else {
                    background(color = status.getBackgroundColor(), shape = status.shape)
                }
            }
            .wrapContentHeight()
            .padding(
                start = 2.dp + (endPadding - startPadding).coerceAtLeast(0.dp),
                top = 4.dp,
                end = 2.dp + (startPadding - endPadding).coerceAtLeast(0.dp),
                bottom = 4.dp,
            ),
        text = AccorTextValue.String(
            value = value,
            textAlign = TextAlign.Center,
        ),
        style = AccorTextStyle.Body2(
            color = if (MaterialTheme.colors.isLight) status.lightTextColor else status.darkTextColor,
        ),
        testTagComponent = testTagComponent,
    )
    Spacer(
        modifier = Modifier
            .semantics {
                role = Role.Button
                contentDescription = dateContentDescription
            }
            .accorAspectRatio(AccorAspectRatio.RATIO_1_1)
            .padding(3.dp)
            .clip(CircleShape)
            .clickable(onClick = { onClick(date) }),
    )
}

@SuppressWarnings("CyclomaticComplexMethod", "LongParameterList")
private fun getDayStatus(
    startSelectedDate: Calendar?,
    endSelectedDate: Calendar?,
    day: Long,
    dateRange: AccorCalendarDateRange,
    minSelectionnableDay: Long?,
    maxSelectionnableDay: Long?,
): DayStatus {
    val todayDate = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()).time
    return when {
        day < dateRange.getStartDate().time.time || day > dateRange.getEndDate().time.time -> {
            DayStatus.UNSELECTIONNABLE
        }

        endSelectedDate == null && startSelectedDate?.time?.time == day -> {
            DayStatus.SELECTED
        }

        startSelectedDate?.time?.time == day -> {
            DayStatus.SELECTED_START
        }

        endSelectedDate?.time?.time == day -> {
            DayStatus.SELECTED_END
        }

        day == todayDate -> {
            DayStatus.TODAY
        }

        startSelectedDate == null -> {
            DayStatus.SELECTIONNABLE
        }

        minSelectionnableDay != null &&
            endSelectedDate == null &&
            day > startSelectedDate.time.time &&
            day < minSelectionnableDay -> {
            DayStatus.UNSELECTIONNABLE
        }

        endSelectedDate == null &&
            maxSelectionnableDay != null &&
            day > maxSelectionnableDay
            -> {
            DayStatus.UNSELECTIONNABLE
        }

        day < startSelectedDate.time.time -> {
            DayStatus.SELECTIONNABLE
        }

        endSelectedDate != null && day > endSelectedDate.time.time -> {
            DayStatus.SELECTIONNABLE
        }

        endSelectedDate == null && day > startSelectedDate.time.time -> {
            DayStatus.SELECTIONNABLE
        }

        else -> {
            DayStatus.SELECTED_MIDDLE
        }
    }
}

private fun getMinSelectionnableDay(
    nightsRange: AccorCalendarNightsRange?,
    startSelectedDate: Calendar,
): Long? = nightsRange?.min?.let { minNightsRange ->
    Calendar.getInstance(Locale.getDefault()).apply {
        time = startSelectedDate.time
        add(Calendar.DAY_OF_MONTH, minNightsRange)
    }.time.time
}

private fun getMaxSelectionnableDay(
    nightsRange: AccorCalendarNightsRange?,
    startSelectedDate: Calendar,
    endSelectedDate: Calendar?,
): Long? = if (nightsRange?.max != null) {
    Calendar.getInstance(Locale.getDefault()).apply {
        time = startSelectedDate.time
        add(Calendar.DAY_OF_MONTH, nightsRange.max)
    }.time.time
} else if (endSelectedDate == null) {
    Calendar.getInstance(Locale.getDefault()).apply {
        time = startSelectedDate.time
        add(Calendar.DAY_OF_MONTH, MAX_STAY_DURATION_IN_DAYS)
    }.time.time
} else {
    null
}

data class AccorCalendarDateRange(
    private val startDate: Long,
    private val endDate: Long,
) {

    fun getStartDate(): Calendar = Calendar.getInstance().apply {
        time = Date(startDate)
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }

    fun getEndDate(): Calendar = Calendar.getInstance().apply {
        time = Date(endDate)
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
}

data class AccorCalendarSelectedDateRange(
    private val startDate: Long?,
    private val endDate: Long?,
) {

    fun getStartSelectedDate(): Calendar? = startDate?.let {
        Calendar.getInstance().apply {
            time = Date(it)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    fun getEndSelectedDate(): Calendar? = endDate?.let {
        Calendar.getInstance().apply {
            time = Date(it)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }
}

data class AccorCalendarNightsRange(
    val min: Int,
    val max: Int,
)

private enum class DayStatus(
    val lightTextColor: AccorTextColor,
    val darkTextColor: AccorTextColor,
    val shape: Shape,
    val padding: PaddingValues,
) {

    UNSELECTIONNABLE(
        lightTextColor = AccorTextColor.OnSurfaceLow,
        darkTextColor = AccorTextColor.OnSurfaceLow,
        shape = CircleShape,
        padding = PaddingValues(start = 3.dp, end = 3.dp),
    ),
    SELECTIONNABLE(
        lightTextColor = AccorTextColor.OnSurfaceHigh,
        darkTextColor = AccorTextColor.OnSurfaceHigh,
        shape = CircleShape,
        padding = PaddingValues(start = 3.dp, end = 3.dp),
    ),
    UNSELECTIONNABLE_BUT_ONLY_FOR_START_DATE(
        lightTextColor = AccorTextColor.OnSurfaceLow,
        darkTextColor = AccorTextColor.OnSurfaceLow,
        shape = CircleShape,
        padding = PaddingValues(start = 3.dp, end = 3.dp),
    ),
    SELECTED(
        lightTextColor = AccorTextColor.OnInverse,
        darkTextColor = AccorTextColor.OnInverse,
        shape = CircleShape,
        padding = PaddingValues(start = 3.dp, end = 3.dp),
    ),
    TODAY(
        lightTextColor = AccorTextColor.OnSurfaceMid,
        darkTextColor = AccorTextColor.OnSurfaceMid,
        shape = CircleShape,
        padding = PaddingValues(start = 3.dp, end = 3.dp),
    ),
    SELECTED_START(
        lightTextColor = AccorTextColor.OnInverse,
        darkTextColor = AccorTextColor.OnInverse,
        shape = RoundedCornerShape(topStartPercent = 50, bottomStartPercent = 50),
        padding = PaddingValues(start = 3.dp, end = 0.dp),
    ),
    SELECTED_MIDDLE(
        lightTextColor = AccorTextColor.OnInverse,
        darkTextColor = AccorTextColor.OnInverse,
        shape = RectangleShape,
        padding = PaddingValues(start = 0.dp, end = 0.dp),
    ),
    SELECTED_END(
        lightTextColor = AccorTextColor.OnInverse,
        darkTextColor = AccorTextColor.OnInverse,
        shape = RoundedCornerShape(topEndPercent = 50, bottomEndPercent = 50),
        padding = PaddingValues(start = 0.dp, end = 3.dp),
    ),
    ;

    @Composable
    fun getBackgroundColor(): Color = when (this) {
        SELECTED,
        SELECTED_START,
        SELECTED_MIDDLE,
        SELECTED_END,
        TODAY,
            -> AccorColor.NewColors.OnAccentContainer

        SELECTIONNABLE,
        UNSELECTIONNABLE,
        UNSELECTIONNABLE_BUT_ONLY_FOR_START_DATE,
            -> Color.Unspecified
    }
}

private object CalendarDefaults {

    /**
     * The default implementation in [rememberSnapFlingBehavior] snaps to the center of the layout
     * but we want to snap to the start. For example, in a vertical calendar, when the layout size
     * is larger than the item size(e.g two or more visible months), we don't want the item's
     * center to be at the center of the layout when it snaps, instead we want the item's top
     * to be at the top of the layout.
     */
    @OptIn(ExperimentalFoundationApi::class)
    @Composable
    private fun pagedFlingBehavior(state: LazyListState): FlingBehavior {
        val snappingLayout = remember(state) {
            val provider = SnapLayoutInfoProvider(state)
            CalendarSnapLayoutInfoProvider(provider)
        }
        return rememberSnapFlingBehavior(snappingLayout)
    }

    @Composable
    private fun continuousFlingBehavior(): FlingBehavior = ScrollableDefaults.flingBehavior()

    @Composable
    fun flingBehavior(isPaged: Boolean, state: LazyListState): FlingBehavior {
        return if (isPaged) pagedFlingBehavior(state) else continuousFlingBehavior()
    }
}

@ExperimentalFoundationApi
@Suppress("FunctionName")
private fun CalendarSnapLayoutInfoProvider(
    snapLayoutInfoProvider: SnapLayoutInfoProvider,
): SnapLayoutInfoProvider = object : SnapLayoutInfoProvider by snapLayoutInfoProvider {
    /**
     * In compose 1.3, the default was single page snapping (zero), but this changed
     * in compose 1.4 to decayed page snapping which is not great for calendar usage.
     */
    override fun calculateApproachOffset(velocity: Float, decayOffset: Float): Float = 0f
}

private val defaultMonthContainer:
    (@Composable LazyItemScope.(CalendarMonth, container: @Composable () -> Unit) -> Unit) = { _, container ->
    container()
}
private val defaultMonthBody: (@Composable ColumnScope.(CalendarMonth, content: @Composable () -> Unit) -> Unit) =
    { _, content -> content() }

@Preview
@Composable
private fun Preview() {
    AccorTheme {
        var selectedStartDate by remember { mutableStateOf(Date(SOME_DATE)) }
        var selectedEndDate by remember { mutableStateOf<Date?>(null) }

        AccorCalendar(
            modifier = Modifier.background(MaterialTheme.colors.background),
            dateRange = AccorCalendarDateRange(startDate = Date(SOME_DATE).time, endDate = Date(SOME_OTHER_DATE).time),
            nightsRange = AccorCalendarNightsRange(min = 3, max = 8),
            onDateSelect = { date ->
                if (selectedEndDate != null || Date(date).before(selectedStartDate)) {
                    selectedStartDate = Date(date)
                    selectedEndDate = null
                } else {
                    selectedEndDate = Date(date)
                }
            },
            selectedDates = AccorCalendarSelectedDateRange(
                startDate = selectedStartDate.time,
                endDate = selectedEndDate?.time,
            ),
            shouldScrollToSelectedDate = false,
            onScrollToSelectedDate = {}
        )
    }
}

private const val SOME_DATE = 1695500221000
private const val SOME_OTHER_DATE = 1698256318000
private const val MAX_MONTH = 12
const val MAX_STAY_DURATION_IN_DAYS = 30
