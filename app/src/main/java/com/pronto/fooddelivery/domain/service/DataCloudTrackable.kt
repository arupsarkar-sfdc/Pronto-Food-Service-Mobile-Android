package com.pronto.fooddelivery.domain.service

import com.pronto.fooddelivery.data.service.ProfileDataService
import com.pronto.fooddelivery.data.service.EngagementServiceImpl

/**
 * Interface mirroring iOS DataCloudTrackable protocol.
 */
interface DataCloudTrackable {
    val engagementService: EngagementService
    val profileService: ProfileDataService

    fun trackScreenView(screenName: String) {
        engagementService.trackScreenView(screenName)
    }

    fun trackProductView(productId: String, name: String, price: Double?) {
        engagementService.trackAction("trackProductView", mapOf(
            "productId" to productId,
            "productName" to name,
            "price" to (price ?: 0.0)
        ))
    }

    fun trackProfileUpdate(firstName: String, lastName: String, email: String) {
        profileService.setKnownProfile(firstName, lastName, email)
        engagementService.trackIdentity(firstName, lastName, email)
    }
}
