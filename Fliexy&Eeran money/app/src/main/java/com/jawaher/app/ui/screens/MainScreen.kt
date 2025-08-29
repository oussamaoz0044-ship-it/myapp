package com.jawaher.app.ui.screens

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback
import com.jawaher.app.data.PointsRepository
import com.jawaher.app.data.UserRepository
import com.jawaher.app.viewmodel.MainViewModel
import com.jawaher.app.viewmodel.MainViewModelFactory

@Composable
fun MainScreen(navController: NavController, viewModel: MainViewModel) {
    val context = LocalContext.current
    val balance by viewModel.balance.collectAsState()

    var rewardedInterstitialAd by remember { mutableStateOf<RewardedInterstitialAd?>(null) }

    fun loadAd() {
        val adRequest = AdRequest.Builder().build()
        RewardedInterstitialAd.load(context, "ca-app-pub-3841889084478337/1597227433", adRequest,
            object : RewardedInterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedInterstitialAd) {
                    rewardedInterstitialAd = ad
                }

                override fun onAdFailedToLoad(adError: LoadAdError) {
                    rewardedInterstitialAd = null
                }
            })
    }

    fun showAd() {
        rewardedInterstitialAd?.show(context as Activity) {
            viewModel.onAdWatched()
            loadAd() // Preload the next ad
        }
    }

    LaunchedEffect(Unit) {
        loadAd()
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "رصيد الجواهر", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "$balance", fontSize = 48.sp, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { showAd() }) {
                Text(text = "🎬 شاهد إعلان واربح جواهر")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("rewards") }) {
                Text(text = "🎁 المكافآت")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("redemptions") }) {
                Text(text = "💳 طلباتي")
            }
        }
    }
}
