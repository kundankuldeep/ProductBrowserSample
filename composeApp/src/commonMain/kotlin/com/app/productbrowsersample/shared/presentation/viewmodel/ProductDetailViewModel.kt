package com.app.productbrowsersample.shared.presentation.viewmodel

import com.app.productbrowsersample.shared.domain.usecase.GetProductByIdUseCase
import com.app.productbrowsersample.shared.presentation.state.ProductDetailState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val scope: CoroutineScope,
) {

    private val _state = MutableStateFlow<ProductDetailState>(ProductDetailState.Loading)
    val state: StateFlow<ProductDetailState> = _state.asStateFlow()

    fun loadProduct(id: Int) {
        scope.launch {
            _state.value = ProductDetailState.Loading
            getProductByIdUseCase(id)
                .onSuccess { product ->
                    _state.value = if (product != null) {
                        ProductDetailState.Success(product)
                    } else {
                        ProductDetailState.NotFound
                    }
                }
                .onFailure {
                    _state.value = ProductDetailState.Error(it.message ?: "Failed to load product")
                }
        }
    }
}
