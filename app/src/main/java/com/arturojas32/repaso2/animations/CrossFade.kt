package com.arturojas32.repaso2.animations

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.arturojas32.repaso2.ui.screens.DetailScreen
import com.arturojas32.repaso2.ui.screens.HomeScreen
import com.arturojas32.repaso2.ui.screens.LoginScreen

@Composable
fun MyCrossFade(modifier: Modifier = Modifier) {

    var currentScreen by remember { mutableStateOf("Home") }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.weight(1f))

            Text("Home", modifier = modifier.clickable { currentScreen = "Home" })
            Spacer(modifier = Modifier.weight(1f))
            Text("Detail", modifier = modifier.clickable { currentScreen = "Detail" })
            Spacer(modifier = Modifier.weight(1f))
            Text("Login", modifier = modifier.clickable { currentScreen = "Settings" })
            Spacer(modifier = Modifier.weight(1f))

        }
        Crossfade(
            targetState = currentScreen
        ) { screen ->
            when (screen) {
                "Home" -> HomeScreen(modifier, navigateBack = {}, navigateToDetail = { _, _ -> })
                "Detail" -> DetailScreen(id = "", navigateToSettings = {})
                "Login" -> LoginScreen(modifier, navigateToHome = {}
                )
            }
        }
    }
}