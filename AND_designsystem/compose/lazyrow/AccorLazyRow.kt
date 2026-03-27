package com.accor.designsystem.compose.lazyrow

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth

@Composable
fun AccorLazyRow(
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues = PaddingValues(0.dp),
    reverseLayout: Boolean = false,
    horizontalArrangement: Arrangement.Horizontal = if (!reverseLayout) Arrangement.Start else Arrangement.End,
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    shouldSnapItems: Boolean = false,
    userScrollEnabled: Boolean = true,
    content: LazyListScope.() -> Unit,
) {
    LazyRow(
        modifier = modifier,
        state = state,
        contentPadding = contentPadding,
        reverseLayout = reverseLayout,
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = verticalAlignment,
        flingBehavior = if (shouldSnapItems) rememberSnapFlingBehavior(state, SnapPosition.Start)
        else ScrollableDefaults.flingBehavior(),
        userScrollEnabled = userScrollEnabled,
        content = content,
    )
}

@Preview
@Composable
private fun Preview() {
    AccorTheme {
        AccorLazyRow(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
            shouldSnapItems = false,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(items = buildList { repeat(6) { add(it) } }) { index ->
                AccorText(
                    modifier = Modifier
                        .size(300.dp)
                        .background(Color.Red)
                        .wrapContentSize(),
                    text = AccorTextValue.String(
                        value = "$index",
                        textAlign = TextAlign.Center,
                    ),
                    style = AccorTextStyle.Title1,
                    testTagComponent = "",
                )
            }
        }
    }
}

@Preview
@Composable
private fun SnapPreview() {
    AccorTheme {
        AccorLazyRow(
            modifier = Modifier
                .accorFillMaxWidth()
                .background(MaterialTheme.colors.background),
            shouldSnapItems = true,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(items = buildList { repeat(6) { add(it) } }) { index ->
                AccorText(
                    modifier = Modifier
                        .size(300.dp)
                        .background(Color.Red)
                        .wrapContentSize(),
                    text = AccorTextValue.String(
                        value = "$index",
                        textAlign = TextAlign.Center,
                    ),
                    style = AccorTextStyle.Title1,
                    testTagComponent = "",
                )
            }
        }
    }
}
