package com.example.appel.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Login(toDaftar: ()->Unit, toDetail: ()->Unit){
    Column (horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
             .background(Color.White)
            .padding(20.dp)
        ) {
        Column(
            verticalArrangement = Arrangement.SpaceAround,
            modifier = Modifier.padding(vertical = 20.dp)
        ) {
            Text("Raffi Adyatma", fontSize = 30.sp)
            Text("235150400111005", fontSize = 30.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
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
            Row(
                modifier = Modifier.padding(vertical = 10.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
            ) {
                Button(
                    onClick = toDaftar
                ) { Text("daftar", fontSize = 20.sp) }
                Button(
                    onClick = toDetail,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue
                    )
                ) { Text("login", fontSize = 20.sp) }
            }
        }
        Spacer(modifier = Modifier.padding(50.dp))
    }
}

@Preview
@Composable
fun PreviewLogin(){
    Login(toDaftar = {}, toDetail = {})
}