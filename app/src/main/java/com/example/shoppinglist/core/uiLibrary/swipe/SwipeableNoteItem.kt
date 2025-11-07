package com.example.shoppinglist.core.uiLibrary.swipe

import android.widget.Toast
import androidx.annotation.DrawableRes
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
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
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
import com.example.shoppinglist.core.uiLibrary.buttons.SLNoteCircularIconButton
import com.example.shoppinglist.core.uiLibrary.dialog.SLDeleteDialog
import com.example.shoppinglist.core.uiLibrary.dialog.SLDialog
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun SwipeableNoteItem(
    onEdit: () -> Unit,
    onCopy: () -> Unit,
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
                SLButton.SLNoteCircularIconButton(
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
                SLButton.SLNoteCircularIconButton(
                    iconRes = R.drawable.ic_content_copy_24,
                    contentDescription = stringResource(R.string.copy),
                    onClick = {
                        onCopy()
                        // без вызова animation() элемент не вернется в начальное положение
                        // после нажатия на иконку
                        // (не нашла способ реализовать этот кейс в SwipeableItem)
                        animation()
                    }
                )
                SLButton.SLNoteCircularIconButton(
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
fun NoteList() {
    val notes = remember {
        mutableStateListOf( Note("Продукты"), Note("Для дома"), Note("Подарки к новому году") )
    }
    val context = LocalContext.current

    val noteToDelete = remember { mutableStateOf<Note?>(null) }
    val resetMap = remember { mutableStateMapOf<Note, () -> Unit>() }

    noteToDelete.value?.let { note ->
        SLDialog.SLDeleteDialog(
            onDismissRequest = {
                noteToDelete.value = null
                // Если в map есть элемент, то запускаем соответствующую элементу функцию
                resetMap[note]?.invoke()
            },
            onConfirmation = {
                noteToDelete.value = null
                notes.remove(note)
                Toast.makeText(context, "$note удалён", Toast.LENGTH_SHORT).show()
            },
            dialogTitle = "Вы точно хотите удалить \"$note\"?",
            iconId = R.drawable.ic_warring_24
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        notes.forEach { note ->
            SwipeableNoteItem(
                title = note.title,
                onEdit = {
                    Toast.makeText(context, "Редактируем ${note.title}", Toast.LENGTH_SHORT)
                        .show()
                },
                onCopy = {
                    Toast.makeText(context, "Копируем ${note.title}", Toast.LENGTH_SHORT).show()
                },
                onDelete = {
                    noteToDelete.value = note
                },
                onCheckedChange = {},
                // мы в SwipeableItem запускаем функцию сlose(), которая возвращает карточку
                // на начальную позицию.
                // здесь мы связываем удаляемый элемент с функцией close (чтобы запустить функцию
                // close в диалоговом окне, если пользователь решит не удалять элемент).
                // (не нашла более простого решения для этого кейса)
                onResetRequest = { resetFn -> resetMap[note] = resetFn }
            )
        }
    }
}

// временный класс
data class Note(
    val title: String,
)
