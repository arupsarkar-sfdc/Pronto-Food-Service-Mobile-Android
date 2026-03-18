package com.pronto.fooddelivery.ui.screens.home

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pronto.fooddelivery.domain.model.Restaurant

/**
 * NAME: HomeScreen
 * FUNCTIONALITY: The primary UI component of the app. It displays a list of restaurants 
 * and a real-time 'LIVE SALESFORCE LOGS' inspector card at the bottom. It facilitates 
 * engagement tracking via user interaction.
 * 
 * DEPENDENCIES: 
 * - HomeViewModel (State and logic)
 * - Material 3 (UI components)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val restaurants by viewModel.restaurants.collectAsState()
    val fullLog by viewModel.fullLog.collectAsState()
    var showProfileDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    
    // Automatically scroll the log card to the bottom when a new JSON entry arrives
    LaunchedEffect(fullLog) {
        scrollState.animateScrollTo(scrollState.maxValue)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pronto Food Delivery", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { showProfileDialog = true }) {
                        Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Profile", modifier = Modifier.size(32.dp))
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Restaurant List weighted to take available space
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(restaurants) { restaurant ->
                    RestaurantItem(
                        restaurant = restaurant,
                        onClick = { 
                            Toast.makeText(context, "Clicked: ${restaurant.category}", Toast.LENGTH_SHORT).show()
                            viewModel.trackRestaurantClick(restaurant) 
                        }
                    )
                }
            }

            // LIVE JSON LOG BUFFER (For Educational Visualization)
            Card(
                modifier = Modifier.fillMaxWidth().height(250.dp).padding(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("LIVE SALESFORCE LOGS", color = Color(0xFF00A1E0), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(modifier = Modifier.fillMaxSize().verticalScroll(scrollState)) {
                        Text(text = fullLog, color = Color(0xFFD4D4D4), fontFamily = FontFamily.Monospace, fontSize = 10.sp)
                    }
                }
            }

            // Build version tag for verification
            Box(modifier = Modifier.fillMaxWidth().padding(4.dp), contentAlignment = Alignment.Center) {
                Text(text = "Build Version: 1.1.1", color = Color.Gray, fontSize = 10.sp)
            }
        }

        if (showProfileDialog) {
            ProfileDialog(
                onDismiss = { showProfileDialog = false },
                onSubmit = { fName, lName, email ->
                    viewModel.updateIdentity(fName, lName, email)
                    showProfileDialog = false
                }
            )
        }
    }
}

/**
 * UI Component for a single restaurant tile.
 */
@Composable
fun RestaurantItem(restaurant: Restaurant, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = restaurant.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "⭐ ${restaurant.rating} • ${restaurant.category}", fontSize = 14.sp)
        }
    }
}

/**
 * Modal dialog for triggering the Salesforce Identity API.
 */
@Composable
fun ProfileDialog(onDismiss: () -> Unit, onSubmit: (String, String, String) -> Unit) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Update Identity Profile") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = firstName, onValueChange = { firstName = it }, label = { Text("First Name") })
                OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Last Name") })
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
            }
        },
        confirmButton = { Button(onClick = { onSubmit(firstName, lastName, email) }) { Text("Submit") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
