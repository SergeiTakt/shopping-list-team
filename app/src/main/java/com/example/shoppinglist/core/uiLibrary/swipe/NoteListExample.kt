package com.example.shoppinglist.core.uiLibrary.swipe

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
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
import com.example.shoppinglist.core.uiLibrary.dialog.SLRenameListDialog
import java.util.Calendar

@Composable
fun NoteListExample(
    //notes: List<Note>,
    modifier: Modifier = Modifier,
) {
    // этот список должен передаваться в NoteList (но пока нет ViewModel корректно не обработать удаление)
    val notes = remember {
        mutableStateListOf(Note("Продукты"), Note("Для дома"), Note("Подарки к новому году"))
    }
    val context = LocalContext.current
    var text by remember { mutableStateOf("") }

    val noteToDelete = remember { mutableStateOf<Note?>(null) }
    var onDeleteDialogClosed: (() -> Unit)? by remember { mutableStateOf(null) }
    val noteToEdit = remember { mutableStateOf<Note?>(null) }

    noteToDelete.value?.let { note ->
        SLDialog.SLDeleteDialog(
            onDismissRequest = {
                onDeleteDialogClosed?.invoke() // реагируем на действие пользователя из SwipeableItem
                noteToDelete.value = null // закрываем диалог
                onDeleteDialogClosed = null
            },
            onConfirmation = {
                //отправляем event во ViewModel об удалении note
                notes.remove(note)
                Toast.makeText(context, "$note удалён", Toast.LENGTH_SHORT).show()
                onDeleteDialogClosed?.invoke() // реагируем на действие пользователя из SwipeableItem
                noteToDelete.value = null // закрываем диалог
                onDeleteDialogClosed = null
            },
            dialogTitle = "Вы точно хотите удалить \"$note\"?",
            iconId = R.drawable.ic_warring_24
        )
    }

    noteToEdit.value?.let { note ->
        SLDialog.SLRenameListDialog(
            text = text,
            onTextChange = { text = it },
            onDismissRequest = {
                noteToEdit.value = null // закрываем диалог
            },
            onConfirmation = {
                Toast.makeText(context, "${note.title} изменен", Toast.LENGTH_SHORT)
                    .show()
            },
            isError = false,
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 32.dp)
    ) {
        notes.forEach { note ->
            key(note.title) {
                SwipeableNoteItem(
                    title = note.title,
                    onEdit = {
                        noteToEdit.value =
                            note // заполнение этого поля открывает диалог редактирования
                    },
                    onCopy = {
                        // Изменить логику на отправку event во ViewModel
                        notes.add(Note(title = "${note.title} ${Calendar.getInstance().timeInMillis}"))
                        Toast.makeText(context, "Копируем ${note.title}", Toast.LENGTH_SHORT).show()
                    },
                    onConfirmDeleteRequest = { reset ->
                        noteToDelete.value = note // заполнение этого поля открывает диалог удаления
                        // сохраняем в onDialogClosed callback из SwipeableItem, который хотим
                        // запустить в ответ на любое действие пользователя в диалоговом окне удаления
                        onDeleteDialogClosed = reset
                    }
                )
            }
        }
    }
}

// временный класс
data class Note(
    val title: String,
)
