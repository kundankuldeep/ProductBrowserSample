package com.app.productbrowsersample.shared.data

import com.app.productbrowsersample.shared.data.remote.dto.CategoryDto
import com.app.productbrowsersample.shared.data.remote.dto.ProductDto
import com.app.productbrowsersample.shared.domain.model.Product
import com.app.productbrowsersample.shared.domain.repository.Category

fun ProductDto.toDomain(): Product = Product(
    id = id,
    title = title,
    description = description,
    price = price,
    brand = brand,
    rating = rating,
    category = category,
    thumbnail = thumbnail,
    images = images,
)

fun CategoryDto.toDomain(): Category = Category(
    slug = slug,
    name = name,
)
