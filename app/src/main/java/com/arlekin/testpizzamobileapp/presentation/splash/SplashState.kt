package com.arlekin.testpizzamobileapp.presentation.splash

import com.arlekin.testpizzamobileapp.domain.model.Pizza

data class SplashState(
    val isLoading: Boolean = true,
    val pizzas: List<Pizza>? = null,
    val error: String? = null
)

