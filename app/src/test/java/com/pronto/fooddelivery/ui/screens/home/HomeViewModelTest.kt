package com.pronto.fooddelivery.ui.screens.home

import com.pronto.fooddelivery.domain.model.Restaurant
import com.pronto.fooddelivery.domain.repository.RestaurantRepository
import com.pronto.fooddelivery.domain.service.EngagementService
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class HomeViewModelTest {

    private val repository = mockk<RestaurantRepository>()
    private val engagementService = mockk<EngagementService>(relaxed = true)
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        every { repository.getRestaurants() } returns flowOf(
            listOf(Restaurant("1", "Test", 4.0, 20))
        )
        viewModel = HomeViewModel(repository, engagementService)
    }

    @Test
    fun `viewModel should fetch restaurants on init`() {
        val restaurants = viewModel.restaurants.value
        assertEquals(1, restaurants.size)
        assertEquals("Test", restaurants[0].name)
    }

    @Test
    fun `viewModel should track screen view on init`() {
        verify { engagementService.trackScreenView("HomeScreen") }
    }
}
