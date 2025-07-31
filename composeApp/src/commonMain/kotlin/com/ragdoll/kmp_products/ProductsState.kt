package com.ragdoll.kmp_products

data class ProductsState(
    val products: List<ProductDto> = emptyList(),
    val isLoadingMore: Boolean = false,
    val error: String? = null,
)
