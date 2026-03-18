package com.arturojas32.repaso2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso2.data.SettingsModel

@Composable
fun SettingsScreen(modifier: Modifier, settingsModel: SettingsModel, navigateToHome: () -> Unit) {
    Column(
        modifier
            .fillMaxSize()
            .background(Color.LightGray),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Id: " + settingsModel.id, color = Color.Black)
        Spacer(Modifier.height(15.dp))
        Text(text = "Dark mode: " + settingsModel.darkMode.toString(), color = Color.Black)
        Spacer(Modifier.height(15.dp))
        OutlinedButton(
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Black
            ),
            onClick = { navigateToHome() }
        ) {
            Text("Vuelta a inicio")
        }
    }

}