package com.arlekin.testpizzamobileapp.presentation.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Highlight

@Composable
fun PizzaBackgroundCircle(
    targetOffsetY: Dp = 250.dp
) {
    var animationStarted by remember { mutableStateOf(false) }
    
    val animatedOffsetY by animateDpAsState(
        targetValue = if (animationStarted) targetOffsetY else 1000.dp,
        animationSpec = tween(1000),
        label = "CircleRise"
    )

    LaunchedEffect(Unit) {
        animationStarted = true
    }

    Canvas(modifier = Modifier
        .fillMaxWidth()
        .height(1.dp) // Height doesn't matter for drawCircle, but needed for layout
        .offset(y = animatedOffsetY)
    ){
        this.drawCircle(color = Highlight, radius = 900f)
    }
}
