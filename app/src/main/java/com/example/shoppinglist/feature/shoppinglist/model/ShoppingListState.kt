package com.example.shoppinglist.feature.shoppinglist.model

data class ShoppingListState(
    val targetId: Long? = null,

    val shoppingLists: List<ShoppingList> = emptyList(),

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
