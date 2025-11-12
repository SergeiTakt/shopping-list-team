package com.example.shoppinglist.feature.product.domain.model

data class Product(
    val id: Int = 0,
    val shopListId: Int,
    val name: String,
    val quantity: Quantity = Quantity(count = 1, unit = ProductUnit.PIECE),
    val isPurchased: Boolean = false,
    val userOrder: Long = System.currentTimeMillis(),
)
