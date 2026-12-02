package com.base50.admintaxi

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "AdminTaxiMobile",
    ) {
        App()
    }
}