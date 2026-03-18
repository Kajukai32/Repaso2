package com.arturojas32.repaso2.animations

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateValue
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.arturojas32.repaso2.ui.theme.ShinyIvysaurEyes
import com.arturojas32.repaso2.ui.theme.ShinyIvysaurFlower
import com.arturojas32.repaso2.ui.theme.ShinyIvysaurLeaves
import com.arturojas32.repaso2.ui.theme.ShinyIvysaurSpots

@Composable
fun MyInfiniteTransition(modifier: Modifier) {

    val infiniteTransition = rememberInfiniteTransition()
    val animatedBoxBackgroundColor by infiniteTransition.animateColor(
        initialValue = ShinyIvysaurFlower,
        targetValue = ShinyIvysaurEyes,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000), repeatMode = RepeatMode.Reverse
        )
    )
    val animatedBoxBorderColor by infiniteTransition.animateColor(
        initialValue = ShinyIvysaurSpots,
        targetValue = ShinyIvysaurLeaves,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000), repeatMode = RepeatMode.Reverse
        )
    )
    val animatedBoxSize: Dp by infiniteTransition.animateValue(
        initialValue = 300.dp,
        targetValue = 250.dp,
        typeConverter = Dp.VectorConverter,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 500), repeatMode = RepeatMode.Reverse
        )
    )
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(18.dp, alignment = Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(modifier = modifier
            .size(animatedBoxSize).clip(RoundedCornerShape(12))
            .background(animatedBoxBackgroundColor).border(
                width = 4.dp,
                color = animatedBoxBorderColor,
                shape = RoundedCornerShape(12)
            ))
    }

}