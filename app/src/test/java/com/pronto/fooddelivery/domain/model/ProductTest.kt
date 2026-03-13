package com.pronto.fooddelivery.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ProductTest {
    @Test
    fun `product should have correct properties`() {
        val product = Product(
            id = "1",
            name = "Pizza",
            description = "Delicious pizza",
            price = 12.99,
            imageUrl = "https://example.com/pizza.jpg",
            category = "Italian"
        )
        
        assertEquals("1", product.id)
        assertEquals("Pizza", product.name)
        assertEquals("Delicious pizza", product.description)
        assertEquals(12.99, product.price, 0.0)
        assertEquals("https://example.com/pizza.jpg", product.imageUrl)
        assertEquals("Italian", product.category)
    }
}
