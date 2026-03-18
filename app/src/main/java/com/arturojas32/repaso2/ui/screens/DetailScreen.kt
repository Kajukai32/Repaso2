package com.arturojas32.repaso2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso2.data.SettingsModel

@Composable
fun DetailScreen(id: String, navigateToSettings: (SettingsModel) -> Unit) {

    var settingModel: SettingsModel = SettingsModel(
        id = "Speak now",
        darkMode = true
    )
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Detail Screen $id")
        Spacer(Modifier.height(15.dp))
        OutlinedButton(
            onClick = { navigateToSettings(settingModel) }
        ) {
            Text("Ajustes")
        }
    }

}