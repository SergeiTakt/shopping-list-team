package com.example.shoppinglist.feature.shoppinglist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLCircularIconButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLCircularIconSwitchableButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLIconButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLOverflowMenuButton
import com.example.shoppinglist.core.uiLibrary.buttons.SlFloatingActionButton
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingList
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListAction
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListEvent
import com.example.shoppinglist.feature.shoppinglist.model.ShoppingListState
import com.example.shoppinglist.ui.theme.SLTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreen(
    viewModel: ShoppingListViewModel,
    onShowSnackBarRequested: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val state = viewModel.state.collectAsStateWithLifecycle().value
    val action = viewModel.action.collectAsStateWithLifecycle().value

    LaunchedEffect(action) {
        when (action) {
            is ShoppingListAction.ShowThemeChanged -> {
                onShowSnackBarRequested("Тема изменена")
            }

            null -> {}
            ShoppingListAction.ShowAddClick -> {
                onShowSnackBarRequested("Нажата кнопка добавления")
            }

            ShoppingListAction.ShowAddConfirm -> {
                onShowSnackBarRequested("Потдвержение диалога доабвления")
            }

            ShoppingListAction.ShowAddDismiss -> {
                onShowSnackBarRequested("Отмена диалога доабвления")
            }

            ShoppingListAction.ShowCopyClick -> {
                onShowSnackBarRequested("Нажата кнопка копирования")
            }

            ShoppingListAction.ShowDeleteAll -> {
                onShowSnackBarRequested("Нажата кнопка удаления всего")
            }

            ShoppingListAction.ShowDeleteConfirm -> {
                onShowSnackBarRequested("Нажата кнопка подтверждения удаления")
            }

            ShoppingListAction.ShowDeleteDismiss -> {
                onShowSnackBarRequested("Нажата кнопка отмены удаления")
            }

            ShoppingListAction.ShowDeleteItem -> {
                onShowSnackBarRequested("Нажата кнопка удаления итема")
            }

            ShoppingListAction.ShowEditClick -> {
                onShowSnackBarRequested("Нажата кнопка редактирования")
            }

            ShoppingListAction.ShowEditConfirm -> {
                onShowSnackBarRequested("Нажата кнопка подтверждения изменения")
            }

            ShoppingListAction.ShowEditDismiss -> {
                onShowSnackBarRequested("Нажата кнопка отмены изменения")
            }

            is ShoppingListAction.ShowIconSelected -> {
                onShowSnackBarRequested("Выбрана иконка с id ${action.iconId}")
            }

            ShoppingListAction.ShowItemClick -> {
                onShowSnackBarRequested("Выбран элемент списка")
            }

            ShoppingListAction.ShowSearch -> {
                onShowSnackBarRequested("Нажата кнопка поиска")
            }
        }
    }

    Scaffold(
        modifier = modifier,
        containerColor = SLTheme.colors.surface,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SLTheme.colors.surface,
                    titleContentColor = SLTheme.colors.onSurface,
                ),
                title = {
                    Text(
                        text = "Мои списки",
                        style = SLTheme.typography.titleLarge
                    )
                },
                actions = {
                    Row {
                        SLButton.SLIconButton(
                            modifier = Modifier.padding(4.dp),
                            iconRes = R.drawable.ic_search_24,
                            onClick = { viewModel.obtainEvent(ShoppingListEvent.Search) }
                        )
                        SLButton.SLIconButton(
                            modifier = Modifier.padding(4.dp),
                            iconRes = R.drawable.ic_delete_24,
                            onClick = { viewModel.obtainEvent(ShoppingListEvent.DeleteAll) }
                        )
                        SLButton.SLIconButton(
                            modifier = Modifier.padding(4.dp),
                            iconRes = if (SLTheme.colors.isDark) {
                                R.drawable.ic_theme_light_24
                            } else {
                                R.drawable.ic_theme_dark_24
                            },
                            onClick = { viewModel.obtainEvent(ShoppingListEvent.ThemeChange) }
                        )
                    }
                },
            )
        },
        floatingActionButton = {
            SLButton.SlFloatingActionButton(
                iconRes = R.drawable.ic_add_24,
                onClick = { viewModel.obtainEvent(ShoppingListEvent.AddClick) }
            )
        }
    ) { innerPadding ->
        ShoppingListScreen(
            state = state,
            action = action,
            onEvent = { event ->
                viewModel.obtainEvent(event)
            },
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
fun ShoppingListScreen(
    modifier: Modifier = Modifier,
    state: ShoppingListState,
    action: ShoppingListAction?,
    onEvent: (ShoppingListEvent) -> Unit,
) {
    Box(
        modifier = modifier.background(SLTheme.colors.surface),
        contentAlignment = Alignment.Center
    ) {
        if (state.shoppingLists.isEmpty()) {
            EmptyState()
        } else {
            Lists(
                content = state.shoppingLists,
                onCopy = { onEvent(ShoppingListEvent.CopyClick) },
                onEdit = { onEvent(ShoppingListEvent.EditClick) },
                onDelete = { onEvent(ShoppingListEvent.DeleteItem) },
                onIconClick = { onEvent(ShoppingListEvent.IconClick(it)) },
            )

            if (state.isOpenedIconPicker) {
                IconPickerBottomSheet(
                    onPick = { onEvent(ShoppingListEvent.IconSelected(it)) },
                    onDismiss = { onEvent(ShoppingListEvent.IconSheetDismiss) }
                )
            }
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
            text = "У вас пока нет списков",
            style = SLTheme.typography.titleMedium,
            color = SLTheme.colors.onSurface
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Нажмите на кнопку + ниже, чтобы создать свой первый список",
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
    content: List<ShoppingList>,
    onCopy: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onIconClick: (Long) -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(content, key = { it.id }) { item ->
            ElevatedCard(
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
                    SLButton.SLCircularIconSwitchableButton(
                        iconRes = item.icon,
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
                        onCopy = onCopy,
                        onEdit = onEdit,
                        onDelete = onDelete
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
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                iconIds.forEach { icon ->
                    SLButton.SLCircularIconButton(
                        iconRes = icon,
                        onClick = { onPick(icon) }
                    )
                }
            }
            Spacer(Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars))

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
                    ShoppingList(
                        id = 1,
                        name = "Продукты",
                        icon = R.drawable.ic_minus_24
                    )
                ),
                isOpenedIconPicker = false
            ),
            action = null,
            onEvent = {}
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewShoppingListScreen() {
    SLTheme(darkTheme = false) {
        ShoppingListScreen(

            viewModel = ShoppingListViewModel(),
            onShowSnackBarRequested = {

            }
        )
    }
}
