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
                Restaurant("1", "Pizza Palace", 4.5, 25, "Pizza", "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=500&q=80"),
                Restaurant("2", "Burger Bar", 4.2, 15, "Burger", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=500&q=80"),
                Restaurant("3", "Sushi Select", 4.8, 40, "Sushi", "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=500&q=80"),
                Restaurant("4", "Taco Town", 3.9, 20, "Taco", "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=500&q=80")
            )
        )
    }
}
