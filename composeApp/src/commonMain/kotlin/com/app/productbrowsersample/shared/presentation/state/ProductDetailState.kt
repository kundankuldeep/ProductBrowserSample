package com.app.productbrowsersample.shared.presentation.state

import com.app.productbrowsersample.shared.domain.model.Product

sealed class ProductDetailState {

    data object Loading : ProductDetailState()

    data class Success(val product: Product) : ProductDetailState()

    data class Error(val message: String) : ProductDetailState()

    data object NotFound : ProductDetailState()
}
