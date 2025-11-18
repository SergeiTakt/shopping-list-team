package com.example.shoppinglist.feature.products.presentation.model

import android.content.Context
import com.example.shoppinglist.R

enum class ProductUnit {
    KILOGRAM,
    GRAM,
    LITRE,
    MILLILITRE,
    PACKAGE,
    PACK,
    THING
}

fun ProductUnit.toDisplayString(context: Context): String {
    return when (this) {
        ProductUnit.KILOGRAM -> context.getString(R.string.unit_kilogram)
        ProductUnit.GRAM -> context.getString(R.string.unit_gram)
        ProductUnit.LITRE -> context.getString(R.string.unit_litre)
        ProductUnit.MILLILITRE -> context.getString(R.string.unit_millilitre)
        ProductUnit.PACKAGE -> context.getString(R.string.unit_package)
        ProductUnit.PACK -> context.getString(R.string.unit_pack)
        ProductUnit.THING -> context.getString(R.string.unit_thing)
    }
}
