package com.accor.designsystem.compose.tree

import android.os.Parcelable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.badge.AccorBadge
import com.accor.designsystem.compose.badge.AccorBadgeStyle
import com.accor.designsystem.compose.divider.AccorDividerHorizontal
import com.accor.designsystem.compose.flow.AccorFlowRow
import com.accor.designsystem.compose.modifier.scroll.accorVerticalScroll
import com.accor.designsystem.compose.surface.AccorSurface
import com.accor.designsystem.compose.text.AccorText
import com.accor.designsystem.compose.text.AccorTextColor
import com.accor.designsystem.compose.text.AccorTextStyle
import com.accor.designsystem.compose.text.AccorTextValue
import com.accor.designsystem.compose.utils.onlyIfNotNull
import com.accor.designsystem.compose.utils.preview.AccorPreviews
import com.accor.designsystem.core.compose.utils.accorClearAndSetSemantics
import com.accor.designsystem.core.compose.utils.accorHideFromAccessibility
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.parcelize.Parcelize

@Composable
fun AccorTree(
    modifier: Modifier = Modifier,
    testTagComponent: String,
    title: String? = null,
    subtitle: String? = null,
    shouldUpperCaseSubtitle: Boolean = true,
    subtitleStyle: AccorTextStyle = AccorTextStyle.Chip(color = AccorTextColor.OnSurfaceHigh),
    bullets: ImmutableList<AccorTreeBullet> = persistentListOf(),
    boldBullets: Boolean = false,
) {
    Column(modifier = modifier) {
        if (!title.isNullOrBlank()) {
            AccorText(
                text = AccorTextValue.String(title),
                style = AccorTextStyle.Body2Strong(color = AccorTextColor.OnSurfaceHigh),
                testTagComponent = "${testTagComponent}TopText",
            )
        }
        if (!subtitle.isNullOrBlank() || !bullets.isEmpty()) {
            if (!title.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(24.dp))
            }
            Column(
                modifier = Modifier.accorClearAndSetSemantics {
                    this.contentDescription = generateContentDescription(
                        subtitle = subtitle,
                        bullets = bullets,
                    )
                },
            ) {
                if (!subtitle.isNullOrBlank()) {
                    AccorText(
                        text = AccorTextValue.String(if (shouldUpperCaseSubtitle) subtitle.uppercase() else subtitle),
                        style = subtitleStyle,
                        testTagComponent = "${testTagComponent}DetailsTitle",
                    )
                    if (!bullets.isEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
                bullets.forEachIndexed { index, bullet ->
                    if (index > 0) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Bullet(
                        boldBullets = boldBullets,
                        item = bullet,
                        testTagComponent = "$testTagComponent#$index",
                    )
                }
            }
        }
    }
}

private fun generateContentDescription(
    subtitle: String? = null,
    bullets: ImmutableList<AccorTreeBullet> = persistentListOf(),
): String {
    return buildList {
        if (!subtitle.isNullOrBlank()) {
            add(subtitle)
        }
        addAll(
            bullets.map { bullet ->
                bullet.badge?.let {
                    "${bullet.label} (${bullet.badge})"
                } ?: bullet.label
            }
        )
    }.joinToString(separator = ". ", postfix = ". ")
}

@Composable
private fun Bullet(
    boldBullets: Boolean,
    item: AccorTreeBullet,
    testTagComponent: String,
) {
    Row {
        Spacer(modifier = Modifier.width(8.dp))
        AccorText(
            modifier = Modifier.accorHideFromAccessibility(),
            text = AccorTextValue.String("•"),
            style = AccorTextStyle.Body3(),
            testTagComponent = "${testTagComponent}ItemBullet",
        )
        Spacer(modifier = Modifier.width(8.dp))
        AccorFlowRow(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            AccorText(
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .onlyIfNotNull(item.badge) { padding(end = 8.dp) },
                text = AccorTextValue.String(item.label),
                style = if (boldBullets) AccorTextStyle.Body3Strong() else AccorTextStyle.Body3(),
                testTagComponent = "${testTagComponent}ItemLabel",
            )
            if (item.badge != null) {
                AccorBadge(
                    modifier = Modifier.align(Alignment.CenterVertically),
                    text = item.badge,
                    style = AccorBadgeStyle.NeutralMid,
                    testTagComponent = "${testTagComponent}ItemExtra",
                )
            }
        }
    }
}

@Parcelize
data class AccorTreeBullet(
    val label: String,
    val badge: String? = null,
) : Parcelable

@Suppress("LongMethod")
@AccorPreviews
@Composable
private fun Preview() {
    AccorTheme {
        AccorSurface(containerColor = MaterialTheme.colors.background) {
            Column(
                modifier = Modifier
                    .accorVerticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                AccorTree(
                    testTagComponent = "section0",
                    title = "Air conditionné • Services pour personnes à mobilité réduite",
                    subtitle = "Informations hôtel",
                    bullets = persistentListOf(
                        AccorTreeBullet(
                            label = "285 chambres",
                            badge = null,
                        ),
                    ),
                )
                AccorDividerHorizontal()
                AccorTree(
                    testTagComponent = "section1",
                    title = "Titre tout seul",
                )
                AccorDividerHorizontal()
                AccorTree(
                    testTagComponent = "section2",
                    subtitle = "Langues parlées à l'hôtel",
                    bullets = persistentListOf(
                        AccorTreeBullet(
                            label = "Chinois Mandarin",
                            badge = null,
                        ),
                        AccorTreeBullet(
                            label = "Portugais",
                            badge = null,
                        ),
                        AccorTreeBullet(
                            label = "Portugais",
                            badge = null,
                        ),
                        AccorTreeBullet(
                            label = "Portugais",
                            badge = "En supplément",
                        ),
                    ),
                )
                AccorDividerHorizontal()
                AccorTree(
                    testTagComponent = "section3",
                    subtitle = "Langues parlées à l'hôtel",
                    bullets = persistentListOf(
                        AccorTreeBullet(
                            label = "Chinois Mandarin",
                            badge = null,
                        ),
                        AccorTreeBullet(
                            label = "Portugais",
                            badge = null,
                        ),
                    ),
                )
                AccorDividerHorizontal()
                AccorTree(
                    testTagComponent = "section4",
                    subtitle = "Sous titre tout seul",
                )
                AccorDividerHorizontal()
                AccorTree(
                    testTagComponent = "section5",
                    bullets = persistentListOf(
                        AccorTreeBullet(
                            label = "Bullet toute seule",
                            badge = null,
                        ),
                    ),
                )
            }
        }
    }
}
