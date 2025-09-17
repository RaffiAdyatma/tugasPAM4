package com.example.appel

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appel.ui.theme.AppelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Screen()
        }
    }
}

@Composable
fun Screen() {


    Column {
        Row {
            Text("Raffi Adyatma",
                    modifier = Modifier.padding(horizontal=10.dp))
            Text("235150400111005",
                    modifier = Modifier.padding(horizontal=10.dp))
        }
        OutlinedTextField(
            value = "nama",
            onValueChange = {}
        )
        TextField(
            value = "nim",
            onValueChange = {}
        )
        TextField(
            value = "email",
            onValueChange = {}
        )
        Button(
            onClick = {}
        ) {Text("daftar") }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Screen()
}