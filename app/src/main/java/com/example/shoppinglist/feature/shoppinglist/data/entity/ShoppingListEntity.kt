package com.example.shoppinglist.feature.shoppinglist.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "shoppingList"
)
data class ShoppingListEntity(
    @PrimaryKey(autoGenerate = true)
    val shopListId: Int,
    val name: String,
    val iconId: Int,
    val addedTime: Long = System.currentTimeMillis()
)
