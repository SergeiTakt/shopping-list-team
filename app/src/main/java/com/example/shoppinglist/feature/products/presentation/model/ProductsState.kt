package com.example.shoppinglist.feature.products.presentation.model

import com.example.shoppinglist.core.model.SortOption
import com.example.shoppinglist.feature.products.domain.model.ShoppingList

data class ProductsState(
    val shoppingList: ShoppingList? = null,
    val productName: String = "",
    val productQuantity: String = "",
    val productUnit: String = "",
    val productEditId: Int? = null,
    val sortOption: SortOption = SortOption.Alphabet,
    val isOverflowBottomSheetOpen: Boolean = false,
    val isProductBottomSheetOpen: Boolean = false,
    val isDeletePurchasedDialogOpen: Boolean = false,
    val isDeleteShoppingListDialogOpen: Boolean = false,
    val isDeleteProductDialogOpen: Boolean = false
)
