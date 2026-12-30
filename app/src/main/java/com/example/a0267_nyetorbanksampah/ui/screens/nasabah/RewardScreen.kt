package com.example.a0267_nyetorbanksampah.ui.screens.nasabah

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.RedemptionViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardScreen(
    categoryRewardViewModel: CategoryRewardViewModel,
    redemptionViewModel: RedemptionViewModel,
    onBack: () -> Unit
) {
    val rewardsState by categoryRewardViewModel.rewardsState.collectAsState()
    val redemptionsState by redemptionViewModel.redemptionsState.collectAsState()
    val actionMessage by redemptionViewModel.actionMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        categoryRewardViewModel.loadRewards()
        redemptionViewModel.loadRedemptions()
    }

    LaunchedEffect(actionMessage) {
        actionMessage?.let {
            snackbarHostState.showSnackbar(it)
            redemptionViewModel.clearMessage()
            categoryRewardViewModel.loadRewards()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tukar Poin") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Katalog Hadiah",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            when (val state = rewardsState) {
                is Resource.Loading -> item { CircularProgressIndicator() }
                is Resource.Error -> item {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                }
                is Resource.Success -> {
                    if (state.data.isEmpty()) {
                        item { Text("Belum ada hadiah tersedia.") }
                    } else {
                        items(state.data) { reward ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(reward.nama, fontWeight = FontWeight.Bold)
                                        Text(
                                            "${reward.poinDibutuhkan} poin • Stok: ${reward.stok}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        if (!reward.deskripsi.isNullOrBlank()) {
                                            Text(
                                                reward.deskripsi,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Button(
                                        onClick = { redemptionViewModel.createRedemption(reward.id, 1) },
                                        enabled = reward.stok > 0
                                    ) {
                                        Text("Tukar")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Riwayat Penukaran Poin",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            when (val state = redemptionsState) {
                is Resource.Loading -> item { CircularProgressIndicator() }
                is Resource.Error -> item {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                }
                is Resource.Success -> {
                    if (state.data.isEmpty()) {
                        item { Text("Belum ada riwayat penukaran poin.") }
                    } else {
                        items(state.data) { item ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            item.reward?.nama ?: "Hadiah #${item.rewardId ?: "-"}",
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            item.status.uppercase(),
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Text("Jumlah: ${item.jumlah} • Total: ${item.totalPoin} poin")
                                    if (!item.alasanPenolakan.isNullOrBlank()) {
                                        Text(
                                            "Alasan penolakan: ${item.alasanPenolakan}",
                                            color = MaterialTheme.colorScheme.error,
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}