package com.example.shoppinglist.feature.shoppinglist

import android.util.Log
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
            ShoppingListEvent.AddClick -> {
                _action.update { ShoppingListAction.ShowAddClick }
            }

            ShoppingListEvent.AddConfirm -> {
                _action.update { ShoppingListAction.ShowAddConfirm }
            }

            ShoppingListEvent.AddDismiss -> {
                _action.update { ShoppingListAction.ShowAddDismiss }
            }

            ShoppingListEvent.DeleteConfirm -> {
                _action.update { ShoppingListAction.ShowDeleteConfirm }
            }

            ShoppingListEvent.DeleteDismiss -> {
                _action.update { ShoppingListAction.ShowDeleteDismiss }
            }

            ShoppingListEvent.EditClick -> {
                _action.update { ShoppingListAction.ShowEditClick }
            }

            ShoppingListEvent.EditConfirm -> {
                _action.update { ShoppingListAction.ShowEditConfirm }
            }

            ShoppingListEvent.EditDismiss -> {
                _action.update { ShoppingListAction.ShowEditDismiss }
            }

            is ShoppingListEvent.EditNameChanged -> {
                _state.update { it.copy(editName = event.value) }
            }

            is ShoppingListEvent.IconClick -> {
                _state.update { it.copy(isOpenedIconPicker = true) }
            }

            is ShoppingListEvent.IconSelected -> {
                _state.update { it.copy(isOpenedIconPicker = false) }
                _action.update { ShoppingListAction.ShowIconSelected(event.icon) }
            }

            ShoppingListEvent.IconSheetDismiss -> {
                _state.update { it.copy(isOpenedIconPicker = false) }
            }

            is ShoppingListEvent.ItemClick -> {
                _action.update { ShoppingListAction.ShowItemClick }
            }

            ShoppingListEvent.Load -> {
                _state.update { it.copy(isLoading = true) }
            }

            is ShoppingListEvent.NameChanged -> {
                _state.update { it.copy(newName = event.value) }
            }

            ShoppingListEvent.DeleteAll -> {
                _action.update { ShoppingListAction.ShowDeleteAll }
            }

            ShoppingListEvent.DeleteItem -> {
                _action.update { ShoppingListAction.ShowDeleteItem }
            }

            ShoppingListEvent.Search -> {
                _action.update { ShoppingListAction.ShowSearch }
            }

            ShoppingListEvent.ThemeChange -> {
                _action.update { ShoppingListAction.ShowThemeChanged }
            }

            ShoppingListEvent.CopyClick -> {
                _action.update { ShoppingListAction.ShowCopyClick }
            }
        }
    }
}