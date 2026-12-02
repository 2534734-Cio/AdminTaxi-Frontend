package com.example.admintaxifrontend

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "AdminTaxiFrontend",
    ) {
        App()
    }
}