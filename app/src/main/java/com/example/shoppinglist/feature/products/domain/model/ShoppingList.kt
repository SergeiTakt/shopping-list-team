package com.example.shoppinglist.feature.products.domain.model

data class ShoppingList(
    val id: Int,
    val name: String,
    val products: List<Product> = emptyList(),
)
