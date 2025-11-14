package com.example.shoppinglist.feature.shoppinglist.presentation

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.flowWithLifecycle
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListAction
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListEvent
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListState
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListUI
import com.example.shoppinglist.ui.theme.SLTheme
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreen(
    modifier: Modifier = Modifier,
    viewModel: ShoppingListViewModel = koinViewModel<ShoppingListViewModel>(),
) {
    val state = viewModel.state.collectAsStateWithLifecycle().value
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.action
            .flowWithLifecycle(lifecycle, minActiveState = Lifecycle.State.STARTED)
            .collect { act ->
                when (act) {
                    ShoppingListAction.ShowThemeChanged ->
                        Toast.makeText(
                            context,
                            context.getString(R.string.coming_soon), Toast.LENGTH_SHORT
                        ).show()

                    ShoppingListAction.ShowItemClick ->
                        Toast.makeText(
                            context,
                            context.getString(R.string.list_element_click), Toast.LENGTH_SHORT
                        )
                            .show()

                    ShoppingListAction.ShowNoElementsToDelete ->
                        Toast.makeText(
                            context,
                            context.getString(R.string.no_elements_to_delete), Toast.LENGTH_SHORT
                        )
                            .show()

                    ShoppingListAction.ShowAddError -> {
                        Toast.makeText(
                            context,
                            context.getString(R.string.add_error), Toast.LENGTH_SHORT
                        )
                            .show()
                    }

                    null -> {}

                }
            }
    }

    Scaffold(
        containerColor = SLTheme.colors.surface,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SLTheme.colors.surface,
                    titleContentColor = SLTheme.colors.onSurface,
                ),
                title = {
                    Text(
                        text = stringResource(R.string.my_lists_title),
                        style = SLTheme.typography.titleLarge
                    )
                },
                actions = {
                    Row {
                        SLButton.SLIconButton(
                            modifier = Modifier.padding(4.dp),
                            iconRes = R.drawable.ic_delete_24,
                            contentDescription = null,
                            onClick = { viewModel.obtainEvent(ShoppingListEvent.DeleteAll) }
                        )
                        SLButton.SLIconButton(
                            modifier = Modifier.padding(4.dp),
                            iconRes = if (SLTheme.colors.isDark) {
                                R.drawable.ic_theme_light_24
                            } else {
                                R.drawable.ic_theme_dark_24
                            },
                            onClick = { viewModel.obtainEvent(ShoppingListEvent.ThemeChange) },
                            contentDescription = null
                        )
                    }
                },
            )
        },
        floatingActionButton = {
            SLButton.SlFloatingActionButton(
                iconRes = R.drawable.ic_add_24,
                onClick = { viewModel.obtainEvent(ShoppingListEvent.AddClick) },
                contentDescription = null
            )
        }
    ) { innerPadding ->
        ShoppingListScreen(
            state = state,
            onEvent = { event -> viewModel.obtainEvent(event) },
            modifier = modifier.padding(innerPadding),
        )
    }
}

@Composable
fun ShoppingListScreen(
    modifier: Modifier = Modifier,
    state: ShoppingListState,
    onEvent: (ShoppingListEvent) -> Unit,
) {
    Box(
        modifier = modifier.background(SLTheme.colors.surface),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.width(64.dp),
                color = SLTheme.colors.primary,
            )
        }

        if (state.shoppingLists.isEmpty()) {
            EmptyState()
        } else {
            Lists(
                content = state.shoppingLists,
                onClickItem = { onEvent(ShoppingListEvent.ItemClick(it)) },
                onCopy = { onEvent(ShoppingListEvent.CopyClick(it)) },
                onEdit = { onEvent(ShoppingListEvent.EditClick(it)) },
                onDelete = { onEvent(ShoppingListEvent.DeleteItem(it)) },
                onIconClick = { onEvent(ShoppingListEvent.IconClick(it)) },
            )
        }

        if (state.isOpenedIconPicker) {
            IconPickerBottomSheet(
                onPick = { onEvent(ShoppingListEvent.IconSelected(it)) },
                onDismiss = { onEvent(ShoppingListEvent.IconSheetDismiss) }
            )
        }

        if (state.isOpenedAddDialog) {
            SLDialog.SLCreateListDialog(
                text = state.newName,
                isError = state.addNameError,
                onTextChange = { onEvent(ShoppingListEvent.AddNameChanged(it)) },
                onDismissRequest = { onEvent(ShoppingListEvent.AddDismiss) },
                onConfirmation = { onEvent(ShoppingListEvent.AddConfirm) }
            )
        }

        if (state.isOpenedEditDialog) {
            SLDialog.SLRenameListDialog(
                text = state.editName,
                isError = state.editNameError,
                onTextChange = { onEvent(ShoppingListEvent.EditNameChanged(it)) },
                onDismissRequest = { onEvent(ShoppingListEvent.EditDismiss) },
                onConfirmation = { onEvent(ShoppingListEvent.EditConfirm) }
            )
        }

        if (state.isOpenedDeleteAllDialog) {
            SLDialog.SLDeleteDialog(
                onDismissRequest = { onEvent(ShoppingListEvent.DeleteAllDismiss) },
                onConfirmation = { onEvent(ShoppingListEvent.DeleteAllConfirm) },
                dialogTitle = stringResource(R.string.dialog_delete_lists_title),
                iconId = R.drawable.ic_warring_24
            )
        }

        if (state.isOpenedDeleteItemDialog) {
            val targetName = state.shoppingLists
                .firstOrNull { it.id == state.targetId }
                ?.name ?: ""

            SLDialog.SLDeleteDialog(
                onDismissRequest = { onEvent(ShoppingListEvent.DeleteItemDismiss) },
                onConfirmation = { onEvent(ShoppingListEvent.DeleteItemConfirm) },
                dialogTitle = stringResource(
                    R.string.dialog_delete_product_list_title,
                    targetName
                ),
                iconId = R.drawable.ic_warring_24
            )
        }
    }
}

