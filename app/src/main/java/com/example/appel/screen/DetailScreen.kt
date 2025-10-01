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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Detail(toDaftar: ()->Unit){

    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {

        Text("DETAIL", fontSize = 40.sp)
        Spacer(modifier = Modifier.padding(20.dp))

        Column (
            modifier = Modifier.fillMaxWidth()
                .padding(20.dp),
            )
        {
            Text("Nama :\n Raffi Adyatma", fontSize = 25.sp)
            Spacer(modifier = Modifier.padding(10.dp))
            Text("NIM :\n 235150400111005", fontSize = 25.sp)
        }
        Spacer(modifier = Modifier.padding(10.dp))

        Button(
            onClick = toDaftar
        )
        {
            Text("Daftar", fontSize = 20.sp)
        }

    }

}

@Preview
@Composable
fun DetailPreview(){
    Detail(toDaftar = {})
}