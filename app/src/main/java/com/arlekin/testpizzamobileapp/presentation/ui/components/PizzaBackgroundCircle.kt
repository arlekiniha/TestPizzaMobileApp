package com.arlekin.testpizzamobileapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Highlight

@Composable
fun PizzaBackgroundCircle() {
    Box(
        modifier = Modifier
            .size(600.dp)
            .offset(x = (-120).dp, y = (-80).dp)
            .background(
                color = Highlight,
                shape = CircleShape
            )
    )
}
