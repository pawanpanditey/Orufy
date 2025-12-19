package com.aeroid.orufy.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes() {
    @Serializable
    data object HomeScreen: Routes()
    @Serializable
    data class WebviewScreen(val url: String): Routes()
    @Serializable
    data object HistoryScreen: Routes()
}