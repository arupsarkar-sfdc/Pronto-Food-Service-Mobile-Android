package com.pronto.fooddelivery.domain.strategy

import com.pronto.fooddelivery.domain.model.Restaurant

interface RestaurantSortStrategy {
    fun sort(restaurants: List<Restaurant>): List<Restaurant>
}
