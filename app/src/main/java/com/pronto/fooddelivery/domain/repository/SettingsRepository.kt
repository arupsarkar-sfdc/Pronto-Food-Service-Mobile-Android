package com.pronto.fooddelivery.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getAppId(): Flow<String?>
    fun getEndpoint(): Flow<String?>
    suspend fun saveConfiguration(appId: String, endpoint: String)
}
