@file:Suppress("LongMethod")

package com.accor.designsystem.compose

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorColor.NewColors.Accent
import com.accor.designsystem.compose.AccorColor.NewColors.SurfaceContainerHigh
import com.accor.designsystem.compose.card.AccorCard
import com.accor.designsystem.compose.card.AccorCardDefaults
import com.accor.designsystem.compose.modifier.aspectRatio.AccorAspectRatio
import com.accor.designsystem.compose.modifier.aspectRatio.accorAspectRatio
import com.accor.designsystem.compose.scaffold.BottomSheetCornerRadius
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.accorFillMaxWidth

@Suppress("MagicNumber")
object AccorShapes {

    val linearProgressIndicator = RoundedCornerShape(50)
    val button = RoundedCornerShape(50)
    val bottomSheet = RoundedCornerShape(topStart = BottomSheetCornerRadius, topEnd = BottomSheetCornerRadius)
    val navigationBarItemIconBackground = RoundedCornerShape(50)
    val placeholderSmall = RoundedCornerShape(2.dp)
    val placeholderMedium = RoundedCornerShape(4.dp)
    val placeholderRound = CircleShape
    val placeholderRectangle = RoundedCornerShape(0.dp)
    val small = RoundedCornerShape(4.dp)
    val medium = RoundedCornerShape(8.dp)
    val large = RoundedCornerShape(16.dp)
    val comma = RoundedCornerShape(
        topStart = 0.dp,
        topEnd = 0.dp,
        bottomEnd = 24.dp,
        bottomStart = 0.dp,
    )
    val commaSmall = RoundedCornerShape(
        topStart = 4.dp,
        topEnd = 4.dp,
        bottomEnd = 2.dp,
        bottomStart = 8.dp
    )
    val commaLarge = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomEnd = 4.dp,
        bottomStart = 32.dp
    )
}

@Preview(name = "Shapes (Light)", uiMode = UI_MODE_NIGHT_NO, group = "Light")
@Preview(name = "Shapes (Dark)", uiMode = UI_MODE_NIGHT_YES, group = "Dark")
@Composable
private fun Shapes() {
    AccorTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colors.background),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LinearProgressIndicator(
                modifier = Modifier
                    .padding(8.dp)
                    .clip(AccorShapes.linearProgressIndicator),
                color = Accent,
                backgroundColor = SurfaceContainerHigh,
                progress = 0.7f,
            )
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.button,
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("Button"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.bottomSheet,
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("BottomSheet"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.navigationBarItemIconBackground,
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("NavigationBarItemIconBackground"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.placeholderSmall,
                colors = AccorCardDefaults.elevatedCardColors(containerColor = SurfaceContainerHigh),
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("PlaceholderSmall"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.placeholderMedium,
                colors = AccorCardDefaults.elevatedCardColors(containerColor = SurfaceContainerHigh),
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("PlaceholderMedium"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier
                    .accorFillMaxWidth(fraction = 0.5F)
                    .padding(8.dp)
                    .accorAspectRatio(AccorAspectRatio.RATIO_1_1),
                shape = AccorShapes.placeholderRound,
                colors = AccorCardDefaults.elevatedCardColors(containerColor = SurfaceContainerHigh),
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier
                        .padding(8.dp)
                        .wrapContentHeight(Alignment.CenterVertically),
                    text = AccorTextValue.String(
                        value = "PlaceholderRound",
                        textAlign = TextAlign.Center,
                    ),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.placeholderRectangle,
                colors = AccorCardDefaults.elevatedCardColors(containerColor = SurfaceContainerHigh),
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("PlaceholderRectangle"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.small,
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(8.dp),
                    text = AccorTextValue.String("Small"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.medium,
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(16.dp),
                    text = AccorTextValue.String("Medium"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
            AccorCard(
                modifier = Modifier.padding(8.dp),
                shape = AccorShapes.large,
                testTagComponent = "",
            ) {
                AccorText(
                    modifier = Modifier.padding(32.dp),
                    text = AccorTextValue.String("Large"),
                    style = AccorTextStyle.Body1(),
                    testTagComponent = "",
                )
            }
        }
    }
}
