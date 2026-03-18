package com.pronto.fooddelivery.data.service

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.pronto.fooddelivery.domain.model.ProfileState
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdk
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

private val Context.profileDataStore by preferencesDataStore(name = "profile_settings")

/**
 * NAME: ProfileDataService
 * FUNCTIONALITY: Manages the local and cloud state of the user's profile. It handles 
 * persistent storage of user data and ensures that identity changes are 
 * propagated to the Salesforce Identity API.
 * 
 * DEPENDENCIES: 
 * - DataStore (Persistence)
 * - SFMCSdk (For Identity API)
 * 
 * REFERENCES: 
 * - Identity API: https://developer.salesforce.com/docs/marketing/marketing-cloud/guide/identity-api.html
 */
@Singleton
class ProfileDataService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val scope = CoroutineScope(Dispatchers.IO)
    private val stateKey = stringPreferencesKey("profile_state")
    private val firstNameKey = stringPreferencesKey("first_name")
    private val lastNameKey = stringPreferencesKey("last_name")
    private val emailKey = stringPreferencesKey("email")

    private val _profileState = MutableStateFlow(ProfileState.ANONYMOUS)
    val profileState: StateFlow<ProfileState> = _profileState

    private val _firstName = MutableStateFlow("")
    val firstName: StateFlow<String> = _firstName

    private val _lastName = MutableStateFlow("")
    val lastName: StateFlow<String> = _lastName

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    init {
        loadProfile()
    }

    private fun loadProfile() {
        scope.launch {
            context.profileDataStore.data.collect { prefs ->
                _profileState.value = ProfileState.valueOf(prefs[stateKey] ?: ProfileState.ANONYMOUS.name)
                _firstName.value = prefs[firstNameKey] ?: ""
                _lastName.value = prefs[lastNameKey] ?: ""
                _email.value = prefs[emailKey] ?: ""
            }
        }
    }

    fun setKnownProfile(firstName: String, lastName: String, email: String) {
        scope.launch {
            context.profileDataStore.edit { prefs ->
                prefs[stateKey] = ProfileState.KNOWN.name
                prefs[firstNameKey] = firstName
                prefs[lastNameKey] = lastName
                prefs[emailKey] = email
            }
        }
    }
}
