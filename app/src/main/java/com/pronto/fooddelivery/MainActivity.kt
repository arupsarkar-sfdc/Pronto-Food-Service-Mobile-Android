package com.pronto.fooddelivery

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.pronto.fooddelivery.ui.screens.home.HomeScreen
import com.pronto.fooddelivery.ui.theme.ProntoFoodDeliveryAppTheme
import com.salesforce.marketingcloud.cdp.CdpSdk
import com.salesforce.marketingcloud.cdp.consent.Consent
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    private val TAG = "ProntoMain"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate called")
        
        setContent {
            ProntoFoodDeliveryAppTheme {
                var showConsentDialog by remember { mutableStateOf(false) }
                
                val permissionLauncher = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestMultiplePermissions()
                ) { permissions ->
                    val allGranted = permissions.entries.all { it.value }
                    Log.d(TAG, "Permissions callback: allGranted=$allGranted")
                    // Show consent dialog regardless of permission result for now
                    showConsentDialog = true 
                }

                LaunchedEffect(Unit) {
                    Log.d(TAG, "Launching permissions request")
                    permissionLauncher.launch(
                        arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        )
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                    
                    if (showConsentDialog) {
                        Log.d(TAG, "Displaying ConsentDialog")
                        ConsentDialog(
                            onConfirm = {
                                Log.d(TAG, "User clicked Allow")
                                updateConsent(Consent.OPT_IN)
                                showConsentDialog = false
                            },
                            onDismiss = {
                                Log.d(TAG, "User clicked Decline")
                                updateConsent(Consent.OPT_OUT)
                                showConsentDialog = false
                            }
                        )
                    }
                }
            }
        }
    }

    private fun updateConsent(status: Consent) {
        CdpSdk.requestSdk { sdk ->
            sdk.consent = status
            Log.d(TAG, "SDK Consent updated to: $status")
            Timber.tag("ProntoConsent").d("User consent updated to: $status")
        }
    }
}

@Composable
fun ConsentDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Data Privacy") },
        text = { Text("Do you allow Pronto to collect behavioral data to improve your personalized experience?") },
        confirmButton = {
            Button(onClick = onConfirm) { Text("Allow") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Decline") }
        }
    )
}
