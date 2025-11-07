package com.example.shoppinglist.feature.shoppinglist.model

data class ShoppingListState(
    val isLoading: Boolean = false,

    val shoppingLists: List<ShoppingList> = emptyList(),

    val isOpenedAddDialog: Boolean = false,
    val newName: String = "",

    val isOpenedEditDialog: Boolean = false,
    val editName: String = "",

    val isOpenedDeleteAllDialog: Boolean = false,

    val isOpenedDeleteItemDialog: Boolean = false,

    val isOpenedIconPicker: Boolean = false,
    val iconTargetId: Long? = null,
)