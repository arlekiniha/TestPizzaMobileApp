package com.arlekin.testpizzamobileapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PizzaDto(
    val id: String,
    val name: String,
    val description: String,

    @SerializedName("image_url")
    val imageUrl: String,

    val variants: List<PizzaVariantDto>,

    @SerializedName("default_size")
    val defaultSize: String
)