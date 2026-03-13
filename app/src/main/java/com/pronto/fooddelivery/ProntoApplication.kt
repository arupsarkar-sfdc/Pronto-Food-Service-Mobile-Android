package com.pronto.fooddelivery

import android.app.Application
import com.salesforce.marketingcloud.cdp.CdpConfig
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdk
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkModuleConfig
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import com.pronto.fooddelivery.BuildConfig

@HiltAndroidApp
class ProntoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        initializeSFMCSdk()
    }

    private fun initializeSFMCSdk() {
        // App ID and Endpoint from your iOS screenshot
        val appId = "ce333cb4-dc26-4fe0-afe4-2b79e01c8a49"
        val endpoint = "mnrw0zbyh0yt0mldmmytqzrxg0.c360a.salesforce.com"

        try {
            // Mirroring your iOS CdpConfigBuilder(appId: appId, endpoint: endpoint)
            val cdpConfig = CdpConfig.Builder(
                context = this,
                appId = appId,
                endpoint = endpoint
            ).build()

            SFMCSdk.configure(this, SFMCSdkModuleConfig.build {
                cdpModuleConfig = cdpConfig
            }) { initStatus ->
                Timber.tag("ProntoSDKInit").d("SFMC SDK initialized: ${initStatus.status}")
            }
        } catch (e: Exception) {
            Timber.tag("ProntoSDKInit").e(e, "SFMC SDK initialization failed: ${e.message}")
        }
    }
}
