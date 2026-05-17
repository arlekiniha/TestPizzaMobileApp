package com.arlekin.testpizzamobileapp.domain.repository

import com.arlekin.testpizzamobileapp.domain.model.Pizza

interface PizzaRepository {
    suspend fun getPizzas(skipCache: Boolean = false): List<Pizza>

    suspend fun fetchPizzas()
}
