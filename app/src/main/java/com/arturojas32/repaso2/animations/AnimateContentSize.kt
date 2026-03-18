package com.arturojas32.repaso2.animations

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso2.ui.theme.Pastel


@Composable
fun MyAnimatedContentSize(modifier: Modifier) {

    var expanded: Boolean by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .background(Pastel)
            .animateContentSize()
            .height(if (expanded) 300.dp else 150.dp)
        , contentAlignment = Alignment.Center
    ) {

        Text(text = "hooooooooooooooola", color = Color.Black)
    }
}