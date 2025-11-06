package com.example.shoppinglist.core.uilibrary.textfield

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SLTextFieldExamples() {
    Column(
        modifier = Modifier.padding(top = 32.dp)
    ) {
        Text(
            text = "Поле ввода для создание нового списка",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        CreateListTextField()

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для переименования старого списка",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        RenameListTextField(text = "", onValueChange = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для создания товара",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        ProductTextField(text = "", onValueChange = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для количества",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        CountTextField(text = "", onValueChange = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для единиц измерения",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        UnitTextField(text = "", onValueChange = {})
    }
}
