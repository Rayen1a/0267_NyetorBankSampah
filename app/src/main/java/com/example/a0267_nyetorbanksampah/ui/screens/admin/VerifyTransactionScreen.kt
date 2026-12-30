package com.example.a0267_nyetorbanksampah.ui.screens.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.ui.viewmodel.DepositViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.RedemptionViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyTransactionScreen(
    depositViewModel: DepositViewModel,
    redemptionViewModel: RedemptionViewModel,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val depositsState by depositViewModel.depositsState.collectAsState()
    val redemptionsState by redemptionViewModel.redemptionsState.collectAsState()
    val depositMsg by depositViewModel.actionMessage.collectAsState()
    val redemptionMsg by redemptionViewModel.actionMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    val beratAktualMap = remember { mutableStateMapOf<Int, String>() }
    val alasanTolakMap = remember { mutableStateMapOf<Int, String>() }

    LaunchedEffect(Unit) {
        depositViewModel.loadDeposits()
        redemptionViewModel.loadRedemptions()
    }

    LaunchedEffect(depositMsg) {
        depositMsg?.let {
            snackbarHostState.showSnackbar(it)
            depositViewModel.clearMessage()
        }
    }

    LaunchedEffect(redemptionMsg) {
        redemptionMsg?.let {
            snackbarHostState.showSnackbar(it)
            redemptionViewModel.clearMessage()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Verifikasi Transaksi") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Setoran") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Tukar Poin") }
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (selectedTab == 0) {
                    val deposits = (depositsState as? Resource.Success)?.data ?: emptyList()
                    items(deposits) { item ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = item.user?.nama ?: "Nasabah #${item.userId ?: "-"}",
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = item.status.uppercase(),
                                        color = MaterialTheme.colorScheme.primary,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text("Kategori: ${item.category?.nama ?: "-"} • Estimasi: ${item.estimasiBeratKg} kg")

                                if (item.status.equals("pending", ignoreCase = true)) {
                                    val beratInput = beratAktualMap[item.id] ?: item.estimasiBeratKg.toString()
                                    OutlinedTextField(
                                        value = beratInput,
                                        onValueChange = { beratAktualMap[item.id] = it },
                                        label = { Text("Berat Aktual (kg)") },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                        singleLine = true,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = {
                                                val actual = beratInput.toDoubleOrNull()
                                                if (actual != null && actual > 0) {
                                                    depositViewModel.approveDeposit(item.id, actual)
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Setujui")
                                        }
                                        OutlinedButton(
                                            onClick = { depositViewModel.rejectDeposit(item.id) },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Tolak")
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val redemptions = (redemptionsState as? Resource.Success)?.data ?: emptyList()
                    items(redemptions) { item ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = item.user?.nama ?: "Nasabah #${item.userId ?: "-"}",
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = item.status.uppercase(),
                                        color = MaterialTheme.colorScheme.primary,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text("Hadiah: ${item.reward?.nama ?: "-"} (${item.jumlah}x • ${item.totalPoin} poin)")

                                if (item.status.equals("pending", ignoreCase = true)) {
                                    val alasan = alasanTolakMap[item.id] ?: ""
                                    OutlinedTextField(
                                        value = alasan,
                                        onValueChange = { alasanTolakMap[item.id] = it },
                                        label = { Text("Alasan penolakan (jika ditolak)") },
                                        singleLine = true,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = { redemptionViewModel.approveRedemption(item.id) },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Setujui")
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                redemptionViewModel.rejectRedemption(
                                                    item.id,
                                                    alasan.ifBlank { "Stok atau poin tidak memenuhi syarat" }
                                                )
                                            },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Tolak")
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
}