package org.covluca.gamebucket.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.covluca.gamebucket.presentation.BillingViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    billingViewModel: BillingViewModel = koinViewModel(),
    onBackClick: () -> Unit
) {
    val isPremium by billingViewModel.isPremium.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Monetization", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            
            if (isPremium) {
                Text("You are a Pro user! Thanks for your support.")
            } else {
                Text("Upgrade to Pro to remove ads and unlock custom themes.")
                Button(onClick = { billingViewModel.purchasePremium() }) {
                    Text("Go Pro")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Themes", style = MaterialTheme.typography.titleLarge)
            Text("Custom themes are coming soon for Pro users.")
        }
    }
}
