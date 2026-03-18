package com.pronto.fooddelivery.ui.screens.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pronto.fooddelivery.domain.model.Restaurant
import com.pronto.fooddelivery.domain.repository.RestaurantRepository
import com.pronto.fooddelivery.domain.service.EngagementService
import com.pronto.fooddelivery.domain.service.DataCloudTrackable
import com.pronto.fooddelivery.data.service.ProfileDataService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * NAME: HomeViewModel
 * FUNCTIONALITY: The presentation logic for the Home screen. It implements the 
 * DataCloudTrackable interface to provide seamless event tracking. It manages the 
 * restaurant list state and the aggregated log buffer for the UI Inspector.
 * 
 * DEPENDENCIES: 
 * - RestaurantRepository (Data source)
 * - EngagementService (Behavioral tracking)
 * - ProfileDataService (Identity management)
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    override val engagementService: EngagementService,
    override val profileService: ProfileDataService
) : ViewModel(), DataCloudTrackable {

    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    val restaurants: StateFlow<List<Restaurant>> = _restaurants

    // Aggregated log buffer for the 'LIVE SALESFORCE LOGS' card
    private val _logBuffer = MutableStateFlow<List<String>>(listOf("Application Started..."))
    val fullLog: StateFlow<String> = _logBuffer.map { it.joinToString("\n\n") }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), "")

    init {
        fetchRestaurants()
        trackScreenView("HomeScreen")
        observePayloads()
    }

    private fun fetchRestaurants() {
        viewModelScope.launch {
            restaurantRepository.getRestaurants().collect {
                _restaurants.value = it
            }
        }
    }

    private fun observePayloads() {
        viewModelScope.launch {
            engagementService.latestPayload.collect { payload ->
                val currentLogs = _logBuffer.value.toMutableList()
                currentLogs.add(payload)
                _logBuffer.value = currentLogs
            }
        }
    }

    /**
     * Triggers an identity update mirroring the iOS trackProfileUpdate logic.
     */
    fun updateIdentity(firstName: String, lastName: String, email: String) {
        trackProfileUpdate(firstName, lastName, email)
    }

    /**
     * Triggers a Catalog Event when a restaurant is selected.
     */
    fun trackRestaurantClick(restaurant: Restaurant) {
        engagementService.trackCatalogView(
            id = restaurant.category,
            type = "ViewCatalogObject"
        )
    }
}
