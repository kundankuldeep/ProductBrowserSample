package com.app.productbrowsersample.shared.domain.usecase

import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.ProductRepository

class SearchProductsUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(query: String): Result<List<Product>> {
        if (query.isBlank()) return Result.success(emptyList())
        return repository.searchProducts(query)
    }
}
