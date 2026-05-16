package com.arlekin.testpizzamobileapp.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.arlekin.testpizzamobileapp.presentation.ui.components.OrderBar
import com.arlekin.testpizzamobileapp.presentation.ui.components.PizzaBackgroundCircle
import com.arlekin.testpizzamobileapp.presentation.ui.components.PizzaImage
import com.arlekin.testpizzamobileapp.presentation.ui.components.RoundIconButton
import com.arlekin.testpizzamobileapp.presentation.ui.components.SizeSelector

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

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

            PizzaImage(imageUrl = state.selectedPizzaImage)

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
                    text = state.selectedPizzaName,
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            Spacer(Modifier.height(24.dp))

            SizeSelector(
                selected = state.selectedSize.name,
                onSelect = { size ->
                    viewModel.selectPizzasSize(PizzaSize.valueOf(size))
                }
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = state.selectedPizzaDescription,
                modifier = Modifier.padding(horizontal = 40.dp),
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(Modifier.weight(1f))

            OrderBar(
                count = state.pizzaQuantity,
                price = state.totalPrice.removePrefix("$").toDoubleOrNull() ?: 0.0,
                onIncrement = { viewModel.addAmount() },
                onDecrement = { viewModel.decreaseAmount() },
                onAdd = {},
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }
    }
}

@Preview
@Composable
private fun ScreenPreview() {
    MainScreen()
}