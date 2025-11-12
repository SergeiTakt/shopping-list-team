package com.example.shoppinglist.feature.shoppinglist.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.example.shoppinglist.R

@Immutable
data class ShoppingList(
    val id: Long,
    val name: String,
    @DrawableRes val icon: Int = R.drawable.ic_list_alt_24
)
