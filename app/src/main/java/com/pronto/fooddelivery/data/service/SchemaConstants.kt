package com.pronto.fooddelivery.data.service

object SchemaConstants {
    // Record Types (Developer Names)
    const val RECORD_APP_EVENTS = "appEvents"
    const val RECORD_ADD_TO_FAVORITE = "addToFavorite"
    const val RECORD_CART = "cart"
    const val RECORD_CART_ITEM = "cartItem"
    const val RECORD_CATALOG = "catalog"
    const val RECORD_IDENTITY = "identity"
    const val RECORD_ORDER = "order"
    const val RECORD_PARTY_IDENTIFICATION = "partyIdentification"

    // Mandatory Fields Across Schema
    const val FIELD_DEVICE_ID = "deviceId"
    const val FIELD_SESSION_ID = "sessionId"
    const val FIELD_EVENT_ID = "eventId"
    const val FIELD_EVENT_TYPE = "eventType"
    const val FIELD_DATE_TIME = "dateTime"
    const val FIELD_CATEGORY = "category"

    // App Events Specific
    const val FIELD_BEHAVIOR_TYPE = "behaviorType"
    const val FIELD_SCREEN_NAME = "screenName"
    const val FIELD_APP_NAME = "appName"
    const val FIELD_APP_VERSION = "appVersion"

    // Identity Specific
    const val FIELD_IS_ANONYMOUS = "isAnonymous"
    const val FIELD_USER_ID = "userId"
}
