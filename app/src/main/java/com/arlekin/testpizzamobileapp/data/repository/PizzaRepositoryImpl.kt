package com.arlekin.testpizzamobileapp.data.repository

import com.arlekin.testpizzamobileapp.data.mappers.toDomain
import com.arlekin.testpizzamobileapp.data.remote.PizzaApi
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
import javax.inject.Inject

class PizzaRepositoryImpl @Inject constructor(
    private val api: PizzaApi
) : PizzaRepository {
    override suspend fun getPizzas(): List<Pizza> {
        val response = api.getPizzas()
        return response.pizzas.map {it.toDomain()}
    }
}