package com.arlekin.testpizzamobileapp.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arlekin.testpizzamobileapp.R
import com.arlekin.testpizzamobileapp.presentation.ui.components.OrderBar
import com.arlekin.testpizzamobileapp.presentation.ui.components.PizzaBackgroundCircle
import com.arlekin.testpizzamobileapp.presentation.ui.components.PizzaImage
import com.arlekin.testpizzamobileapp.presentation.ui.components.RoundIconButton
import com.arlekin.testpizzamobileapp.presentation.ui.components.SizeSelector

@Composable
fun PizzaDetailScreen() {

    var selectedSize by remember { mutableStateOf("L") }
    var count by remember { mutableIntStateOf(1) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        PizzaBackgroundCircle()

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(40.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                RoundIconButton(Icons.Default.ArrowBack) {}
                RoundIconButton(Icons.Default.FavoriteBorder) {}
            }

            Spacer(Modifier.height(20.dp))

            PizzaImage(R.drawable.pizza1)

            Spacer(Modifier.height(40.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Pizzas",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.Black.copy(alpha = 0.7f)
                    )
                )
                Text(
                    text = "Pepperoni Blast",
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            Spacer(Modifier.height(24.dp))

            SizeSelector(
                selected = selectedSize,
                onSelect = { selectedSize = it }
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "The combination of perfectly melted mozzarella cheese, tangy tomato sauce, and a crispy yet chewy crust creates a harmonious balance that leaves you wanting more.",
                modifier = Modifier.padding(horizontal = 40.dp),
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(Modifier.weight(1f))

            OrderBar(
                count = count,
                price = 17.99,
                onIncrement = { count++ },
                onDecrement = { if (count > 1) count-- },
                onAdd = {}
            )
        }
    }
}

@Preview
@Composable
private fun ScreenPreview() {
    PizzaDetailScreen()
}