package com.example.shoppinglist.feature.base.domainModels

data class Product(
    val id: Int,
    val shopListId: Int,
    val name: String,
    val quantity: Quantity?,
    val isPurchased: Boolean,
    val userOrder: Long = System.currentTimeMillis(),
)
