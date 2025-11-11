package com.example.shoppinglist.feature.shoppinglist.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "product"
)
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val productId: Int,
    val shoppingListId: Int,
    val name: String,
    val quantity: Int,
    val unit: Int,
    val isPurchased: Boolean,
    val addedTime: Long = System.currentTimeMillis(),
    val userOrder: Int,
)
