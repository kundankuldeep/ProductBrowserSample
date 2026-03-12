package com.app.productbrowsersample

import androidx.compose.ui.window.ComposeUIViewController
import com.app.productbrowsersample.shared.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}