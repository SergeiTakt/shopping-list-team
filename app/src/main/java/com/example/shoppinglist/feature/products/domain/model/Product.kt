package com.example.shoppinglist.feature.products.domain.model

data class Product(
    val id: Int,
    val name: String,
    val quantity: Int,
    val unit: String,
    val isPurchased: Boolean,
)
