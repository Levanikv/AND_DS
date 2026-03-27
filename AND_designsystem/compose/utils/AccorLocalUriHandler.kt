@file:Suppress("CompositionLocalAllowlist")

package com.accor.designsystem.compose.utils

import androidx.compose.runtime.staticCompositionLocalOf
import com.accor.tools.logger.Logger

val LocalAccorUriHandler = staticCompositionLocalOf<AccorUriHandler> {
    object : AccorUriHandler {
        override fun openUrlInWebView(
            url: String,
            title: String?,
            subtitle: String?,
            overrideTitleFromPageContent: Boolean,
            isInDarkTheme: Boolean?,
        ) {
            Logger.reportOrCrash(RuntimeException("LocalAccorUriHandler not specified"))
        }

        override fun openUrlInExternalActivity(url: String) {
            Logger.reportOrCrash(RuntimeException("LocalAccorUriHandler not specified"))
        }

        override fun openUrlInBrowser(url: String) {
            Logger.reportOrCrash(RuntimeException("LocalAccorUriHandler not specified"))
        }

        override fun openUrlInCustomTab(url: String, showTitle: Boolean, isInDarkTheme: Boolean) {
            Logger.reportOrCrash(RuntimeException("LocalAccorUriHandler not specified"))
        }
    }
}

interface AccorUriHandler {

    fun openUrlInWebView(
        url: String,
        title: String? = null,
        subtitle: String? = null,
        overrideTitleFromPageContent: Boolean = false,
        isInDarkTheme: Boolean? = null,
    )

    fun openUrlInExternalActivity(url: String)

    fun openUrlInBrowser(url: String)

    fun openUrlInCustomTab(
        url: String,
        showTitle: Boolean = false,
        isInDarkTheme: Boolean = false,
    )
}
