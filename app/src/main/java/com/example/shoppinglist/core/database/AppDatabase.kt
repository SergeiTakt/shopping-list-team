package com.example.shoppinglist.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.shoppinglist.feature.product.data.dao.ProductDao
import com.example.shoppinglist.feature.product.data.entity.ProductEntity
import com.example.shoppinglist.feature.shoppinglist.data.dao.ShoppingListDao
import com.example.shoppinglist.feature.shoppinglist.data.entity.ShoppingListEntity

@Database(
    entities = [ShoppingListEntity::class, ProductEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun shoppingListDao(): ShoppingListDao

    abstract fun productDao(): ProductDao
}
