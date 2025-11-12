package com.example.shoppinglist.feature.shoppinglist.model

sealed interface ShoppingListAction {
    data object ShowThemeChanged : ShoppingListAction
    data object ShowItemClick: ShoppingListAction
    data object ShowNoElementsToDelete: ShoppingListAction
}
