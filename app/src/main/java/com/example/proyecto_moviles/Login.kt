package com.example.proyecto_moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.proyecto_moviles.ui.theme.Proyecto_movilesTheme

class LoginClass : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Login()
        }
    }
}

@Composable
fun Login() {
    var passwordVisible by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf("") }

    Scaffold(
        mofifier = Modifier.fillMaxSize()
    ) { innerPadding ->

    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    Proyecto_movilesTheme {
        Login()
    }
}