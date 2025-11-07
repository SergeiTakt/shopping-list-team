package com.example.shoppinglist.feature.shoppinglist

import com.example.shoppinglist.base.BaseViewModel
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListAction
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListEvent
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListState
import kotlinx.coroutines.flow.update

class ShoppingListViewModel :
    BaseViewModel<ShoppingListEvent, ShoppingListAction, ShoppingListState>(
        state = ShoppingListState()
    ) {
    override val tag = ShoppingListViewModel::class.simpleName ?: ""

    override fun obtainEvent(event: ShoppingListEvent) {
        when (event) {
            ShoppingListEvent.AddClick -> TODO()
            ShoppingListEvent.AddConfirm -> TODO()
            ShoppingListEvent.AddDismiss -> TODO()
            ShoppingListEvent.DeleteConfirm -> TODO()
            ShoppingListEvent.DeleteDismiss -> TODO()
            ShoppingListEvent.EditClick -> TODO()
            ShoppingListEvent.EditConfirm -> TODO()
            ShoppingListEvent.EditDismiss -> TODO()
            is ShoppingListEvent.EditNameChanged -> TODO()
            is ShoppingListEvent.IconClick -> TODO()
            is ShoppingListEvent.IconSelected -> TODO()
            ShoppingListEvent.IconSheetDismiss -> TODO()
            is ShoppingListEvent.ItemClick -> TODO()
            ShoppingListEvent.Load -> TODO()
            is ShoppingListEvent.NameChanged -> TODO()
            ShoppingListEvent.DeleteAll -> TODO()
            ShoppingListEvent.DeleteItem -> TODO()
            ShoppingListEvent.Search -> TODO()
            ShoppingListEvent.ThemeChange -> {
                _action.update { ShoppingListAction.ShowThemeChanged }
            }
            ShoppingListEvent.CopyClick -> TODO()
        }
    }
}