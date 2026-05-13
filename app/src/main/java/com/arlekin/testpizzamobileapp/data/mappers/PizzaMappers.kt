package com.arlekin.testpizzamobileapp.data.mappers

import com.arlekin.testpizzamobileapp.data.remote.dto.PizzaDto
import com.arlekin.testpizzamobileapp.data.remote.dto.PizzaVariantDto
import com.arlekin.testpizzamobileapp.domain.model.Pizza
import com.arlekin.testpizzamobileapp.domain.model.PizzaSize
import com.arlekin.testpizzamobileapp.domain.model.PizzaVariant

fun PizzaDto.toDomain(): Pizza {
    return Pizza(
        id = id,
        name = name,
        description = description,
        imageUrl = imageUrl,
        variants = variants.map { it.toDomain() },
        defaultSize = PizzaSize.valueOf(defaultSize)
    )
}

fun PizzaVariantDto.toDomain(): PizzaVariant {
    return PizzaVariant(
        size = PizzaSize.valueOf(size),
        price = price
    )
}