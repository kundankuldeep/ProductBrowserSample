package com.app.productbrowsersample.shared.domain.usecase

import com.app.productbrowsersample.shared.domain.model.PagedProducts
import com.app.productbrowsersample.shared.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(limit: Int = 30, skip: Int = 0): Result<PagedProducts> {
        return repository.getProducts(limit = limit, skip = skip)
    }
}
