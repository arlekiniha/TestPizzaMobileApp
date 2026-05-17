package com.arlekin.testpizzamobileapp.data.repository

import com.arlekin.testpizzamobileapp.data.mappers.toDomain
import com.arlekin.testpizzamobileapp.data.remote.PizzaApi
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import kotlinx.coroutines.sync.Mutex
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PizzaRepositoryImpl @Inject constructor(
    private val api: PizzaApi
) : PizzaRepository {

    private var cachedPizzas: List<Pizza>? = null

    override suspend fun getPizzas(skipCache: Boolean): List<Pizza> {
        return if (skipCache.not()) {
            cachedPizzas ?: retrievePizzas()
        } else {
            retrievePizzas()
        }
    }

    override suspend fun fetchPizzas() {
        retrievePizzas()
    }

    private suspend fun retrievePizzas(): List<Pizza> {
        val response = api.getPizzas()
        return response.pizzas.map { it.toDomain() }.also {
            cachedPizzas = it
        }
    }
}
