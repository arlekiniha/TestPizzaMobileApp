package com.arlekin.testpizzamobileapp.domain.usecase

import com.arlekin.testpizzamobileapp.domain.model.MoneyAmount
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.model.PizzaSize
import javax.inject.Inject

class PriceCalculatorUseCase @Inject constructor() {
    operator fun invoke(pizza: Pizza, size: PizzaSize, amount: Int): MoneyAmount {
        val variant = pizza.variants.find { it.size == size } ?: pizza.variants.first()
        val cents = (variant.price * 100).toLong() * amount
        return MoneyAmount.DollarAmount(cents)
    }
}
