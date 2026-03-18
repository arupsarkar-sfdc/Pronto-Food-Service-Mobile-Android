package com.pronto.fooddelivery.domain.repository

import com.pronto.fooddelivery.domain.model.Restaurant
import kotlinx.coroutines.flow.Flow

interface RestaurantRepository {
    fun getRestaurants(): Flow<List<Restaurant>>
}
