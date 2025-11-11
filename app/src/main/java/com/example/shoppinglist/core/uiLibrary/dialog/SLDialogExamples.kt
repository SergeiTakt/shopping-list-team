package com.example.shoppinglist.core.uiLibrary.dialog

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.R

@Composable
fun SLDialogExamples() {
    val openCreateListDialog = remember { mutableStateOf(false) }
    val openRenameListDialog = remember { mutableStateOf(false) }
    val openDeleteDialog = remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = { openCreateListDialog.value = true },
            modifier = Modifier.padding(vertical = 24.dp)
        ) {
            Text(
                text = "Открыть диалог создания списка",
                color = Color.Black
            )
        }

        when {
            openCreateListDialog.value -> {
                SLDialog.SLCreateListDialog(
                    text = text,
                    onTextChange = { text = it },
                    onDismissRequest = {
                        openCreateListDialog.value = false
                    },
                    onConfirmation = { listName ->
                        openCreateListDialog.value = false
                        Toast.makeText(context, "Список $listName создан", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }

        Button(
            onClick = { openRenameListDialog.value = true },
            modifier = Modifier.padding(vertical = 24.dp)
        ) {
            Text(
                text = "Открыть диалог переименования списка",
                color = Color.Black
            )
        }

        when {
            openRenameListDialog.value -> {
                SLDialog.SLRenameListDialog(
                    text = text,
                    onTextChange = { text = it },
                    onDismissRequest = {
                        openRenameListDialog.value = false
                    },
                    onConfirmation = { newListName ->
                        openRenameListDialog.value = false
                        Toast.makeText(context, "Список изменен на $newListName", Toast.LENGTH_SHORT).show()
                    },
                    oldName = "Старое название списка"
                )
            }
        }

        Button(
            onClick = { openDeleteDialog.value = true },
            modifier = Modifier.padding(top = 32.dp)
        ) {
            Text(
                text = "Открыть диалог удаления списка",
                color = Color.Black
            )
        }

        when {
            openDeleteDialog.value -> {
                SLDialog.SLDeleteDialog(
                    onDismissRequest = { openDeleteDialog.value = false },
                    onConfirmation = {
                        openDeleteDialog.value = false
                        Toast.makeText(context, "Список удален", Toast.LENGTH_SHORT).show()
                    },
                    dialogTitle = stringResource(
                        R.string.dialog_delete_product_list_title,
                        "Продукты"
                    ),
                    iconId = R.drawable.ic_warring_24
                )
            }
        }
    }
}
