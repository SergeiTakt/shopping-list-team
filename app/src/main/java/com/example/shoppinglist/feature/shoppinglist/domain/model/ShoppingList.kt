package com.example.shoppinglist.feature.shoppinglist.domain.model

data class ShoppingList(
    val id: Long = 0,
    val name: String,
    val iconId: Int,
    val createdAt: Long = 0L,
)
