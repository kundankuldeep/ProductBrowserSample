package com.app.productbrowsersample

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.app.productbrowsersample.shared.presentation.navigation.Screen
import com.app.productbrowsersample.shared.presentation.ui.ProductDetailScreen
import com.app.productbrowsersample.shared.presentation.ui.ProductListScreen
import com.app.productbrowsersample.shared.presentation.viewmodel.ProductDetailViewModel
import com.app.productbrowsersample.shared.presentation.viewmodel.ProductListViewModel
import org.koin.compose.koinInject

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.List) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        when (val screen = currentScreen) {
            is Screen.List -> {
                val viewModel: ProductListViewModel = koinInject()
                ProductListScreen(
                    viewModel = viewModel,
                    onProductClick = { id -> currentScreen = Screen.Detail(id) },
                )
            }
            is Screen.Detail -> {
                val viewModel: ProductDetailViewModel = koinInject()
                ProductDetailScreen(
                    viewModel = viewModel,
                    productId = screen.productId,
                    onBack = { currentScreen = Screen.List },
                )
            }
        }
    }
}
