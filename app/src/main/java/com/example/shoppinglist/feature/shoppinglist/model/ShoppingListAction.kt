package com.example.shoppinglist.feature.shoppinglist.model

sealed interface ShoppingListAction {
    data object ShowThemeChanged : ShoppingListAction
    data class ShowItemClick(val id: Long): ShoppingListAction
    data object ShowNoElementsToDelete: ShoppingListAction
}
