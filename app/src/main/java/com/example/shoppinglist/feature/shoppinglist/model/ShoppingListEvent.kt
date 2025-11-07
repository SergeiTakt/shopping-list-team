package com.example.shoppinglist.feature.shoppinglist.model

sealed interface ShoppingListEvent {
    data object Load : ShoppingListEvent

    data object AddClick : ShoppingListEvent
    data class NameChanged(val value: String) : ShoppingListEvent
    data object AddDismiss : ShoppingListEvent
    data object AddConfirm : ShoppingListEvent

    data object EditClick : ShoppingListEvent
    data class EditNameChanged(val value: String) : ShoppingListEvent
    data object EditDismiss : ShoppingListEvent
    data object EditConfirm : ShoppingListEvent

    data object CopyClick : ShoppingListEvent

    data class IconClick(val listId: Long) : ShoppingListEvent
    data object IconSheetDismiss : ShoppingListEvent
    data class IconSelected(val icon: Int) : ShoppingListEvent

    data object DeleteAll : ShoppingListEvent

    data object DeleteItem : ShoppingListEvent
    data object DeleteConfirm : ShoppingListEvent
    data object DeleteDismiss : ShoppingListEvent

    data class ItemClick(val listId: Long) : ShoppingListEvent

    data object Search : ShoppingListEvent

    data object ThemeChange : ShoppingListEvent
}