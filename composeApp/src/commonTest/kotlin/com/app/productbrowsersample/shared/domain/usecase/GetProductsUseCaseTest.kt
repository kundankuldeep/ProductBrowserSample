package com.app.productbrowsersample.shared.domain.usecase

import com.app.productbrowsersample.shared.domain.model.PagedProducts
import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.ProductRepository
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GetProductsUseCaseTest {

    @Test
    fun invoke_returns_mapped_products_from_repository() = runBlocking {
        val expectedProducts = listOf(
            Product(
                id = 1,
                title = "Test Product",
                description = "Description",
                price = 99.99,
                brand = "Brand",
                rating = 4.5,
                category = "test",
                thumbnail = "https://example.com/thumb.jpg",
                images = emptyList(),
            ),
        )
        val paged = PagedProducts(products = expectedProducts, total = 1)
        val repository = object : ProductRepository {
            override suspend fun getProducts(limit: Int, skip: Int): Result<PagedProducts> =
                Result.success(paged)
            override suspend fun searchProducts(query: String): Result<List<Product>> =
                Result.success(emptyList())
            override suspend fun getProductById(id: Int): Result<Product?> =
                Result.success(null)
            override suspend fun getCategories(): Result<List<com.app.productbrowsersample.shared.domain.repository.Category>> =
                Result.success(emptyList())
            override suspend fun getProductsByCategory(category: String): Result<List<Product>> =
                Result.success(emptyList())
        }
        val useCase = GetProductsUseCase(repository)

        val result = useCase(limit = 30, skip = 0)

        assertTrue(result.isSuccess)
        assertEquals(expectedProducts, result.getOrNull()?.products)
        assertEquals(1, result.getOrNull()?.total)
        assertEquals("Test Product", result.getOrNull()?.products?.first()?.title)
        assertEquals(99.99, result.getOrNull()?.products?.first()?.price)
    }
}
