package com.arlekin.testpizzamobileapp.domain.model

import com.arlekin.testpizzamobileapp.data.remote.dto.PizzaVariantDto

data class Pizza(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val variants: List<PizzaVariant>,
    val defaultSize: PizzaSize
)
