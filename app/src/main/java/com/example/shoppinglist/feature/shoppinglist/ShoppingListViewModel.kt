package com.example.shoppinglist.feature.shoppinglist

import androidx.annotation.DrawableRes
import com.example.shoppinglist.R
import com.example.shoppinglist.base.BaseViewModel
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingList
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListAction
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListEvent
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListState
import kotlinx.coroutines.flow.update

class ShoppingListViewModel :
    BaseViewModel<ShoppingListEvent, ShoppingListAction, ShoppingListState>(
        state = ShoppingListState()
    ) {
    private var lastId: Long = 1

    override val tag = ShoppingListViewModel::class.simpleName ?: ""

    override fun obtainEvent(event: ShoppingListEvent) {
        when (event) {
            ShoppingListEvent.AddClick -> addClick()
            ShoppingListEvent.AddConfirm -> addConfirm()
            ShoppingListEvent.AddDismiss -> addDismiss()
            is ShoppingListEvent.AddNameChanged -> addNameChanged(event.value)

            is ShoppingListEvent.EditClick -> editClick(event.itemId)
            ShoppingListEvent.EditConfirm -> editConfirm()
            ShoppingListEvent.EditDismiss -> editDismiss()
            is ShoppingListEvent.EditNameChanged -> editNameChanged(event.value)

            is ShoppingListEvent.IconClick -> iconClick(event.itemId)
            is ShoppingListEvent.IconSelected -> iconSelected(event.icon)
            ShoppingListEvent.IconSheetDismiss -> iconSheetDismiss()

            ShoppingListEvent.DeleteAll -> deleteAll()
            ShoppingListEvent.DeleteAllConfirm -> deleteAllConfirm()
            ShoppingListEvent.DeleteAllDismiss -> deleteAllDismiss()

            is ShoppingListEvent.DeleteItem -> deleteItem(event.itemId)
            ShoppingListEvent.DeleteItemConfirm -> deleteItemConfirm()
            ShoppingListEvent.DeleteItemDismiss -> deleteItemDismiss()

            is ShoppingListEvent.ItemClick -> itemClick(event.itemId)

            ShoppingListEvent.ThemeChange -> themeChange()

            is ShoppingListEvent.CopyClick -> copyClick(event.itemId)
        }
    }

    private fun addClick() {
        _state.update { s -> s.copy(isOpenedAddDialog = true) }
    }

    private fun addConfirm() {
        val addName = state.value.newName.trim()

        if (addName.isBlank()) {
            _state.update { s ->
                s.copy(
                    addNameError = true
                )
            }
        } else {
            _state.update { s ->
                s.copy(
                    shoppingLists = listOf(
                        ShoppingList(
                            id = lastId++,
                            name = addName,
                        )
                    ) + s.shoppingLists,
                    isOpenedAddDialog = false,
                    newName = ""
                )
            }
        }
    }

    private fun addDismiss() {
        _state.update { s ->
            s.copy(
                isOpenedAddDialog = false,
                newName = "",
                addNameError = false
            )
        }
    }

    private fun addNameChanged(newName: String) {
        _state.update { s ->
            s.copy(
                newName = newName,
                addNameError = false
            )
        }
    }

    private fun editClick(itemId: Long) {
        val element = state.value.shoppingLists.find { it.id == itemId }
        val elementName = element?.name ?: ""

        _state.update { s ->
            s.copy(
                editName = elementName,
                targetId = itemId,
                isOpenedEditDialog = true
            )
        }
    }

    private fun editConfirm() {
        val editName = state.value.editName.trim()
        val id = state.value.targetId

        if (editName.isBlank()) {
            _state.update { s ->
                s.copy(
                    editNameError = true
                )
            }
        } else {
            _state.update { s ->
                s.copy(
                    shoppingLists = s.shoppingLists.map {
                        if (it.id == id) it.copy(name = editName) else it
                    },
                    isOpenedEditDialog = false,
                    newName = "",
                    targetId = null
                )
            }
        }
    }

    private fun editDismiss() {
        _state.update { s ->
            s.copy(
                isOpenedEditDialog = false,
                editNameError = false,
                targetId = null
            )
        }
    }

    private fun editNameChanged(editName: String) {
        _state.update { s ->
            s.copy(
                editName = editName,
                editNameError = false
            )
        }
    }

    private fun iconClick(itemId: Long) {
        _state.update { s ->
            s.copy(
                isOpenedIconPicker = true,
                targetId = itemId
            )
        }
    }

    private fun iconSelected(@DrawableRes icon: Int) {
        val id = state.value.targetId

        _state.update { s ->
            s.copy(
                shoppingLists = s.shoppingLists.map {
                    if (it.id == id) it.copy(icon = icon) else it
                },
                isOpenedIconPicker = false
            )
        }
    }

    private fun iconSheetDismiss() {
        _state.update { s ->
            s.copy(
                isOpenedIconPicker = false,
                targetId = null
            )
        }
    }

    private fun itemClick(itemId: Long) {
        _action.tryEmit(ShoppingListAction.ShowItemClick(id = itemId))
    }

    private fun deleteAll() {
        if (state.value.shoppingLists.isEmpty()) {
            _action.tryEmit(ShoppingListAction.ShowNoElementsToDelete)
        } else {
            _state.update {
                it.copy(
                    isOpenedDeleteAllDialog = true
                )
            }
        }
    }

    private fun deleteAllConfirm() {
        _state.update { s ->
            s.copy(
                shoppingLists = emptyList(),
                isOpenedDeleteAllDialog = false
            )
        }
    }

    private fun deleteAllDismiss() {
        _state.update {
            it.copy(
                isOpenedDeleteAllDialog = false
            )
        }
    }

    private fun deleteItem(itemId: Long) {
        _state.update { s ->
            s.copy(
                isOpenedDeleteItemDialog = true,
                targetId = itemId,
            )
        }
    }

    private fun deleteItemConfirm() {
        _state.update { s ->
            val id = s.targetId
            if (id == null) {
                s.copy(isOpenedDeleteItemDialog = false)
            } else {
                s.copy(
                    shoppingLists = s.shoppingLists.filterNot { it.id == id },
                    isOpenedDeleteItemDialog = false,
                    targetId = null,
                )
            }
        }
    }

    private fun deleteItemDismiss() {
        _state.update { s ->
            s.copy(
                isOpenedDeleteItemDialog = false,
                targetId = null
            )
        }
    }

    private fun themeChange() {
        _action.tryEmit(ShoppingListAction.ShowThemeChanged)
    }

    private fun copyClick(itemId: Long) {
        val element = state.value.shoppingLists.find { it.id == itemId }
        _state.update { s ->
            s.copy(
                shoppingLists = listOf(
                    ShoppingList(
                        id = lastId++,
                        name = element?.name ?: "",
                        icon = element?.icon ?: R.drawable.ic_list_alt_24
                    )
                ) + s.shoppingLists,
            )
        }
    }
}
