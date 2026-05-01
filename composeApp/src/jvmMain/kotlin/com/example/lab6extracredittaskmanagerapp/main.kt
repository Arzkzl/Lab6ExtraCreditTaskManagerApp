package com.example.lab6extracredittaskmanagerapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Lab6ExtraCreditTaskManagerApp",
    ) {
        App()
    }
}