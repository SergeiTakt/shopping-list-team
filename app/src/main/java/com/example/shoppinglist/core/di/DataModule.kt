package com.example.shoppinglist.core.di

import androidx.room.Room
import com.example.shoppinglist.core.database.AppDatabase
import com.example.shoppinglist.feature.product.data.converter.ProductDBConverter
import com.example.shoppinglist.feature.product.data.dao.ProductDao
import com.example.shoppinglist.feature.shoppinglist.data.converter.ShoppingListDBConverter
import com.example.shoppinglist.feature.shoppinglist.data.dao.ShoppingListDao
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {

    single {
        Room.databaseBuilder(androidContext(), AppDatabase::class.java, "sl_database")
            .build()
    }

    single<ShoppingListDao> {
        val database = get<AppDatabase>()
        database.shoppingListDao()
    }

    single<ProductDao> {
        val database = get<AppDatabase>()
        database.productDao()
    }

    single {
        ShoppingListDBConverter()
    }

    single {
        ProductDBConverter()
    }
}
