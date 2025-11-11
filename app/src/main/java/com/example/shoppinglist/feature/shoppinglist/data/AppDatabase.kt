package com.example.shoppinglist.feature.shoppinglist.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.shoppinglist.feature.shoppinglist.data.dao.ShoppingListDao
import com.example.shoppinglist.feature.shoppinglist.data.entity.ProductEntity
import com.example.shoppinglist.feature.shoppinglist.data.entity.ShoppingListEntity

@Database(
    entities = [ShoppingListEntity::class, ProductEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun shoppingListDao(): ShoppingListDao

    //TODO #22 data domain слои для экрана продуктов
    // abstract fun productDao(): ProductDao
}
