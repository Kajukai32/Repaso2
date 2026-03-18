package com.arturojas32.repaso2.animations

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun MyAnimateContent(modifier: Modifier) {

    var number: Int by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedButton(
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.Black),
            onClick = { number++ }
        ) {
            Text(text = "increase")
        }
        Text(text = number.toString())
        HorizontalDivider(Modifier.padding(horizontal = 35.dp))

        AnimatedContent(
            targetState = number
        ) { value ->
            when(value){
                0-> Box(modifier = Modifier.size(60.dp).background(Color.Red))
                1-> OutlinedButton(
                    modifier = Modifier.width(300.dp),
                    onClick = {}
                ){
                    Text(text = "soy un boton")
                }
                2-> HorizontalDivider()
                3-> Text(text = "Un texto")
            }

        }
    }

}