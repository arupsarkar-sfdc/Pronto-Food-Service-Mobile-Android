package com.pronto.fooddelivery.domain.strategy

import com.pronto.fooddelivery.domain.model.Restaurant
import org.junit.Assert.assertEquals
import org.junit.Test

class RestaurantSortStrategyTest {

    private val restaurants = listOf(
        Restaurant("1", "A", 4.0, 30, "Pizza", "", 0.5),
        Restaurant("2", "B", 4.5, 20, "Burger", "", 0.8),
        Restaurant("3", "C", 3.5, 40, "Sushi", "", 0.2)
    )

    @Test
    fun `RatingSortStrategy should sort by rating descending`() {
        val strategy = RatingSortStrategy()
        val sorted = strategy.sort(restaurants)
        assertEquals("2", sorted[0].id)
        assertEquals("1", sorted[1].id)
        assertEquals("3", sorted[2].id)
    }

    @Test
    fun `DeliveryTimeSortStrategy should sort by time ascending`() {
        val strategy = DeliveryTimeSortStrategy()
        val sorted = strategy.sort(restaurants)
        assertEquals("2", sorted[0].id)
        assertEquals("1", sorted[1].id)
        assertEquals("3", sorted[2].id)
    }
}
