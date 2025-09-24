package com.example.appel

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.Size
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appel.ui.theme.AppelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Daftar()
        }
    }
}

@Composable
fun Daftar() {

    Box(modifier = Modifier.fillMaxSize(),
        contentAlignment =  Alignment.Center) {
        Column (horizontalAlignment = Alignment.CenterHorizontally){
            Row {
                Text("Raffi Adyatma")
                Spacer(modifier = Modifier.padding(10.dp))
                Text("235150400111005")
            }
            OutlinedTextField(
                value = "nama",
                onValueChange = {},

                )
            OutlinedTextField(
                value = "nim",
                onValueChange = {},

                )
            OutlinedTextField(
                value = "email",
                onValueChange = {},

                )
            Button(
                onClick = {},

                ) { Text("daftar") }

        }
    }
}

@Composable
fun Login() {


        Column (horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(10.dp)
                                .fillMaxSize()){
            Column (verticalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.padding(vertical = 20.dp)){
                Text("Raffi Adyatma", fontSize = 30.sp)
                Text("235150400111005", fontSize = 30.sp)
            }
            Column (horizontalAlignment = Alignment.End){
                OutlinedTextField(
                    value = "username",
                    onValueChange = {},
                    modifier = Modifier.padding(vertical = 10.dp)
                                        .fillMaxWidth(),
                    textStyle = TextStyle(fontSize = 20.sp)
                    )
                OutlinedTextField(
                    value = "password",
                    onValueChange = {},
                    modifier = Modifier.padding(vertical = 10.dp)
                                        .fillMaxWidth(),
                    textStyle = TextStyle(fontSize = 20.sp)
                    )
                Row (modifier = Modifier.padding(vertical = 10.dp)
                                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    ){
                    Button(
                        onClick = {}
                        ) { Text("daftar", fontSize = 20.sp) }
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Blue
                        )
                        ) { Text("login", fontSize = 20.sp) }
                }
            }
            Spacer(modifier = Modifier.padding(50.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Login()
}