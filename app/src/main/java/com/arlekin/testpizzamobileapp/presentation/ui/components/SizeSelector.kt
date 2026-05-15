package com.arlekin.testpizzamobileapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em

@Composable
fun SizeSelector(
    selected: String,
    onSelect: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 40.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        listOf("S", "M", "L").forEach { size ->
            val isSelected = size == selected

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .shadow(8.dp, CircleShape)
                    .background(
                        if (isSelected) Color.Black else Color.White,
                        CircleShape
                    )
                    .clickable { onSelect(size) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = size,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = if (isSelected) Color.White else Color.Black,
                        letterSpacing = (-0.02).em
                    )
                )
            }
        }
    }
}

@Preview
@Composable
private fun SelectorPreview() {
    SizeSelector(selected = "M", onSelect = {})
}
