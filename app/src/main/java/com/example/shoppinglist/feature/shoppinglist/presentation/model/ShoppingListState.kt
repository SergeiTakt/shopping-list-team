package com.example.shoppinglist.feature.shoppinglist.presentation.model

data class ShoppingListState(
    val isLoading: Boolean = true,

    val targetId: Long? = null,

    val shoppingLists: List<ShoppingListUI> = emptyList(),

    val isOpenedAddDialog: Boolean = false,
    val newName: String = "",
    val addNameError: Boolean = false,

    val isOpenedEditDialog: Boolean = false,
    val editName: String = "",
    val editNameError: Boolean = false,

    val isOpenedDeleteAllDialog: Boolean = false,

    val isOpenedDeleteItemDialog: Boolean = false,

    val isOpenedIconPicker: Boolean = false,
)
