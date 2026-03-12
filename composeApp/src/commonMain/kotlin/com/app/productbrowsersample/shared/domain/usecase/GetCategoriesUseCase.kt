package com.app.productbrowsersample.shared.domain.usecase

import com.app.productbrowsersample.shared.domain.repository.Category
import com.app.productbrowsersample.shared.domain.repository.ProductRepository

class GetCategoriesUseCase(
    private val repository: ProductRepository,
) {

    suspend operator fun invoke(): Result<List<Category>> {
        return repository.getCategories()
    }
}
