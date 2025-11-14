package com.example.shoppinglist.feature.shoppinglist.presentation.model

sealed interface ShoppingListEvent {
    data object AddClick : ShoppingListEvent
    data class AddNameChanged(val value: String) : ShoppingListEvent
    data object AddDismiss : ShoppingListEvent
    data object AddConfirm : ShoppingListEvent

    data class EditClick(val itemId: Long) : ShoppingListEvent
    data class EditNameChanged(val value: String) : ShoppingListEvent
    data object EditDismiss : ShoppingListEvent
    data object EditConfirm : ShoppingListEvent

    data class CopyClick(val itemId: Long) : ShoppingListEvent

    data class IconClick(val itemId: Long) : ShoppingListEvent
    data object IconSheetDismiss : ShoppingListEvent
    data class IconSelected(val icon: Int) : ShoppingListEvent

    data object DeleteAll : ShoppingListEvent
    data object DeleteAllConfirm : ShoppingListEvent
    data object DeleteAllDismiss : ShoppingListEvent

    data class DeleteItem(val itemId: Long) : ShoppingListEvent
    data object DeleteItemConfirm : ShoppingListEvent
    data object DeleteItemDismiss : ShoppingListEvent

    data class ItemClick(val itemId: Long) : ShoppingListEvent

    data object ThemeChange : ShoppingListEvent
}
