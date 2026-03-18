package com.arturojas32.repaso2.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(modifier: Modifier, navigateToHome: () -> Unit) {

    var showBox: Boolean by remember { mutableStateOf(false) }

    Column(
        modifier
            .fillMaxSize()
            .background(Color.Black),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Login Screen")
        Spacer(Modifier.height(15.dp))
        OutlinedButton(
            onClick = {
                navigateToHome()
            }
        ) {
            Text("Ingresar")
        }

        TextButton(
            onClick = { showBox = true }
        ) {
            Text(text = "mostrar box")
        }
    }
    if (showBox) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Red)
        )
    }

    BackHandler() {

            showBox = false

    }

}