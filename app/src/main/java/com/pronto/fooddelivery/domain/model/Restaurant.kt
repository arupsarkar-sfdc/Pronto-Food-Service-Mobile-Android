package com.pronto.fooddelivery.domain.model

data class Restaurant(
    val id: String,
    val name: String,
    val rating: Double,
    val deliveryTimeMinutes: Int,
    val personalizedScore: Double = 0.0
)
