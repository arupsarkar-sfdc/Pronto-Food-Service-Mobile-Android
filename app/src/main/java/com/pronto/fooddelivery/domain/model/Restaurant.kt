package com.pronto.fooddelivery.domain.model

data class Restaurant(
    val id: String,
    val name: String,
    val rating: Double,
    val deliveryTimeMinutes: Int,
    val category: String, // e.g., "Pizza", "Burger"
    val imageUrl: String,
    val personalizedScore: Double = 0.0
)
