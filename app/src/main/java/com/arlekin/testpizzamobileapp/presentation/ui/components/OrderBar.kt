package com.arlekin.testpizzamobileapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Accent
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Highlight

@Composable
fun OrderBar(
    count: Int,
    price: Double,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = Modifier
            .width(326.dp)
            .height(48.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .width(143.dp)
                .height(48.dp)
                .background(Highlight, RoundedCornerShape(36.dp))
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .align(Alignment.CenterStart)
                    .shadow(4.dp, CircleShape)
                    .background(Color.White, CircleShape)
                    .clickable { onDecrement() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Minus",
                    tint = Color.Black,
                    modifier = Modifier.size(14.dp)
                )
            }

            Text(
                text = count.toString(),
                modifier = Modifier
                    .width(47.dp)
                    .align(Alignment.Center),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 24.sp,
                    lineHeight = 24.sp,
                    color = Color.Black
                )
            )

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .align(Alignment.CenterEnd)
                    .shadow(4.dp, CircleShape)
                    .background(Color.White, CircleShape)
                    .clickable { onIncrement() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Plus",
                    tint = Color.Black,
                    modifier = Modifier.size(14.dp)
                )
            }
        }

        Text(
            text = "$${"%.2f".format(price)}",
            modifier = Modifier.width(100.dp),
            textAlign = TextAlign.Center,
            style = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 24.sp,
                lineHeight = 24.sp,
                color = Color.Black
            )
        )

        Box(
            modifier = Modifier
                .width(83.dp)
                .height(48.dp)
                .background(Accent, RoundedCornerShape(36.dp))
                .clickable { onAdd() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Add",
                style = TextStyle(
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 24.sp,
                    lineHeight = 24.sp,
                    color = Color.White
                )
            )
        }
    }
}

@Preview
@Composable
private fun OrderBarPreview() {
    OrderBar(count = 1, price = 24.50, onIncrement = {}, onDecrement = {}, onAdd = {})
}