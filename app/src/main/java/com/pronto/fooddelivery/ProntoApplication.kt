package com.pronto.fooddelivery

import android.app.Application
import com.pronto.fooddelivery.data.service.DataCloudService
import com.pronto.fooddelivery.domain.model.DataCloudConfiguration
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import javax.inject.Inject

/**
 * NAME: ProntoApplication
 * FUNCTIONALITY: Acts as the global entry point for the Android application. It initializes 
 * dependency injection via Hilt and bootstraps the Salesforce Data Cloud (CDP) SDK 
 * using the centralized DataCloudService.
 * 
 * DEPENDENCIES: 
 * - Hilt (@HiltAndroidApp)
 * - DataCloudService (Centralized SDK Manager)
 * - DataCloudConfiguration (Environment settings)
 * 
 * REFERENCES: 
 * - Salesforce SDK Initialization: https://help.salesforce.com/s/articleView?id=sf.c360_a_setup_mobile_connector.htm
 */
@HiltAndroidApp
class ProntoApplication : Application() {
    
    @Inject lateinit var dataCloudService: DataCloudService

    override fun onCreate() {
        super.onCreate()
        
        // Plant Timber tree for robust logging during development
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        
        // Mirroring the iOS pattern: Define the configuration and initialize the service.
        // This configuration object holds our unique Salesforce credentials.
        val config = DataCloudConfiguration(
            appId = "ce333cb4-dc26-4fe0-afe4-2b79e01c8a49",
            endpoint = "mnrw0zbyh0yt0mldmmytqzrxg0.c360a.salesforce.com",
            enableLogging = true,
            trackLifecycle = true,
            trackScreens = true
        )
        
        // Initialize the SDK one time at app launch
        dataCloudService.configure(config)
    }
}
