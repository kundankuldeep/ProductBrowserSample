package com.app.productbrowsersample.shared.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: Int,
    val title: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val brand: String = "",
    val rating: Double = 0.0,
    val category: String = "",
    val thumbnail: String = "",
    @SerialName("images") val images: List<String> = emptyList(),
)
