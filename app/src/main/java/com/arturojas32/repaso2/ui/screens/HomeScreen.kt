package com.arturojas32.repaso2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(modifier: Modifier, navigateBack: () -> Unit, navigateToDetail: (String, Boolean) -> Unit) {

    var idtoDetail by remember { mutableStateOf("") }
    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("HomeScreen")
        Spacer(Modifier.height(15.dp))
        OutlinedButton(
            onClick = {
                navigateBack()
            }
        ) {
            Text("back")
        }
        Spacer(Modifier.height(15.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(25.dp)) {
            TextField(value = idtoDetail, onValueChange = {idtoDetail = it})
        }
        OutlinedButton(
            onClick = {
               navigateToDetail(idtoDetail,true)
            }
        ) {
            Text("go to detail")
        }
    }
}