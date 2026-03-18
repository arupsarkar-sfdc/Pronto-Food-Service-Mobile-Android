package com.pronto.fooddelivery.data.service

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.pronto.fooddelivery.domain.model.ConsentStatus
import com.salesforce.marketingcloud.cdp.CdpSdk
import com.salesforce.marketingcloud.cdp.consent.Consent
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

private val Context.consentDataStore by preferencesDataStore(name = "consent_settings")

/**
 * NAME: ConsentService
 * FUNCTIONALITY: Manages user consent for data collection. It persists the consent state 
 * locally via DataStore and synchronizes it with the CdpSdk to control event transmission.
 * 
 * DEPENDENCIES: 
 * - DataStore (Persistence)
 * - CdpSdk (For enforcing privacy settings)
 * 
 * REFERENCES: 
 * - Consent Management: https://developer.salesforce.com/docs/data/data-cloud-engagement-mobile-sdk/guide/c360a-api-engagement-mobile-sdk-consent.html
 */
@Singleton
class ConsentService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val consentKey = stringPreferencesKey("user_consent_status")
    private val scope = CoroutineScope(Dispatchers.IO)

    private val _consentStatus = MutableStateFlow(ConsentStatus.NOT_SET)
    val consentStatus: StateFlow<ConsentStatus> = _consentStatus

    init {
        loadSavedConsent()
    }

    private fun loadSavedConsent() {
        scope.launch {
            context.consentDataStore.data.map { preferences ->
                val status = preferences[consentKey] ?: ConsentStatus.NOT_SET.name
                ConsentStatus.valueOf(status)
            }.collect { status ->
                _consentStatus.value = status
                applyToSdk(status)
            }
        }
    }

    fun updateConsent(status: ConsentStatus) {
        scope.launch {
            context.consentDataStore.edit { it[consentKey] = status.name }
            _consentStatus.value = status
            applyToSdk(status)
        }
    }

    private fun applyToSdk(status: ConsentStatus) {
        CdpSdk.requestSdk { sdk ->
            sdk.consent = when (status) {
                ConsentStatus.OPT_IN -> Consent.OPT_IN
                ConsentStatus.OPT_OUT -> Consent.OPT_OUT
                ConsentStatus.NOT_SET -> Consent.PENDING
            }
        }
    }
}
