package id.ac.itera.nim123140142.tugas1

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas1Mobile",
    ) {
        App()
    }
}