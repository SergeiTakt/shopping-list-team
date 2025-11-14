package com.example.shoppinglist.feature.shoppinglist.presentation

import androidx.annotation.DrawableRes
import com.example.shoppinglist.base.BaseViewModel
import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.shoppinglist.domain.api.interactor.ShoppingListInteractor
import com.example.shoppinglist.feature.shoppinglist.presentation.converter.ShoppingListConverter
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListAction
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListEvent
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListState
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListUI
import kotlinx.coroutines.flow.update

class ShoppingListViewModel(
    val shoppingListInteractor: ShoppingListInteractor,
    val shoppingListConverter: ShoppingListConverter,
) :
    BaseViewModel<ShoppingListEvent, ShoppingListAction, ShoppingListState>(
        state = ShoppingListState()
    ) {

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

    init {
        runSafely(
            errorMessage = "",
            block = {
                val response = shoppingListInteractor.getAllShoppingLists()
                response.collect { resource ->
                    when (resource) {
                        is Resource.Success -> {
                            val shoppingLists = shoppingListConverter.map(resource.data)

                            _state.update { s ->
                                s.copy(
                                    shoppingLists = shoppingLists
                                )
                            }
                        }

                        is Resource.Error -> {
                            when (resource.error) {
                                is Failure.NotFound -> {
                                    _state.update { s ->
                                        s.copy(
                                            shoppingLists = emptyList()
                                        )
                                    }
                                }
                                else -> {

                                }
                            }
                        }
                    }
                }
            }
        )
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
            runSafely(
                errorMessage = "",
                block = {
                    val shoppingList = ShoppingListUI(name = addName)
                    shoppingListInteractor.addShoppingList(shoppingListConverter.map(shoppingList))
                    _state.update { s ->
                        s.copy(
                            isOpenedAddDialog = false,
                            newName = "",
                            addNameError = false
                        )
                    }
                },
                onError = { error ->
                    _action.tryEmit(ShoppingListAction.ShowAddError)
                },
            )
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

        if (editName.isBlank()) {
            _state.update { s ->
                s.copy(
                    editNameError = true
                )
            }
        } else {
            runSafely(
                errorMessage = "",
                block = {
                    val itemId = state.value.targetId
                    val element = state.value.shoppingLists.find { it.id == itemId }
                    if (element == null) {
                        _action.tryEmit(ShoppingListAction.ShowAddError) //todo добавить экгшен ошабики
                    } else {
                        val updatedElement = element.copy(name = editName)
                        shoppingListInteractor.addShoppingList(
                            shoppingListConverter.map(
                                updatedElement
                            )
                        )

                        _state.update { s ->
                            s.copy(
                                isOpenedEditDialog = false,
                                editName = "",
                                targetId = null
                            )
                        }
                    }
                },
                onError = { error ->
                    _action.tryEmit(ShoppingListAction.ShowAddError)
                },
            )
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
        runSafely(
            errorMessage = "",
            block = {
                val itemId = state.value.targetId
                val element = state.value.shoppingLists.find { it.id == itemId }
                if (element == null) {
                    _action.tryEmit(ShoppingListAction.ShowAddError) //todo добавить экгшен ошабики
                } else {
                    val updatedElement = element.copy(icon = icon)
                    shoppingListInteractor.addShoppingList(shoppingListConverter.map(updatedElement))

                    _state.update { s ->
                        s.copy(
                            isOpenedIconPicker = false,
                            targetId = null
                        )
                    }
                }
            },
            onError = { error ->
                _action.tryEmit(ShoppingListAction.ShowAddError)
            },
        )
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
        _action.tryEmit(ShoppingListAction.ShowItemClick)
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
        runSafely(
            errorMessage = "",
            block = {
                shoppingListInteractor.deleteAllShoppingLists()

                _state.update { s ->
                    s.copy(
                        isOpenedDeleteAllDialog = false
                    )
                }
            },
            onError = { error ->
                _action.tryEmit(ShoppingListAction.ShowAddError)
            },
        )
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
        runSafely(
            errorMessage = "",
            block = {
                val itemId = state.value.targetId
                val element = state.value.shoppingLists.find { it.id == itemId }
                if (element == null) {
                    _action.tryEmit(ShoppingListAction.ShowAddError) //todo добавить экгшен ошабики
                } else {
                    shoppingListInteractor.deleteShoppingList(shoppingListConverter.map(element))

                    _state.update { s ->
                        s.copy(
                            isOpenedDeleteItemDialog = false,
                            targetId = null,
                        )
                    }
                }
            },
            onError = { error ->
                _action.tryEmit(ShoppingListAction.ShowAddError)
            },
        )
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
        runSafely(
            errorMessage = "",
            block = {
                val element = state.value.shoppingLists.find { it.id == itemId }
                if (element == null) {
                    _action.tryEmit(ShoppingListAction.ShowAddError) //todo добавить экгшен ошабики
                } else {
                    val copyElement = element.copy(id = 0)
                    shoppingListInteractor.addShoppingList(shoppingListConverter.map(copyElement))
                }
            },
            onError = { error ->
                _action.tryEmit(ShoppingListAction.ShowAddError)
            },
        )
    }
}
