package com.arlekin.testpizzamobileapp.presentation.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.arlekin.testpizzamobileapp.presentation.ui.components.*

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var isZoomed by remember { mutableStateOf(false) }
    var contentVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        contentVisible = true
    }

    val currentPizzaIndex = state.pizzas.indexOfFirst { it.id == state.selectedPizzaId }
    val prevPizza = if (currentPizzaIndex > 0) state.pizzas[currentPizzaIndex - 1]
    else if (state.pizzas.size > 1) state.pizzas.last()
    else null

    val nextPizza = if (currentPizzaIndex < state.pizzas.size - 1) state.pizzas[currentPizzaIndex + 1]
    else if (state.pizzas.size > 1) state.pizzas.first()
    else null

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        PizzaBackgroundCircle()

        AnimatedVisibility(
            visible = contentVisible,
            enter = fadeIn(tween(800, delayMillis = 300)) + slideInVertically(
                initialOffsetY = { it / 4 },
                animationSpec = tween(800, delayMillis = 300)
            )
        ) {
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

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp),
                    contentAlignment = Alignment.Center
                ) {
                    prevPizza?.let {
                        SidePizzaImage(
                            imageUrl = it.image,
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .offset(x = (-150).dp),
                            onClick = { viewModel.selectPizza(it.id) }
                        )
                    }

                    nextPizza?.let {
                        SidePizzaImage(
                            imageUrl = it.image,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .offset(x = 150.dp),
                            onClick = { viewModel.selectPizza(it.id) }
                        )
                    }

                    PizzaImage(
                        imageUrl = state.selectedPizzaImage,
                        size = state.selectedSize,
                        onZoomClick = { isZoomed = true }
                    )
                }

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

        if (isZoomed) {
            ZoomablePizzaImage(
                imageUrl = state.selectedPizzaImage,
                onDismiss = { isZoomed = false }
            )
        }
    }

}

@Preview
@Composable
private fun ScreenPreview() {
    MainScreen()
}
