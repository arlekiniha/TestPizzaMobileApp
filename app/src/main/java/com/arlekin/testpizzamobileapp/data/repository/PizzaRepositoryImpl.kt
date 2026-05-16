package com.arlekin.testpizzamobileapp.data.repository

import com.arlekin.testpizzamobileapp.data.mappers.toDomain
import com.arlekin.testpizzamobileapp.data.remote.PizzaApi
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PizzaRepositoryImpl @Inject constructor(
    private val api: PizzaApi
) : PizzaRepository {

    private var cachedPizzas: List<Pizza>? = null

    override suspend fun getPizzas(): List<Pizza> {
        return cachedPizzas ?: run {
            val response = api.getPizzas()
            val pizzas = response.pizzas.map { it.toDomain() }
            cachedPizzas = pizzas
            pizzas
        }
    }
}
