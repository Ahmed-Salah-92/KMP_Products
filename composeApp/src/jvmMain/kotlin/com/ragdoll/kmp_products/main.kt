package com.ragdoll.kmp_products

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "KMP_Products",
    ) {
        App()
    }
}