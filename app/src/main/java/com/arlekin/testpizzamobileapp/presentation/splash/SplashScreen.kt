package com.arlekin.testpizzamobileapp.presentation.splash

import androidx.compose.runtime.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.ui.unit.dp
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Highlight
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    onFinished: () -> Unit
) {
    val state = viewModel.stateFlow.collectAsState().value

    val frames = listOf(
        com.arlekin.testpizzamobileapp.R.drawable.splash_0,
        com.arlekin.testpizzamobileapp.R.drawable.splash_1,
        com.arlekin.testpizzamobileapp.R.drawable.splash_2,
        com.arlekin.testpizzamobileapp.R.drawable.splash_3,
        com.arlekin.testpizzamobileapp.R.drawable.splash_4,
        com.arlekin.testpizzamobileapp.R.drawable.splash_5,
        com.arlekin.testpizzamobileapp.R.drawable.splash_6,
        com.arlekin.testpizzamobileapp.R.drawable.splash_7,
        com.arlekin.testpizzamobileapp.R.drawable.splash_8
    )

    var frameIndex by remember { mutableStateOf(0) }
    val isAnimationFinished = frameIndex == frames.lastIndex

    LaunchedEffect(Unit) {
        while (frameIndex < frames.lastIndex) {
            delay(150)
            frameIndex++
        }
    }

    LaunchedEffect(frameIndex, state.isLoading) {
        if (isAnimationFinished && !state.isLoading) {
            onFinished()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = frames[frameIndex]),
            contentDescription = null,
            modifier = Modifier.size(270.dp)
        )
    }
}
