package com.arlekin.testpizzamobileapp.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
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
                repository.fetchPizzas()

                _stateFlow.value = SplashState(
                    isLoading = false,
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

