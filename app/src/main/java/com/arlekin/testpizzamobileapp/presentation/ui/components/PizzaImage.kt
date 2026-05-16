package com.arlekin.testpizzamobileapp.presentation.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.arlekin.testpizzamobileapp.presentation.ui.screens.PizzaSize

@Composable
fun PizzaImage(imageUrl: String, size: PizzaSize, modifier: Modifier = Modifier) {
    val pizzaSize by animateDpAsState(
        targetValue = when (size) {
            PizzaSize.S -> 200.dp
            PizzaSize.M -> 250.dp
            PizzaSize.L -> 300.dp
        },
        label = "PizzaSize"
    )

    Box(
        modifier = modifier
            .size(pizzaSize)
            .shadow(8.dp, CircleShape)
            .clip(CircleShape)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun SidePizzaImage(
    imageUrl: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(200.dp)
            .shadow(4.dp, CircleShape)
            .clip(CircleShape)
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}
