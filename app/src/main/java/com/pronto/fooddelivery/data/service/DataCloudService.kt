package com.pronto.fooddelivery.data.service

import android.content.Context
import com.pronto.fooddelivery.domain.model.DataCloudConfiguration
import com.pronto.fooddelivery.domain.service.EngagementService
import com.salesforce.marketingcloud.cdp.CdpConfig
import com.salesforce.marketingcloud.cdp.CdpSdk
import com.salesforce.marketingcloud.cdp.consent.Consent
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdk
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkModuleConfig
import com.salesforce.marketingcloud.sfmcsdk.components.logging.LogLevel
import com.salesforce.marketingcloud.sfmcsdk.components.logging.LogListener
import dagger.hilt.android.qualifiers.ApplicationContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * NAME: DataCloudService
 * FUNCTIONALITY: Centralized manager for the Salesforce Engagement SDK.
 */
@Singleton
class DataCloudService @Inject constructor(
    @ApplicationContext private val context: Context,
    private val engagementService: EngagementService
) {
    private var isConfigured = false

    fun configure(config: DataCloudConfiguration) {
        if (isConfigured) return

        if (config.enableLogging) {
            SFMCSdk.setLogging(LogLevel.DEBUG, LogListener.AndroidLogger())
        }

        val cdpConfig = CdpConfig.Builder(context, config.appId, config.endpoint)
            .trackLifecycle(config.trackLifecycle)
            .trackScreens(config.trackScreens)
            .sessionTimeout(config.sessionTimeoutInSeconds.toLong())
            .build()

        SFMCSdk.configure(context, SFMCSdkModuleConfig.build {
            cdpModuleConfig = cdpConfig
        }) { status ->
            if (status.status == com.salesforce.marketingcloud.sfmcsdk.InitializationStatus.SUCCESS) {
                isConfigured = true
                
                // CRITICAL FIX: Restore the Consent Opt-In that was missing in Build 1.1.0
                CdpSdk.requestSdk { sdk ->
                    sdk.consent = Consent.OPT_IN
                    
                    // Now that consent is set, log the full state (Device ID will now be visible)
                    SFMCSdk.requestSdk { sfmc ->
                        val state = sfmc.getSdkState().toString(2)
                        engagementService.logPayload("--- SDK INITIALIZED ---\n$state")
                    }
                }
            }
        }
    }
}
