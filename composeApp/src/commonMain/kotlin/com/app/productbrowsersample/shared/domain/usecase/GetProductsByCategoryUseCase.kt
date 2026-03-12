package com.app.productbrowsersample.shared.domain.usecase

import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.ProductRepository

class GetProductsByCategoryUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(category: String): Result<List<Product>> {
        if (category.isBlank()) return Result.success(emptyList())
        return repository.getProductsByCategory(category)
    }
}
