package com.example.shoppinglist.feature.shoppinglist.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "shoppingList"
)
data class ShoppingListEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name: String,
    val iconId: Int,
    val createdAt: Long = System.currentTimeMillis()
)
