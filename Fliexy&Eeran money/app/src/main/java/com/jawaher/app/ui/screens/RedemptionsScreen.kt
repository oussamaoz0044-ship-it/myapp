package com.jawaher.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jawaher.app.data.RedemptionRepository
import com.jawaher.app.data.models.Redemption
import com.jawaher.app.viewmodel.RedemptionsViewModel
import com.jawaher.app.viewmodel.RedemptionsViewModelFactory

@Composable
fun RedemptionsScreen(userId: String) {
    val factory = RedemptionsViewModelFactory(RedemptionRepository(), userId)
    val viewModel: RedemptionsViewModel = viewModel(factory = factory)
    val redemptions by viewModel.redemptions.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(redemptions) { redemption ->
            RedemptionCard(redemption = redemption)
        }
    }
}

@Composable
fun RedemptionCard(redemption: Redemption) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Request ID: ${redemption.id}", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Status: ${redemption.status}", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Date: ${redemption.created_at}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
