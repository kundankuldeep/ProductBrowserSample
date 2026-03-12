package com.app.productbrowsersample.shared.presentation.navigation

sealed class Screen {

    data object List : Screen()

    data class Detail(val productId: Int) : Screen()
}
