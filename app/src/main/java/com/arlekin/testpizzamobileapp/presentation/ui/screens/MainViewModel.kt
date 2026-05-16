package com.arlekin.testpizzamobileapp.presentation.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.model.PizzaSize as DomainPizzaSize
import com.arlekin.testpizzamobileapp.domain.model.MoneyAmount
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import com.arlekin.testpizzamobileapp.domain.usecase.PriceCalculatorUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

import java.util.Locale

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: PizzaRepository,
    private val priceCalculatorUseCase: PriceCalculatorUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(
        PizzaScreenState(
            pizzas = emptyList(),
            selectedSize = PizzaSize.M,
            totalPrice = "",
            pizzaQuantity = 1,
            selectedPizzaId = ""
        )
    )
    val state: StateFlow<PizzaScreenState> = _state.asStateFlow()

    private var allPizzas: List<Pizza> = emptyList()

    init {
        loadPizzas()
    }

    fun loadPizzas() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                allPizzas = repository.getPizzas()
                val firstPizza = allPizzas.firstOrNull()
                _state.update {
                    it.copy(
                        pizzas = allPizzas.map { pizza ->
                            PizzaUi(
                                id = pizza.id,
                                name = pizza.name,
                                image = pizza.imageUrl,
                                variants = pizza.variants.map { variant ->
                                    PizzaVariantUi(
                                        size = variant.size.toUi(),
                                        price = variant.price
                                    )
                                }
                            )
                        },
                        selectedPizzaId = firstPizza?.id ?: "",
                        selectedPizzaName = firstPizza?.name ?: "",
                        selectedPizzaDescription = firstPizza?.description ?: "",
                        selectedPizzaImage = firstPizza?.imageUrl ?: "",
                        selectedSize = firstPizza?.defaultSize?.toUi() ?: PizzaSize.M,
                        isLoading = false
                    )
                }
                updatePrice()
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    fun selectPizza(pizzaId: String) {
        val pizza = allPizzas.find { it.id == pizzaId }
        _state.update {
            it.copy(
                selectedPizzaId = pizzaId,
                selectedPizzaName = pizza?.name ?: "",
                selectedPizzaDescription = pizza?.description ?: "",
                selectedPizzaImage = pizza?.imageUrl ?: ""
            )
        }
        updatePrice()
    }

    fun selectPizzasSize(size: PizzaSize) {
        _state.update { it.copy(selectedSize = size) }
        updatePrice()
    }

    fun addAmount() {
        _state.update { it.copy(pizzaQuantity = it.pizzaQuantity + 1) }
        updatePrice()
    }

    fun decreaseAmount() {
        _state.update {
            if (it.pizzaQuantity > 1) {
                it.copy(pizzaQuantity = it.pizzaQuantity - 1)
            } else it
        }
        updatePrice()
    }

    private fun updatePrice() {
        val currentState = _state.value
        val pizza = allPizzas.find { it.id == currentState.selectedPizzaId } ?: return
        val moneyAmount =
            priceCalculatorUseCase(pizza, currentState.selectedSize.toDomain(), currentState.pizzaQuantity)
        val priceString = when (moneyAmount) {
            is MoneyAmount.DollarAmount -> {
                "$" + String.format(Locale.US, "%.2f", moneyAmount.cents / 100.0)
            }
        }
        _state.update { it.copy(totalPrice = priceString) }
    }

    private fun DomainPizzaSize.toUi(): PizzaSize = when (this) {
        DomainPizzaSize.S -> PizzaSize.S
        DomainPizzaSize.M -> PizzaSize.M
        DomainPizzaSize.L -> PizzaSize.L
    }

    private fun PizzaSize.toDomain(): DomainPizzaSize = when (this) {
        PizzaSize.S -> DomainPizzaSize.S
        PizzaSize.M -> DomainPizzaSize.M
        PizzaSize.L -> DomainPizzaSize.L
    }
}

data class PizzaScreenState(
    val pizzas: List<PizzaUi>,
    val selectedSize: PizzaSize,
    val totalPrice: String,
    val pizzaQuantity: Int,
    val selectedPizzaId: String,
    val selectedPizzaName: String = "",
    val selectedPizzaDescription: String = "",
    val selectedPizzaImage: String = "",
    val isLoading: Boolean = false
)

enum class PizzaSize {
    S, M, L
}

data class PizzaUi(
    val id: String,
    val name: String,
    val image: String,
    val variants: List<PizzaVariantUi>
)

data class PizzaVariantUi(
    val size: PizzaSize,
    val price: Double
)
