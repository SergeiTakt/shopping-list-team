package com.example.shoppinglist.feature.products.presentation

import android.content.Context
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLBackButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLOverflowMenuButtonInShoppingList
import com.example.shoppinglist.core.uiLibrary.buttons.SlFloatingActionButton
import com.example.shoppinglist.core.uiLibrary.dialog.SLDeleteDialog
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog
import com.example.shoppinglist.core.uiLibrary.swipe.SwipeableProductItem
import com.example.shoppinglist.feature.products.domain.model.Product
import com.example.shoppinglist.feature.products.domain.model.ShoppingList
import com.example.shoppinglist.feature.products.presentation.model.BottomSheetEvent
import com.example.shoppinglist.feature.products.presentation.model.DialogEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsAction
import com.example.shoppinglist.feature.products.presentation.model.ProductsEvent
import com.example.shoppinglist.feature.products.presentation.model.ProductsState
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun ProductsScreen(
    viewModel: ProductsViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val action by viewModel.action.collectAsStateWithLifecycle()
    val context = LocalContext.current

    ProductsScreen(
        context = context,
        state = state,
        action = action,
        onEvent = { event ->
            viewModel.obtainEvent(event)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Stable
@Composable
private fun ProductsScreen(
    modifier: Modifier = Modifier,
    context: Context,
    action: ProductsAction?,
    state: ProductsState,
    onEvent: (ProductsEvent) -> Unit
) {
    val productBottomSheetState = rememberStandardBottomSheetState(
        initialValue = SheetValue.Hidden,
        skipHiddenState = false
    )
    val overflowBottomSheetState = rememberStandardBottomSheetState(
        initialValue = SheetValue.Hidden,
        skipHiddenState = false
    )

    val scaffoldState = rememberBottomSheetScaffoldState(productBottomSheetState)
    val focus = LocalFocusManager.current
    val configuration = LocalConfiguration.current

    val isSheetOpen by remember {
        derivedStateOf { scaffoldState.bottomSheetState.currentValue != SheetValue.Hidden }
    }

    val targetLift = if (isSheetOpen) 220.dp else 0.dp
    val lift by animateDpAsState(targetValue = targetLift, label = "fab-lift")

    val screenWidth = configuration.screenWidthDp.dp
    val sheetMaxWidth = screenWidth - 12.dp

    var pendingSwipeReset by remember { mutableStateOf<(() -> Unit)?>(null) }

    LaunchedEffect(action) {
        when (action) {
            ProductsAction.OverflowBottomSheetAction.SortOptionChanged -> {
                Toast.makeText(context, context.getText(R.string.coming_soon), Toast.LENGTH_SHORT)
                    .show()
            }

            ProductsAction.NavigationBack -> {
                Toast.makeText(context, context.getText(R.string.coming_soon), Toast.LENGTH_SHORT)
                    .show()
            }

            ProductsAction.ProductNameError -> {
                Toast.makeText(
                    context,
                    context.getText(R.string.product_name_not_be_empty),
                    Toast.LENGTH_SHORT
                )
                    .show()
            }

            ProductsAction.PurchasedProductEmpty -> {
                Toast.makeText(
                    context,
                    context.getText(R.string.not_purchased_products),
                    Toast.LENGTH_SHORT
                )
                    .show()
            }

            ProductsAction.ShoppingListEmpty -> {
                Toast.makeText(
                    context,
                    context.getText(R.string.product_list_empty),
                    Toast.LENGTH_SHORT
                )
                    .show()
            }

            null -> Unit
        }
    }

    LaunchedEffect(state.isProductBottomSheetOpen) {
        if (state.isProductBottomSheetOpen) {
            scaffoldState.bottomSheetState.expand()
        } else {
            scaffoldState.bottomSheetState.hide()
        }
    }

    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetContent = {
            ProductBottomSheet(
                context = context,
                name = state.productName,
                quantity = state.productQuantity,
                unit = state.productUnit,
                onEvent = onEvent
            )
        },
        sheetContainerColor = SLTheme.colors.surfaceContainerLow,
        sheetMaxWidth = sheetMaxWidth,
        sheetDragHandle = {
            BottomSheetDefaults.DragHandle(
                color = SLTheme.colors.outline
            )
        },
        containerColor = SLTheme.colors.surface,
        contentColor = SLTheme.colors.onSurface,
        content = { outerPadding ->
            Box(
                modifier = modifier
                    .fillMaxSize()
            ) {
                Scaffold(
                    topBar = {
                        ProductsHeader(
                            title = state.shoppingList?.name ?: "",
                            onBackClick = {
                                onEvent(ProductsEvent.OnBackClick)
                            },
                            onOverflowClick = {
                                onEvent(ProductsEvent.OnOverflowMenuClick)
                            }
                        )
                    },
                    containerColor = SLTheme.colors.surface,
                    contentColor = SLTheme.colors.onSurface,
                    content = { innerPadding ->
                        Column(
                            modifier = modifier
                                .padding(outerPadding)
                                .padding(innerPadding)
                        ) {
                            if (state.shoppingList?.products.isNullOrEmpty()) {
                                ProductsMessage(
                                    iconRes = if (SLTheme.colors.isDark) {
                                        R.drawable.im_product_list_dark
                                    } else {
                                        R.drawable.im_product_list_light
                                    },
                                    title = stringResource(R.string.the_shopping_list_is_empty_at_the_moment),
                                    subtitle = stringResource(R.string.click_the_plus_button_below_to_add_products)
                                )
                            } else {
                                ProductsContent(
                                    products = state.shoppingList.products,
                                    onEvent = onEvent,
                                    onDeleteRequest = { reset ->
                                        pendingSwipeReset = reset
                                    }
                                )
                            }
                        }

                        OverflowBottomSheet(
                            sortOption = state.sortOption,
                            sheetState = overflowBottomSheetState,
                            showBottomSheet = state.isOverflowBottomSheetOpen,
                            onDismiss = {
                                onEvent(BottomSheetEvent.OverflowBottomSheetEvent.HideBottomSheet)
                            },
                            onEvent = onEvent
                        )

                        if (state.isDeletePurchasedDialogOpen) {
                            SLDialog.SLDeleteDialog(
                                dialogTitle = stringResource(R.string.delete_all_purchased_items),
                                iconId = R.drawable.ic_warring_24,
                                onDismissRequest = {
                                    onEvent(DialogEvent.DeletePurchasedProductDialogEvent.Dismiss)
                                },
                                onConfirmation = {
                                    onEvent(DialogEvent.DeletePurchasedProductDialogEvent.Accept)
                                }
                            )
                        }

                        if (state.isDeleteShoppingListDialogOpen) {
                            SLDialog.SLDeleteDialog(
                                dialogTitle = stringResource(R.string.delete_all),
                                iconId = R.drawable.ic_warring_24,
                                onDismissRequest = {
                                    onEvent(DialogEvent.DeleteShoppingListDialogEvent.Dismiss)
                                },
                                onConfirmation = {
                                    onEvent(DialogEvent.DeleteShoppingListDialogEvent.Accept)
                                }
                            )
                        }

                        if (state.isDeleteProductDialogOpen) {
                            SLDialog.SLDeleteDialog(
                                dialogTitle = stringResource(R.string.delete),
                                iconId = R.drawable.ic_warring_24,
                                onDismissRequest = {
                                    pendingSwipeReset?.invoke()
                                    pendingSwipeReset = null
                                    onEvent(DialogEvent.DeleteProductDialogEvent.Dismiss)
                                },
                                onConfirmation = {
                                    pendingSwipeReset?.invoke()
                                    pendingSwipeReset = null
                                    onEvent(DialogEvent.DeleteProductDialogEvent.Accept)
                                }
                            )
                        }
                    }
                )

                if (state.isProductBottomSheetOpen) {
                    Box(
                        modifier = modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.33f))
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) {
                                onEvent(BottomSheetEvent.ProductBottomSheetEvent.HideBottomSheet)
                            }
                    )
                }

                SLButton.SlFloatingActionButton(
                    modifier = modifier
                        .align(Alignment.BottomEnd)
                        .navigationBarsPadding()
                        .imePadding()
                        .padding(bottom = 32.dp + lift, end = 16.dp),
                    iconRes =
                        if (isSheetOpen) {
                            R.drawable.ic_ok_24
                        } else {
                            R.drawable.ic_add_24
                        },
                    onClick = {
                        if (isSheetOpen) {
                            focus.clearFocus()
                            onEvent(ProductsEvent.OnFloatingOkButtonClick)
                        } else {
                            onEvent(ProductsEvent.OnFloatingAddButtonClick)
                        }
                    }
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductsHeader(
    modifier: Modifier = Modifier,
    title: String = "Products",
    onBackClick: () -> Unit,
    onOverflowClick: () -> Unit
) {
    TopAppBar(
        modifier = modifier.fillMaxWidth(),
        title = {
            Text(
                text = title,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                style = SLTheme.typography.titleLarge
            )
        },
        navigationIcon = {
            SLButton.SLBackButton(
                modifier = modifier.padding(start = 12.dp),
                onClick = onBackClick
            )
        },
        actions = {
            SLButton.SLOverflowMenuButtonInShoppingList(
                onClick = onOverflowClick
            )
        },
        colors = TopAppBarColors(
            containerColor = SLTheme.colors.surface,
            titleContentColor = SLTheme.colors.onSurface,
            navigationIconContentColor = SLTheme.colors.onSurface,
            actionIconContentColor = SLTheme.colors.onSurface,
            scrolledContainerColor = SLTheme.colors.surface
        )
    )
}

@Composable
private fun ProductsContent(
    modifier: Modifier = Modifier,
    products: List<Product>,
    onEvent: (ProductsEvent) -> Unit,
    onDeleteRequest: (reset: () -> Unit) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(products, key = { it.id }) { product ->
            SwipeableProductItem(
                title = product.name,
                subtitle = "${product.quantity} ${product.unit}",
                onEdit = {
                    onEvent(ProductsEvent.OnProductEdit(product.id))
                },
                onCheckedChange = {
                    onEvent(ProductsEvent.OnProductClick(product.id))
                },
                checked = product.isPurchased,
                onConfirmDeleteRequest = { reset ->
                    onEvent(ProductsEvent.OnProductDelete(product.id))
                    onDeleteRequest(reset)
                }
            )
        }
    }
}

@Composable
private fun ProductsMessage(
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int,
    title: String,
    subtitle: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 44.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(iconRes),
            tint = Color.Unspecified,
            contentDescription = title,
        )

        Spacer(modifier = modifier.height(48.dp))

        Text(
            text = title,
            style = SLTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )

        if (subtitle != null) {
            Spacer(modifier = modifier.height(8.dp))
            Text(
                text = subtitle,
                style = SLTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ProductsScreenPreview() {
    SLTheme(darkTheme = false) {
        ProductsScreen(
            context = LocalContext.current,
            state = ProductsState(
                shoppingList = ShoppingList(
                    name = "Shopping List",
                    id = 0
                )
            ),
            action = null,
            onEvent = {}
        )
    }
}