package com.app.productbrowsersample.shared.domain.model

/**
 * Domain model for a product.
 */
data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val brand: String,
    val rating: Double,
    val category: String,
    val thumbnail: String,
    val images: List<String> = emptyList(),
)
