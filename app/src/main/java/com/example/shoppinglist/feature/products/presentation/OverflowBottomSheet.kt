package com.example.shoppinglist.feature.products.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.model.SortOption
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLMenuListItem
import com.example.shoppinglist.core.uiLibrary.buttons.SLSortSelector
import com.example.shoppinglist.feature.products.presentation.model.BottomSheetEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsEvent
import com.example.shoppinglist.ui.theme.SLTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverflowBottomSheet(
    modifier: Modifier = Modifier,
    sortOption: SortOption,
    sheetState: SheetState,
    showBottomSheet: Boolean,
    onDismiss: () -> Unit,
    onEvent: (ProductsEvent) -> Unit
) {
    if (showBottomSheet) {
        ModalBottomSheet(
            modifier = modifier
                .padding(horizontal = 6.dp),
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            scrimColor = Color.Black.copy(alpha = 0.33f),
            containerColor = SLTheme.colors.surfaceContainerLow,
            dragHandle = {
                BottomSheetDefaults.DragHandle(
                    color = SLTheme.colors.outline
                )
            },
            content = {
                Column(
                    modifier = modifier
                        .fillMaxWidth()
                ) {
                    SLButton.SLSortSelector(
                        current = sortOption,
                        onChange = { sortOption ->
                            onEvent(
                                BottomSheetEvent.OverflowBottomSheetEvent.SortOptionChanged(
                                    sortOption
                                )
                            )
                        }
                    )

                    SLButton.SLMenuListItem(
                        title = stringResource(R.string.delete_all),
                        leadingIcon = R.drawable.ic_delete_24,
                        onClick = {
                            onEvent(
                                BottomSheetEvent.OverflowBottomSheetEvent.DeleteShoppingList
                            )
                        }
                    )

                    SLButton.SLMenuListItem(
                        title = stringResource(R.string.сlear_purchased),
                        leadingIcon = R.drawable.ic_clear_24,
                        onClick = {
                            onEvent(
                                BottomSheetEvent.OverflowBottomSheetEvent.DeletePurchasedProduct
                            )
                        }
                    )
                }
            }
        )
    }
}