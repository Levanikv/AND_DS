@file:SuppressWarnings("LongMethod", "ComplexMethod", "LongParameterList")

package com.accor.designsystem.compose.topappbar

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.tooltip.AccorTooltip

@Composable
internal fun AccorTopAppBarNavigationIcon(
    modifier: Modifier = Modifier,
    navigationIconMode: AccorTopAppBarNavigationIconMode,
) {
    when (navigationIconMode) {
        is AccorTopAppBarNavigationIconMode.None -> {}
        is AccorTopAppBarNavigationIconMode.Back -> {
            AccorTooltip(
                modifier = modifier,
                label = stringResource(navigationIconMode.tooltipLabel),
                positioning = TooltipAnchorPosition.Below,
                testTagComponent = "${navigationIconMode.testTagComponent}Tooltip",
            ) {
                IconButton(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Button,
                        component = navigationIconMode.testTagComponent,
                    ),
                    onClick = navigationIconMode.onClick,
                ) {
                    Icon(
                        imageVector = navigationIconMode.icon,
                        contentDescription = stringResource(navigationIconMode.contentDescription),
                    )
                }
            }
        }

        is AccorTopAppBarNavigationIconMode.Close -> {
            AccorTooltip(
                modifier = modifier,
                label = stringResource(navigationIconMode.tooltipLabel),
                positioning = TooltipAnchorPosition.Below,
                testTagComponent = "${navigationIconMode.testTagComponent}Tooltip",
            ) {
                IconButton(
                    modifier = Modifier.accorTestTag(
                        type = AccorTestTag.Type.Button,
                        component = navigationIconMode.testTagComponent,
                    ),
                    onClick = navigationIconMode.onClick,
                ) {
                    Icon(
                        imageVector = navigationIconMode.icon,
                        contentDescription = stringResource(navigationIconMode.contentDescription),
                    )
                }
            }
        }
    }
}
