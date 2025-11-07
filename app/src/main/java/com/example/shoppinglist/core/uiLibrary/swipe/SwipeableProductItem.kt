package com.example.shoppinglist.core.uiLibrary.swipe

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R
import com.example.shoppinglist.core.uiLibrary.buttons.SLButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLCheckableListItem
import com.example.shoppinglist.core.uiLibrary.buttons.SLCircularIconButton
import com.example.shoppinglist.core.uiLibrary.buttons.SLProductCircularIconButton
import com.example.shoppinglist.core.uiLibrary.dialog.SLDeleteDialog
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SwipeableProductItem(
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
    onResetRequest: ((() -> Unit) -> Unit)? = null,
    title: String,
    onCheckedChange: (Boolean) -> Unit,
    subtitle: String? = null,
    checked: Boolean = false,
    //content: @Composable () -> Unit,
) {
    SwipeableItem(
        revealButtons = { animation ->
            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SLButton.SLProductCircularIconButton(
                    iconRes = R.drawable.ic_edit_24,
                    contentDescription = stringResource(R.string.edit),
                    onClick = {
                        onEdit()
                        // без вызова animation() элемент не вернется в начальное положение
                        // после нажатия на иконку
                        // (не нашла способ реализовать этот кейс в SwipeableItem)
                        animation()
                    }
                )
                SLButton.SLProductCircularIconButton(
                    iconRes = R.drawable.ic_delete_24,
                    contentDescription = stringResource(R.string.delete),
                    onClick = {
                        onDelete()
                        // без вызова animation() элемент не вернется в начальное положение
                        // после нажатия на иконку
                        // (не нашла способ реализовать этот кейс в SwipeableItem)
                        animation()
                    }
                )
            }
        },
        fullSwipeActionIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_delete_24),
                contentDescription = stringResource(R.string.delete),
                tint = SLTheme.colors.onPrimary,
                modifier = Modifier
                    .background(color = SLTheme.colors.primary, shape = RoundedCornerShape(100.dp))
                    .padding(8.dp)
            )
        },
        content = {
            SLButton.SLCheckableListItem(
                title = title,
                onCheckedChange = onCheckedChange,
                checked = checked,
                subtitle = subtitle
            )
        },
        onDismissed = onDelete,
        onResetRequest = onResetRequest
    )
}

@Composable
fun ProductList() {
    val products =
        remember { mutableStateListOf(Product("Яблоки","1 кг"), Product("Бананы", "2 шт"), Product("Апельсины")) }
    val context = LocalContext.current

    val productToDelete = remember { mutableStateOf<Product?>(null) }
    val resetMap = remember { mutableStateMapOf<Product, () -> Unit>() }

    productToDelete.value?.let { product ->
        SLDialog.SLDeleteDialog(
            onDismissRequest = {
                productToDelete.value = null
                // Если в map есть элемент, то запускаем соответствующую элементу функцию
                resetMap[product]?.invoke()
            },
            onConfirmation = {
                productToDelete.value = null
                products.remove(product)
                Toast.makeText(context, "$product удалён", Toast.LENGTH_SHORT).show()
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
                    Toast.makeText(context, "Редактируем ${product.title}", Toast.LENGTH_SHORT).show()
                },
                onDelete = {
                    productToDelete.value = product
                },
                onCheckedChange = {},
                // мы в SwipeableItem запускаем функцию сlose(), которая возвращает карточку
                // на начальную позицию.
                // здесь мы связываем удаляемый элемент с функцией close (чтобы запустить функцию
                // close в диалоговом окне, если пользователь решит не удалять элемент).
                // (не нашла более простого решения для этого кейса)
                onResetRequest = { resetFn -> resetMap[product] = resetFn }
            )
        }
    }
}

// временный класс
data class Product(
    val title: String,
    val count: String? = null
)