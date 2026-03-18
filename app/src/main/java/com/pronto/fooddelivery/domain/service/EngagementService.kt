package com.pronto.fooddelivery.domain.service

import kotlinx.coroutines.flow.SharedFlow

interface EngagementService {
    val latestPayload: SharedFlow<String>
    
    fun logPayload(json: String)
    fun trackScreenView(screenName: String, attributes: Map<String, Any> = emptyMap())
    fun trackAction(actionName: String, attributes: Map<String, Any> = emptyMap())
    fun trackIdentity(firstName: String, lastName: String, email: String)
    fun trackCatalogView(id: String, type: String)
}
