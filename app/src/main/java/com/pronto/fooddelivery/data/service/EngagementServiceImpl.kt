package com.pronto.fooddelivery.data.service

import android.content.Context
import com.pronto.fooddelivery.domain.service.EngagementService
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdk
import com.salesforce.marketingcloud.sfmcsdk.components.events.EventManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

/**
 * NAME: EngagementServiceImpl
 * FUNCTIONALITY: Implements behavioral and identity tracking. It transforms high-level 
 * app interactions (like restaurant clicks) into schema-compliant Salesforce JSON payloads.
 * It also broadcasts these payloads to the UI for educational visualization.
 * 
 * DEPENDENCIES: 
 * - SFMCSdk (For transport and identity)
 * - EventManager (For structured and custom events)
 * 
 * REFERENCES: 
 * - Capturing Engagement Data: https://developer.salesforce.com/docs/data/data-cloud-engagement-mobile-sdk/guide/c360a-api-engagement-mobile-sdk-capturing-engagement-data.html
 * - Catalog Event Schema: https://developer.salesforce.com/docs/data/data-cloud-engagement-mobile-sdk/guide/c360a-api-engagement-mobile-sdk-catalog-event.html
 */
@Singleton
class EngagementServiceImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : EngagementService {

    private val scope = CoroutineScope(Dispatchers.IO)
    private val _latestPayload = MutableSharedFlow<String>()
    override val latestPayload: SharedFlow<String> = _latestPayload

    /**
     * Public method to allow external services to push debug payloads to the UI.
     */
    override fun logPayload(json: String) {
        broadcastPayload(json)
    }

    /**
     * Maps to the 'appEvents' record type in the Pronto Schema.
     */
    override fun trackScreenView(screenName: String, attributes: Map<String, Any>) {
        val schemaAttributes = attributes.toMutableMap()
        schemaAttributes["screenName"] = screenName
        schemaAttributes["behaviorType"] = "ScreenView"
        schemaAttributes["category"] = "Engagement"
        sendSchemaEvent("appEvents", schemaAttributes)
    }

    /**
     * Maps to general engagement actions.
     */
    override fun trackAction(actionName: String, attributes: Map<String, Any>) {
        val schemaAttributes = attributes.toMutableMap()
        schemaAttributes["category"] = "Engagement"
        sendSchemaEvent(actionName, schemaAttributes)
    }

    /**
     * Maps to the Identity API. Automatically triggers 'identity' and 'partyIdentification' 
     * record types in Data Cloud.
     * REFERENCES: Identity API: https://developer.salesforce.com/docs/marketing/marketing-cloud/guide/identity-api.html
     */
    override fun trackIdentity(firstName: String, lastName: String, email: String) {
        SFMCSdk.requestSdk { sdk ->
            // Core Identity API call to set Profile ID
            sdk.identity.setProfileId(email)
            
            // Map profile attributes to the schema
            val profileAttributes = mapOf(
                "firstName" to firstName,
                "lastName" to lastName,
                "email" to email,
                "isAnonymous" to "0"
            )
            sdk.identity.setProfileAttributes(profileAttributes)
            
            // Build debug JSON for the UI block
            val state = sdk.getSdkState()
            val cdp = state.optJSONObject("CDP")
            val deviceId = cdp?.optJSONObject("consentManager")?.optString("deviceId", "unknown") ?: "unknown"
            val sessionId = cdp?.optJSONObject("sessionManager")?.optString("sessionId", "unknown") ?: "unknown"
            
            val debugPayload = JSONObject().apply {
                put("recordType", "identity")
                put("userId", email)
                put("deviceId", deviceId)
                put("sessionId", sessionId)
                put("dateTime", getIsoTimestamp())
                put("attributes", JSONObject(profileAttributes))
            }
            broadcastPayload("--- IDENTITY UPDATED ---\n" + debugPayload.toString(2))
        }
    }

    /**
     * Maps to the 'catalog' record type in the Pronto Schema.
     */
    override fun trackCatalogView(id: String, type: String) {
        val attributes = mapOf(
            "id" to id,
            "type" to type,
            "interactionName" to type,
            "category" to "Engagement"
        )
        sendSchemaEvent("catalog", attributes)
    }

    /**
     * Private helper to build and broadcast the schema-compliant payload before tracking.
     */
    private fun sendSchemaEvent(recordType: String, attributes: Map<String, Any>) {
        SFMCSdk.requestSdk { sdk ->
            val state = sdk.getSdkState()
            val cdp = state.optJSONObject("CDP")
            val deviceId = cdp?.optJSONObject("consentManager")?.optString("deviceId", "unknown") ?: "unknown"
            val sessionId = cdp?.optJSONObject("sessionManager")?.optString("sessionId", "unknown") ?: "unknown"
            
            val eventId = UUID.randomUUID().toString()
            val timestamp = getIsoTimestamp()

            val payload = JSONObject().apply {
                put("deviceId", deviceId)
                put("sessionId", sessionId)
                put("eventId", eventId)
                put("dateTime", timestamp)
                put("eventType", recordType)
                attributes.forEach { (k, v) -> put(k, v) }
            }

            broadcastPayload("--- EVENT: $recordType ---\n" + payload.toString(2))

            // Use EventManager to track the structured event
            val event = EventManager.customEvent(recordType, attributes)
            SFMCSdk.track(event)
        }
    }

    private fun getIsoTimestamp(): String {
        return SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.format(Date())
    }

    private fun broadcastPayload(json: String) {
        scope.launch {
            _latestPayload.emit(json)
        }
    }
}
