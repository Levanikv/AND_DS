package com.accor.designsystem.compose.snackbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.accor.designsystem.compose.AccorColor
import com.accor.designsystem.compose.AccorTheme
import com.accor.designsystem.compose.modifier.testtag.AccorTestTag
import com.accor.designsystem.compose.modifier.testtag.accorTestTag
import com.accor.designsystem.compose.utils.accorFillMaxSize
import com.accor.designsystem.compose.utils.preview.AccorPreviews

@Composable
fun AccorSnackbarHost(
    modifier: Modifier = Modifier,
    hostState: SnackbarHostState,
) {
    SnackbarHost(
        modifier = modifier,
        hostState = hostState,
        snackbar = { AccorSnackbar(snackbarData = it) },
    )
}

suspend fun SnackbarHostState.showSnackbar(
    message: String,
    actionLabel: String? = null,
    onActionClick: () -> Unit = {},
    duration: SnackbarDuration = SnackbarDuration.Short,
    onDismissed: () -> Unit,
) {
    showSnackbar(
        message = message,
        actionLabel = actionLabel,
        duration = duration,
    ).also { result ->
        when (result) {
            SnackbarResult.ActionPerformed -> {
                onActionClick()
                onDismissed()
            }

            SnackbarResult.Dismissed -> onDismissed()
        }
    }
}

@Composable
private fun AccorSnackbar(
    modifier: Modifier = Modifier,
    snackbarData: SnackbarData,
) {
    AccorTheme(isInDarkTheme = MaterialTheme.colors.isLight) {
        Snackbar(
            modifier = modifier
                .zIndex(2F)
                .padding(12.dp),
            content = {
                Text(
                    modifier = Modifier.accorTestTag(type = AccorTestTag.Type.Snackbar, component = "message"),
                    text = snackbarData.visuals.message,
                )
            },
            containerColor = MaterialTheme.colors.surface,
            contentColor = MaterialTheme.colors.onSurface,
            action = snackbarData.visuals.actionLabel?.let {
                {
                    TextButton(
                        modifier = Modifier.accorTestTag(
                            type = AccorTestTag.Type.Snackbar,
                            component = "actionButton",
                        ),
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = AccorColor.NewColors.Link,
                        ),
                        onClick = snackbarData::performAction,
                    ) {
                        Text(text = it)
                    }
                }
            },
        )
    }
}

@AccorPreviews
@Composable
private fun WithoutActionPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom,
        ) {
            AccorSnackbar(
                snackbarData = object : SnackbarData {
                    override val visuals: SnackbarVisuals = object : SnackbarVisuals {
                        override val actionLabel: String? = null
                        override val duration: SnackbarDuration = SnackbarDuration.Indefinite
                        override val message: String = "Message"
                        override val withDismissAction: Boolean = false
                    }

                    override fun dismiss() {
                        // do nothing
                    }

                    override fun performAction() {
                        // do nothing
                    }
                },
            )
        }
    }
}

@AccorPreviews
@Composable
private fun WithActionPreview() {
    AccorTheme {
        Column(
            modifier = Modifier
                .accorFillMaxSize()
                .background(MaterialTheme.colors.background),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom,
        ) {
            AccorSnackbar(
                snackbarData = object : SnackbarData {
                    override val visuals: SnackbarVisuals = object : SnackbarVisuals {
                        override val actionLabel: String = "Action"
                        override val duration: SnackbarDuration = SnackbarDuration.Indefinite
                        override val message: String = "Message\nsdfsdf"
                        override val withDismissAction: Boolean = false
                    }

                    override fun dismiss() {
                        // do nothing
                    }

                    override fun performAction() {
                        // do nothing
                    }
                },
            )
        }
    }
}
