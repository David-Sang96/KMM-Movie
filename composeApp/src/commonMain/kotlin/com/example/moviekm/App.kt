package com.example.moviekm


import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview



@Composable
@Preview
fun App() {
    var showSplash by remember { mutableStateOf(true) }

    if (showSplash) {
        SplashScreen()
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(1000)
            showSplash = false
        }
    } else {
        HomePage()
    }
}