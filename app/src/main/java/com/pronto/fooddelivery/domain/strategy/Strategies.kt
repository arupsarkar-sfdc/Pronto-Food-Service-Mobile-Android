package com.pronto.fooddelivery.domain.strategy

import com.pronto.fooddelivery.domain.model.Restaurant

class RatingSortStrategy : RestaurantSortStrategy {
    override fun sort(restaurants: List<Restaurant>): List<Restaurant> {
        return restaurants.sortedByDescending { it.rating }
    }
}

class DeliveryTimeSortStrategy : RestaurantSortStrategy {
    override fun sort(restaurants: List<Restaurant>): List<Restaurant> {
        return restaurants.sortedBy { it.deliveryTimeMinutes }
    }
}
