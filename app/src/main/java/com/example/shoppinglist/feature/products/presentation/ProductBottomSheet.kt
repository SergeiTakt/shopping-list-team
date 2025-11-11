package com.example.shoppinglist.feature.products.presentation

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLCircularIconButton
import com.example.shoppinglist.core.uiLibrary.textField.SLCountTextField
import com.example.shoppinglist.core.uiLibrary.textField.SLProductTextField
import com.example.shoppinglist.core.uiLibrary.textField.SLTextField
import com.example.shoppinglist.core.uiLibrary.textField.SLUnitTextField
import com.example.shoppinglist.feature.products.presentation.model.BottomSheetEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductUnit
import com.example.shoppinglist.feature.products.presentation.model.ProductsEvent
import com.example.shoppinglist.feature.products.presentation.model.toDisplayString

@Composable
fun ProductBottomSheet(
    modifier: Modifier = Modifier,
    context: Context,
    name: String = "",
    quantity: String = "",
    unit: String = "",
    onEvent: (ProductsEvent) -> Unit
) {
    val units = remember {
        ProductUnit.entries.map { it.toDisplayString(context) }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
    ) {
        SLTextField.SLProductTextField(
            modifier = modifier.fillMaxWidth(),
            text = name,
            onValueChange = { name ->
                onEvent(
                    BottomSheetEvent.ProductBottomSheetEvent.ProductNameChanged(name)
                )
            }
        )

        Spacer(modifier = modifier.height(16.dp))

        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = modifier.weight(1f)
            ) {
                SLTextField.SLCountTextField(
                    modifier = modifier.weight(1f),
                    text = quantity,
                    onValueChange = { quantity ->
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged(quantity)
                        )
                    }
                )

                Spacer(modifier = modifier.width(16.dp))

                SLTextField.SLUnitTextField(
                    modifier = modifier.weight(1f),
                    text = unit,
                    onValueChange = { unit ->
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductUnitChanged(unit)
                        )
                    },
                    units = units
                )
            }

            Spacer(modifier = modifier.width(16.dp))

            Row(
                modifier = modifier.padding(horizontal = 4.dp)
            ) {
                val current = quantity.toIntOrNull() ?: 0
                SLButton.SLCircularIconButton(
                    modifier = modifier.size(40.dp),
                    iconRes = R.drawable.ic_minus_24,
                    onClick = {
                        val dec = (current - 1).coerceAtLeast(1)
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged(dec.toString())
                        )
                    },
                    enabled = current > 1
                )

                Spacer(modifier = modifier.width(8.dp))

                SLButton.SLCircularIconButton(
                    modifier = modifier.size(40.dp),
                    iconRes = R.drawable.ic_add_24,
                    onClick = {
                        val inc = current + 1
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged(inc.toString())
                        )
                    },
                    enabled = true
                )
            }
        }
    }
}