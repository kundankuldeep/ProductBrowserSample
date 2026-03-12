package com.app.productbrowsersample.shared.data.repository

import com.app.productbrowsersample.shared.data.toDomain
import com.app.productbrowsersample.shared.data.remote.ProductApiService
import com.app.productbrowsersample.shared.domain.model.PagedProducts
import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.Category
import com.app.productbrowsersample.shared.domain.repository.ProductRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepositoryImpl(
    private val api: ProductApiService,
) : ProductRepository {

    override suspend fun getProducts(limit: Int, skip: Int): Result<PagedProducts> = withContext(Dispatchers.Default) {
        runCatching {
            val response = api.getProducts(limit = limit, skip = skip)
            PagedProducts(
                products = response.products.map { it.toDomain() },
                total = response.total,
            )
        }
    }

    override suspend fun searchProducts(query: String): Result<List<Product>> = withContext(Dispatchers.Default) {
        runCatching {
            api.searchProducts(query).products.map { it.toDomain() }
        }
    }

    override suspend fun getProductById(id: Int): Result<Product?> = withContext(Dispatchers.Default) {
        runCatching {
            api.getProductById(id)?.toDomain()
        }
    }

    override suspend fun getCategories(): Result<List<Category>> = withContext(Dispatchers.Default) {
        runCatching {
            api.getCategories().map { it.toDomain() }
        }
    }

    override suspend fun getProductsByCategory(category: String): Result<List<Product>> = withContext(Dispatchers.Default) {
        runCatching {
            api.getProductsByCategory(category).products.map { it.toDomain() }
        }
    }
}
