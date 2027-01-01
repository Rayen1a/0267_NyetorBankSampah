package com.example.a0267_nyetorbanksampah.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Recycling
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.ui.viewmodel.AuthViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.DepositViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.RedemptionViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

private val PrimaryGreen = Color(0xFF006B44)
private val SoftGreenCard = Color(0xFF147D56)
private val SoftGreenBg = Color(0xFFE6F4EE)
private val PendingOrange = Color(0xFFE67E00)
private val RewardBlue = Color(0xFF1565C0)

@Composable
fun HomeAdminScreen(
    authViewModel: AuthViewModel,
    categoryRewardViewModel: CategoryRewardViewModel,
    depositViewModel: DepositViewModel,
    redemptionViewModel: RedemptionViewModel,
    onNavigateToManage: () -> Unit,
    onNavigateToVerify: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    val adminName = authViewModel.getUserName() ?: "Admin Karang Taruna"
    val depositsState by depositViewModel.depositsState.collectAsState()
    val redemptionsState by redemptionViewModel.redemptionsState.collectAsState()
    val rewardsState by categoryRewardViewModel.rewardsState.collectAsState()

    LaunchedEffect(Unit) {
        depositViewModel.loadDeposits()
        redemptionViewModel.loadRedemptions()
        categoryRewardViewModel.loadRewards()
    }

    val deposits = (depositsState as? Resource.Success)?.data ?: emptyList()
    val redemptions = (redemptionsState as? Resource.Success)?.data ?: emptyList()
    val rewards = (rewardsState as? Resource.Success)?.data ?: emptyList()

    val totalBeratSelesai = deposits
        .filter { it.status.equals("Selesai", ignoreCase = true) }
        .sumOf { it.beratAktualKg ?: it.estimasiBeratKg }

    val setoranMenunggu = deposits.count { it.status.equals("Menunggu", ignoreCase = true) }
    val penukaranMenunggu = redemptions.count { it.status.equals("Menunggu", ignoreCase = true) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = "Beranda") },
                    label = { Text("Beranda") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToManage,
                    icon = { Icon(Icons.Default.Recycling, contentDescription = "Sampah") },
                    label = { Text("Sampah") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToVerify,
                    icon = { Icon(Icons.Default.Verified, contentDescription = "Verifikasi") },
                    label = { Text("Verifikasi") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToManage,
                    icon = { Icon(Icons.Default.CardGiftcard, contentDescription = "Reward") },
                    label = { Text("Reward") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profil") },
                    label = { Text("Profil") }
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F7F6))
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Hijau
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = PrimaryGreen,
                            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                        )
                        .padding(horizontal = 20.dp, vertical = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "PANEL PENGURUS KARANG TARUNA",
                        color = Color.White.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = adminName,
                        color = Color.White,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Perumahan Mutiara Jaya Regency",
                        color = Color.White.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SoftGreenCard)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "Total Sampah Terkumpul (Seluruh Perumahan)",
                                color = Color.White.copy(alpha = 0.85f),
                                style = MaterialTheme.typography.bodySmall
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${"%.1f".format(totalBeratSelesai)} Kg",
                                color = Color.White,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Antrean Verifikasi Tugas
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "ANTREAN VERIFIKASI TUGAS",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Card(
                            onClick = onNavigateToVerify,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Default.Verified, contentDescription = null, tint = PendingOrange)
                                Text(
                                    text = "$setoranMenunggu",
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = PendingOrange
                                )
                                Text("Setoran Menunggu", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                                Text("Koreksi berat & setujui", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            }
                        }

                        Card(
                            onClick = onNavigateToVerify,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = RewardBlue)
                                Text(
                                    text = "$penukaranMenunggu",
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = RewardBlue
                                )
                                Text("Penukaran Reward", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                                Text("Proses & kirim Telegram", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            }
                        }
                    }
                }
            }

            // Status Stok Katalog Reward
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Status Stok Katalog Reward", fontWeight = FontWeight.Bold)
                            Text(
                                text = "Kelola →",
                                color = PrimaryGreen,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { onNavigateToManage() }
                            )
                        }

                        if (rewards.isEmpty()) {
                            Text("Belum ada item reward.", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                        } else {
                            rewards.take(4).forEachIndexed { index, item ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(item.nama, style = MaterialTheme.typography.bodyMedium)
                                    Box(
                                        modifier = Modifier
                                            .background(SoftGreenBg, RoundedCornerShape(10.dp))
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            "Stok: ${item.stok}",
                                            color = PrimaryGreen,
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }
                                if (index < rewards.take(4).lastIndex) {
                                    HorizontalDivider(color = Color(0xFFEEEEEE))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}