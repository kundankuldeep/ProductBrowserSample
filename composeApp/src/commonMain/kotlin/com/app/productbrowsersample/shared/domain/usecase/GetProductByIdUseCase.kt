package com.app.productbrowsersample.shared.domain.usecase

import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.ProductRepository

class GetProductByIdUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(id: Int): Result<Product?> {
        return repository.getProductById(id)
    }
}
