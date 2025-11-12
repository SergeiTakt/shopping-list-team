package com.example.shoppinglist.feature.product.domain.model

data class Product(
    val id: Int = 0,
    val shopListId: Int,
    val name: String,
    val quantity: Quantity?,
    val isPurchased: Boolean,
    val userOrder: Long = System.currentTimeMillis(),
)