@Composable
private fun EmptyState(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(horizontal = 44.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(
                if (SLTheme.colors.isDark) {
                    R.drawable.im_shopping_list_dark
                } else {
                    R.drawable.im_shopping_list_light
                }
            ),
            contentDescription = null,
        )
        Spacer(Modifier.height(48.dp))
        Text(
            text = stringResource(R.string.main_placeholder_title),
            style = SLTheme.typography.titleMedium,
            color = SLTheme.colors.onSurface
        )
        Spacer(Modifier.height(8.dp))
        Text(
            stringResource(R.string.main_placeholder_content),
            style = SLTheme.typography.bodyMedium,
            color = SLTheme.colors.onSurface,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun Lists(
    modifier: Modifier = Modifier,
    content: List<ShoppingListUI>,
    onClickItem: (Long) -> Unit,
    onCopy: (Long) -> Unit,
    onEdit: (Long) -> Unit,
    onDelete: (Long) -> Unit,
    onIconClick: (Long) -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(content, key = { it.id }) { item ->
            ElevatedCard(
                modifier = Modifier.clickable { onClickItem(item.id) },
                colors = CardDefaults.cardColors(
                    containerColor = SLTheme.colors.inverseOnSurface,
                    contentColor = SLTheme.colors.onSurface
                ),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {
                Row(
                    modifier = Modifier.padding(8.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SLButton.SLCircularIconButton(
                        iconRes = item.icon,
                        contentDescription = null,
                        onClick = { onIconClick(item.id) }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        modifier = Modifier.weight(1f),
                        text = item.name,
                        style = SLTheme.typography.bodyLarge,
                        color = SLTheme.colors.onSurface
                    )
                    Spacer(Modifier.width(8.dp))
                    SLButton.SLOverflowMenuButton(
                        onCopy = { onCopy(item.id) },
                        onEdit = { onEdit(item.id) },
                        onDelete = { onDelete(item.id) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun IconPickerBottomSheet(
    onPick: (Int) -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val iconIds = remember {
        val ta = context.resources.obtainTypedArray(R.array.selectable_icons)
        List(ta.length()) { i -> ta.getResourceId(i, 0) }
            .also { ta.recycle() }
    }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        modifier = Modifier
            .padding(horizontal = 6.dp),
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SLTheme.colors.surfaceContainerLow,
        scrimColor = SLTheme.colors.black.copy(alpha = .32f),
        dragHandle = {
            BottomSheetDefaults.DragHandle(
                color = SLTheme.colors.outline
            )
        },
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 40.dp, end = 40.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            FlowRow(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(vertical = 24.dp, horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                iconIds.forEach { icon ->
                    SLButton.SLCircularIconButton(
                        iconRes = icon,
                        contentDescription = null,
                        onClick = { onPick(icon) },
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewShoppingListScreenLight() {
    SLTheme(darkTheme = false) {
        ShoppingListScreen(
            state = ShoppingListState(
                shoppingLists = listOf(
                    ShoppingListUI(
                        id = 1,
                        name = "Продукты",
                        icon = R.drawable.ic_minus_24
                    )
                ),
                isOpenedIconPicker = false
            ),
            onEvent = {}
        )
    }
}

