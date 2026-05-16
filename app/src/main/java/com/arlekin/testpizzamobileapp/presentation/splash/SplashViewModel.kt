package com.arlekin.testpizzamobileapp.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val repository: PizzaRepository
) : ViewModel() {

    private val _stateFlow = MutableStateFlow(SplashState())
    val stateFlow = _stateFlow.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                val pizzas = repository.getPizzas()

                delay(1500)

                _stateFlow.value = SplashState(
                    isLoading = false,
                    pizzas = pizzas
                )
            } catch (e: Exception) {
                _stateFlow.value = SplashState(
                    isLoading = false,
                    error = e.message ?: "Unknown Error"
                )
            }
        }
    }
}

