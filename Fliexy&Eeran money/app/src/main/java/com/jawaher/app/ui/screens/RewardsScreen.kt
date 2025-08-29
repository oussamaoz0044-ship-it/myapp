package com.jawaher.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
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
import com.jawaher.app.data.RewardsRepository
import com.jawaher.app.data.models.Reward
import com.jawaher.app.viewmodel.RewardsViewModel
import com.jawaher.app.viewmodel.RewardsViewModelFactory

@Composable
fun RewardsScreen() {
    val factory = RewardsViewModelFactory(RewardsRepository())
    val viewModel: RewardsViewModel = viewModel(factory = factory)
    val rewards by viewModel.rewards.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(rewards) { reward ->
            RewardCard(reward = reward, onRedeemClick = {})
        }
    }
}

@Composable
fun RewardCard(reward: Reward, onRedeemClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = reward.name, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = reward.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = "${reward.cost} جواهر", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                Button(onClick = onRedeemClick) {
                    Text(text = "استبدل")
                }
            }
        }
    }
}
