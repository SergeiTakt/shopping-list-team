package com.example.shoppinglist.feature.shoppinglist.presentation.model

sealed interface ShoppingListAction {
    data object ShowThemeChanged : ShoppingListAction
    data object ShowItemClick: ShoppingListAction
    data object ShowNoElementsToDelete: ShoppingListAction

    data object ShowAddError: ShoppingListAction

}
