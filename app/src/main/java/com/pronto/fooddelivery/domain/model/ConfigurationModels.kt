package com.pronto.fooddelivery.domain.model

import java.util.Date

/**
 * Data Cloud Configuration mirroring the iOS implementation.
 */
data class DataCloudConfiguration(
    val appId: String,
    val endpoint: String,
    val trackScreens: Boolean = true,
    val trackLifecycle: Boolean = true,
    val sessionTimeoutInSeconds: Int = 1800,
    val enableLogging: Boolean = false,
    val enablePersonalization: Boolean = true,
    val personalizationDataspace: String = "default"
) {
    companion object {
        fun development(appId: String, endpoint: String) = DataCloudConfiguration(
            appId = appId,
            endpoint = endpoint,
            enableLogging = true
        )

        fun production(appId: String, endpoint: String) = DataCloudConfiguration(
            appId = appId,
            endpoint = endpoint,
            enableLogging = false
        )
    }
}

/**
 * Consent Status mirroring iOS enum.
 */
enum class ConsentStatus(val value: String) {
    OPT_IN("OptIn"),
    OPT_OUT("OptOut"),
    NOT_SET("NotSet")
}

/**
 * Profile State mirroring iOS enum.
 */
enum class ProfileState {
    ANONYMOUS,
    KNOWN
}
