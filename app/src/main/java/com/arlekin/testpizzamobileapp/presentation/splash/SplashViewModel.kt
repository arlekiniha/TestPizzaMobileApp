package com.arlekin.testpizzamobileapp.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val repository: PizzaRepository
) : ViewModel() {

    var state = SplashState()
    private set

    init {
        loadData()
    }

    private fun loadData(){
        viewModelScope.launch {
            try {
                val pizzas = repository.getPizzas()

                delay(1500)

                state = state.copy(
                    isLoading = false,
                    pizzas = pizzas
                )
            } catch (e: Exception) {
                state = state.copy(
                    isLoading = false,
                    error= e.message ?: "Unknown Error"
                )
            }
        }
    }
}