package com.example.shoppinglist.feature.products.presentation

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
import com.example.shoppinglist.feature.products.domain.model.Product
import com.example.shoppinglist.feature.products.presentation.model.BottomSheetEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsEvent

@Composable
fun ProductBottomSheet(
    modifier: Modifier = Modifier,
    product: Product? = null,
    onEvent: (ProductsEvent) -> Unit
) {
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
            text = product?.name ?: "",
            onValueChange = { name ->
                onEvent(
                    BottomSheetEvent.ProductBottomSheetEvent.ProductNameChanged(
                        product?.id,
                        name
                    )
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
                    text = product?.quantity.toString(),
                    onValueChange = { quantity ->
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged(
                                product?.id,
                                quantity
                            )
                        )
                    }
                )

                Spacer(modifier = modifier.width(16.dp))

                SLTextField.SLUnitTextField(
                    modifier = modifier.weight(1f),
                    text = product?.unit ?: "",
                    onValueChange = { unit ->
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductUnitChanged(
                                product?.id,
                                unit
                            )
                        )
                    }
                )
            }

            Spacer(modifier = modifier.width(16.dp))

            Row {
                SLButton.SLCircularIconButton(
                    modifier = modifier.size(40.dp),
                    iconRes = R.drawable.ic_minus_24,
                    onClick = {
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged(
                                product?.id,
                                (product?.quantity?.minus(1)).toString()
                            )
                        )
                    },
                    enabled = (product?.quantity ?: 1) > 1
                )

                Spacer(modifier = modifier.width(8.dp))

                SLButton.SLCircularIconButton(
                    modifier = modifier.size(40.dp),
                    iconRes = R.drawable.ic_add_24,
                    onClick = {
                        onEvent(
                            BottomSheetEvent.ProductBottomSheetEvent.ProductQuantityChanged(
                                product?.id,
                                (product?.quantity?.plus(1)).toString()
                            )
                        )
                    },
                    enabled = true
                )
            }
        }
    }
}