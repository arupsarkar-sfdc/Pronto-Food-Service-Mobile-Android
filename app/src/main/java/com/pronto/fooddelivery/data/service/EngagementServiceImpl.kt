package com.pronto.fooddelivery.data.service

import com.pronto.fooddelivery.domain.service.EngagementService
import com.salesforce.marketingcloud.cdp.CdpEvent
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdk
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EngagementServiceImpl @Inject constructor() : EngagementService {

    override fun trackScreenView(screenName: String, attributes: Map<String, Any>) {
        Timber.tag("Engagement").d("Tracking Screen View: $screenName with attributes: $attributes")
        
        SFMCSdk.requestSdk { sdk ->
            sdk.cdp()?.trackEvent(
                CdpEvent.screenView(screenName, attributes)
            )
        }
    }

    override fun trackAction(actionName: String, attributes: Map<String, Any>) {
        Timber.tag("Engagement").d("Tracking Action: $actionName with attributes: $attributes")
        
        SFMCSdk.requestSdk { sdk ->
            sdk.cdp()?.trackEvent(
                CdpEvent.custom(actionName, attributes)
            )
        }
    }
}
