package com.pronto.fooddelivery.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.pronto.fooddelivery.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val context: Context
) : SettingsRepository {

    private val appIdKey = stringPreferencesKey("app_id")
    private val endpointKey = stringPreferencesKey("endpoint")

    override fun getAppId(): Flow<String?> = context.dataStore.data.map { it[appIdKey] }

    override fun getEndpoint(): Flow<String?> = context.dataStore.data.map { it[endpointKey] }

    override suspend fun saveConfiguration(appId: String, endpoint: String) {
        context.dataStore.edit { settings ->
            settings[appIdKey] = appId
            settings[endpointKey] = endpoint
        }
    }
}
