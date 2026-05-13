package com.arlekin.testpizzamobileapp.data.remote

import com.arlekin.testpizzamobileapp.data.remote.dto.PizzaResponseDto
import retrofit2.http.GET

interface PizzaApi {
    @GET("api/pizzas")
    suspend fun getPizzas(): PizzaResponseDto
}