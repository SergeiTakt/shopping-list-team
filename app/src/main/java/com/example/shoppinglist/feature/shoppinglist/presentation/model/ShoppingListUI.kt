package com.example.shoppinglist.feature.shoppinglist.presentation.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import com.example.shoppinglist.R

@Immutable
data class ShoppingListUI(
    val id: Long = 0,
    val name: String,
    @DrawableRes val icon: Int = R.drawable.ic_list_alt_24
)
