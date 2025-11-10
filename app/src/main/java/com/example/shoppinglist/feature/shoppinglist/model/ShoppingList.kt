package com.example.shoppinglist.feature.shoppinglist.model

import androidx.compose.runtime.Immutable

@Immutable
data class ShoppingList(
    val id: Long,
    val name: String,
    val icon: Int? = null
)