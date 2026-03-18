package com.pronto.fooddelivery.data.repository

import com.pronto.fooddelivery.domain.model.Restaurant
import com.pronto.fooddelivery.domain.repository.RestaurantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RestaurantRepositoryImpl @Inject constructor() : RestaurantRepository {
    override fun getRestaurants(): Flow<List<Restaurant>> {
        return flowOf(
            listOf(
                Restaurant("1", "Pizza Palace", 4.5, 25, "Pizza"),
                Restaurant("2", "Burger Bar", 4.2, 15, "Burger"),
                Restaurant("3", "Sushi Select", 4.8, 40, "Sushi"),
                Restaurant("4", "Taco Town", 3.9, 20, "Taco")
            )
        )
    }
}
