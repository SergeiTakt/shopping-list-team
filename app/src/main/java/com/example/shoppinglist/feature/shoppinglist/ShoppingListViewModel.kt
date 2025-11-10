package com.example.shoppinglist.feature.shoppinglist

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
            ShoppingListEvent.AddClick -> {
                _state.update { s -> s.copy(isOpenedAddDialog = true) }
            }

            is ShoppingListEvent.AddConfirm -> {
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

            ShoppingListEvent.AddDismiss -> {
                _state.update { s ->
                    s.copy(
                        isOpenedAddDialog = false,
                        newName = "",
                        addNameError = false
                    )
                }
            }

            is ShoppingListEvent.AddNameChanged -> {
                _state.update { s ->
                    s.copy(
                        newName = event.value,
                        addNameError = false
                    )
                }
            }

            is ShoppingListEvent.EditClick -> {
                val element = state.value.shoppingLists.find { it.id == event.itemId }
                val elementName = element?.name ?: ""

                _state.update { s ->
                    s.copy(
                        editName = elementName,
                        targetId = event.itemId,
                        isOpenedEditDialog = true
                    )
                }
            }

            ShoppingListEvent.EditConfirm -> {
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

            ShoppingListEvent.EditDismiss -> {
                _state.update { s ->
                    s.copy(
                        isOpenedEditDialog = false,
                        editNameError = false,
                        targetId = null
                    )
                }
            }

            is ShoppingListEvent.EditNameChanged -> {
                _state.update { s ->
                    s.copy(
                        editName = event.value,
                        editNameError = false
                    )
                }
            }

            is ShoppingListEvent.IconClick -> {
                _state.update { s ->
                    s.copy(
                        isOpenedIconPicker = true,
                        targetId = event.itemId
                    )
                }
            }

            is ShoppingListEvent.IconSelected -> {
                val id = state.value.targetId

                _state.update { s ->
                    s.copy(
                        shoppingLists = s.shoppingLists.map {
                            if (it.id == id) it.copy(icon = event.icon) else it
                        },
                        isOpenedIconPicker = false
                    )
                }
            }

            ShoppingListEvent.IconSheetDismiss -> {
                _state.update { s ->
                    s.copy(
                        isOpenedIconPicker = false,
                        targetId = null
                    )
                }
            }

            is ShoppingListEvent.ItemClick -> {
                _action.tryEmit(ShoppingListAction.ShowItemClick)
            }

            ShoppingListEvent.DeleteAll -> {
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

            ShoppingListEvent.DeleteAllConfirm -> {
                _state.update { s ->
                    s.copy(
                        shoppingLists = emptyList(),
                        isOpenedDeleteAllDialog = false
                    )
                }
            }

            ShoppingListEvent.DeleteAllDismiss -> {
                _state.update {
                    it.copy(
                        isOpenedDeleteAllDialog = false
                    )
                }
            }

            is ShoppingListEvent.DeleteItem -> {
                _state.update { s ->
                    s.copy(
                        isOpenedDeleteItemDialog = true,
                        targetId = event.itemId,
                    )
                }
            }

            ShoppingListEvent.DeleteItemConfirm -> {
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

            ShoppingListEvent.DeleteItemDismiss -> {
                _state.update { s ->
                    s.copy(
                        isOpenedDeleteItemDialog = false,
                        targetId = null
                    )
                }
            }

            ShoppingListEvent.ThemeChange -> {
                _action.tryEmit(ShoppingListAction.ShowThemeChanged)
            }

            is ShoppingListEvent.CopyClick -> {
                val element = state.value.shoppingLists.find { it.id == event.itemId }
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
    }
}