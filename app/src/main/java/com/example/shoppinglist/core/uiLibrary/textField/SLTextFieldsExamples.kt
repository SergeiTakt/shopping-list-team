package com.example.shoppinglist.core.uiLibrary.textField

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
        SLTextField.SLCreateListTextField(onValueChanged = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для переименования старого списка",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        SLTextField.SLRenameListTextField(text = "", onValueChange = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для создания товара",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        SLTextField.SLProductTextField(text = "", onValueChange = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для количества",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        SLTextField.SLCountTextField(text = "", onValueChange = {})

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Поле ввода для единиц измерения",
            modifier = Modifier.padding(vertical = 8.dp)
        )
        SLTextField.SLUnitTextField(text = "", onValueChange = {})
    }
}
