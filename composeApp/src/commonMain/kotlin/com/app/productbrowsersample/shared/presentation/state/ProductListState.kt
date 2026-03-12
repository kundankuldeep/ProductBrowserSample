package com.app.productbrowsersample.shared.presentation.state

import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.Category

sealed class ProductListState {

    data object Loading : ProductListState()

    data class Success(
        val products: List<Product>,
        val categories: List<Category> = emptyList(),
        val selectedCategory: String? = null,
        val total: Int = 0,
        val isLoadingMore: Boolean = false,
    ) : ProductListState()

    data class Error(val message: String) : ProductListState()
}
