package com.pronto.fooddelivery.domain.service

interface EngagementService {
    fun trackScreenView(screenName: String, attributes: Map<String, Any> = emptyMap())
    fun trackAction(actionName: String, attributes: Map<String, Any> = emptyMap())
}
