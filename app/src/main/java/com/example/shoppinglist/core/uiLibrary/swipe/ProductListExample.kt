package com.example.shoppinglist.core.uiLibrary.swipe

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.dialog.SLDeleteDialog
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog

@Composable
fun ProductListExample() {
    // этот список должен передаваться в эту функцию, но без ViewModel не обработать корректно удаление
    val products =
        remember {
            mutableStateListOf(
                Product("Яблоки", "1 кг"),
                Product("Бананы", "2 шт"),
                Product("Апельсины")
            )
        }
    val context = LocalContext.current

    val productToDelete = remember { mutableStateOf<Product?>(null) }
    var onDialogClosed: (() -> Unit)? by remember { mutableStateOf(null) }

    productToDelete.value?.let { product ->
        SLDialog.SLDeleteDialog(
            onDismissRequest = {
                onDialogClosed?.invoke() // реагируем на действие пользователя из SwipeableItem
                productToDelete.value = null // закрываем диалог
                onDialogClosed = null
            },
            onConfirmation = {
                // вынести логику удаление во ViewModel
                products.remove(product)
                Toast.makeText(context, "$product удалён", Toast.LENGTH_SHORT).show()
                onDialogClosed?.invoke() // реагируем на действие пользователя из SwipeableItem
                productToDelete.value = null // закрываем диалог
                onDialogClosed = null
            },
            dialogTitle = "Вы точно хотите удалить \"$product\"?",
            iconId = R.drawable.ic_warring_24
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp)
    ) {
        products.forEach { product ->
            SwipeableProductItem(
                title = product.title,
                subtitle = product.count,
                onEdit = {
                    // открывать BottonSheet редактирования товара
                    Toast.makeText(context, "Редактируем ${product.title}", Toast.LENGTH_SHORT)
                        .show()
                },
                onCheckedChange = {},
                onConfirmDeleteRequest = { reset ->
                    productToDelete.value = product // заполнение этого поля откроет диалог удаления
                    onDialogClosed = reset // при любом действии в диалоге выполняем
                }
            )
        }
    }
}

// временный класс
data class Product(
    val title: String,
    val count: String? = null
)
