package com.app.productbrowsersample.shared.data.remote

import com.app.productbrowsersample.shared.data.remote.dto.ProductDto
import com.app.productbrowsersample.shared.data.remote.dto.ProductsResponseDto
import com.app.productbrowsersample.shared.data.remote.dto.CategoryDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

/**
 * API service for DummyJSON products.
 * Base URL: https://dummyjson.com
 */
class ProductApiService(
    private val client: HttpClient,
) {

    companion object {
        private const val BASE_PATH = "https://dummyjson.com"
    }

    suspend fun getProducts(limit: Int = 30, skip: Int = 0): ProductsResponseDto {
        return client.get("$BASE_PATH/products") {
            parameter("limit", limit)
            parameter("skip", skip)
        }.body()
    }

    suspend fun searchProducts(query: String): ProductsResponseDto {
        return client.get("$BASE_PATH/products/search") {
            parameter("q", query)
        }.body()
    }

    suspend fun getProductById(id: Int): ProductDto? {
        return try {
            client.get("$BASE_PATH/products/$id").body<ProductDto>()
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getCategories(): List<CategoryDto> {
        return client.get("$BASE_PATH/products/categories").body()
    }

    suspend fun getProductsByCategory(category: String): ProductsResponseDto {
        return client.get("$BASE_PATH/products/category/$category").body()
    }
}
