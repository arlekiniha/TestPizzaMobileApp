package com.arlekin.testpizzamobileapp.domain.usecase

import com.arlekin.testpizzamobileapp.domain.model.MoneyAmount
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.model.PizzaSize
import javax.inject.Inject

import kotlin.math.roundToLong

class PriceCalculatorUseCase @Inject constructor() {
    operator fun invoke(pizza: Pizza, size: PizzaSize, amount: Int): MoneyAmount {
        val variant = pizza.variants.find { it.size == size } ?: pizza.variants.first()
        val cents = (variant.price * 100.0).roundToLong() * amount
        return MoneyAmount.DollarAmount(cents)
    }
}
