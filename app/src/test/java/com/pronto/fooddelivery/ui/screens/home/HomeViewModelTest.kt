package com.pronto.fooddelivery.ui.screens.home

import com.pronto.fooddelivery.data.service.ProfileDataService
import com.pronto.fooddelivery.domain.model.Restaurant
import com.pronto.fooddelivery.domain.repository.RestaurantRepository
import com.pronto.fooddelivery.domain.service.EngagementService
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.After
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val repository = mockk<RestaurantRepository>()
    private val engagementService = mockk<EngagementService>(relaxed = true)
    private val profileService = mockk<ProfileDataService>(relaxed = true)
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        every { repository.getRestaurants() } returns flowOf(
            listOf(Restaurant("1", "Test", 4.0, 20, "TestCategory", ""))
        )
        viewModel = HomeViewModel(repository, engagementService, profileService)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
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
