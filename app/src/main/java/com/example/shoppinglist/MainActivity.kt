package com.example.shoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoppinglist.core.uilibrary.dialog.DialogExamples
import com.example.shoppinglist.core.uilibrary.textfield.CreateListTextField
import com.example.shoppinglist.core.uilibrary.textfield.ProductTextField
import com.example.shoppinglist.core.uilibrary.textfield.SLTextFields
import com.example.shoppinglist.core.uilibrary.textfield.UnitTextField
import com.example.shoppinglist.ui.theme.SLTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SLTheme(darkTheme = true) {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(),
                    containerColor = SLTheme.colors.surface
                ) { innerPadding ->
                    SLTextFields()
                    //DialogExamples()
                    /*Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )*/
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        style = SLTheme.typography.titleLarge,
        color = SLTheme.colors.onSurface,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SLTheme {
        Greeting("Android")
    }
}
