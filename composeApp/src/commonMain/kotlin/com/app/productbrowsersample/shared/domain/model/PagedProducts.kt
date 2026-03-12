package com.app.productbrowsersample.shared.domain.model

/**
 * Result of a paged products request.
 */
data class PagedProducts(
    val products: List<Product>,
    val total: Int,
)
