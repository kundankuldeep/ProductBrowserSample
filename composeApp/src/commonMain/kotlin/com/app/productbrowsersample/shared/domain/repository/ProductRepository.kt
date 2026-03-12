package com.app.productbrowsersample.shared.domain.repository

import com.app.productbrowsersample.shared.domain.model.PagedProducts
import com.app.productbrowsersample.shared.domain.model.Product

/**
 * Repository interface for product data.
 */
interface ProductRepository {

    suspend fun getProducts(limit: Int = 30, skip: Int = 0): Result<PagedProducts>

    suspend fun searchProducts(query: String): Result<List<Product>>

    suspend fun getProductById(id: Int): Result<Product?>

    suspend fun getCategories(): Result<List<Category>>

    suspend fun getProductsByCategory(category: String): Result<List<Product>>
}

/**
 * Category for filtering products.
 */
data class Category(
    val slug: String,
    val name: String,
)
