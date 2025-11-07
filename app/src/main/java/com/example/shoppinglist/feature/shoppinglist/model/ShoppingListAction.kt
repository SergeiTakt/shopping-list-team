package com.example.shoppinglist.feature.shoppinglist.model

sealed interface ShoppingListAction {
    data object ShowThemeChanged : ShoppingListAction
    data object ShowCopyClick: ShoppingListAction
    data object ShowAddClick: ShoppingListAction
    data object ShowAddConfirm: ShoppingListAction
    data object ShowAddDismiss: ShoppingListAction
    data object ShowDeleteConfirm: ShoppingListAction
    data object ShowDeleteDismiss: ShoppingListAction
    data object ShowEditClick: ShoppingListAction
    data object ShowEditConfirm: ShoppingListAction
    data object ShowEditDismiss: ShoppingListAction
    data class ShowIconSelected(val iconId: Int): ShoppingListAction
    data object ShowItemClick: ShoppingListAction
    data object ShowDeleteAll: ShoppingListAction
    data object ShowDeleteItem: ShoppingListAction
    data object ShowSearch: ShoppingListAction

}