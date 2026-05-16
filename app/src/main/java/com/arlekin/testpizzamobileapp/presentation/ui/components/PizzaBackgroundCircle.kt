package com.arlekin.testpizzamobileapp.presentation.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Highlight

data class CircularButton(
    val onClick: () -> Unit,
    val isSelected: Boolean,
    val name: String
)

@Composable
fun PizzaBackgroundCircle() {
    Canvas(modifier = Modifier
        .fillMaxWidth()
        .offset(y = 250.dp)
    ){
        this.drawCircle(color = Highlight, radius = 900f)
    }
}

@Composable
fun CircularButtonsLayout(
    topContent: @Composable () -> Unit,
    bottomContent: @Composable () -> Unit,
    circularButtons: List<CircularButton>,
    modifier: Modifier = Modifier
) {

}
