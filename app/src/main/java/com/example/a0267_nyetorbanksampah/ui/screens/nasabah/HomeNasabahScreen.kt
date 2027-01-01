package com.example.a0267_nyetorbanksampah.ui.screens.nasabah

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
private val ActionGreen = Color(0xFF008F5D)
private val SoftGreenBg = Color(0xFFE6F4EE)
private val PendingOrange = Color(0xFFE67E00)
private val RewardBlue = Color(0xFF1565C0)

@Composable
fun HomeNasabahScreen(
    authViewModel: AuthViewModel,
    categoryRewardViewModel: CategoryRewardViewModel,
    depositViewModel: DepositViewModel,
    redemptionViewModel: RedemptionViewModel,
    onNavigateToDeposit: () -> Unit,
    onNavigateToReward: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    val profileState by authViewModel.profileState.collectAsState()
    val categoriesState by categoryRewardViewModel.categoriesState.collectAsState()
    val depositsState by depositViewModel.depositsState.collectAsState()
    val redemptionsState by redemptionViewModel.redemptionsState.collectAsState()

    LaunchedEffect(Unit) {
        authViewModel.loadProfile()
        categoryRewardViewModel.loadCategories()
        depositViewModel.loadDeposits()
        redemptionViewModel.loadRedemptions()
    }

    val userData = (profileState as? Resource.Success)?.data
    val displayName = userData?.nama ?: authViewModel.getUserName() ?: "Nasabah"
    val blokRumah = userData?.blokRumah ?: "Mutiara Jaya Regency"
    val totalPoin = userData?.totalPoin ?: 0
    val totalBerat = userData?.totalBeratKg ?: 0.0

    val categories = (categoriesState as? Resource.Success)?.data ?: emptyList()
    val deposits = (depositsState as? Resource.Success)?.data ?: emptyList()
    val redemptions = (redemptionsState as? Resource.Success)?.data ?: emptyList()

    val setoranMenunggu = deposits.count { it.status.equals("Menunggu", ignoreCase = true) }
    val penukaranCount = redemptions.size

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
                    onClick = onNavigateToDeposit,
                    icon = { Icon(Icons.Default.Recycling, contentDescription = "Setoran") },
                    label = { Text("Setoran") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToReward,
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
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Halo, Warga Mutiara Jaya Regency",
                        color = Color.White.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = displayName,
                        color = Color.White,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.18f), RoundedCornerShape(10.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = blokRumah,
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Card(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = SoftGreenCard)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text("Saldo Poin Aktif", color = Color.White.copy(alpha = 0.85f), style = MaterialTheme.typography.bodySmall)
                                Text("$totalPoin Pts", color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                        Card(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = SoftGreenCard)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text("Total Sampah Disetor", color = Color.White.copy(alpha = 0.85f), style = MaterialTheme.typography.bodySmall)
                                Text("${"%.1f".format(totalBerat)} Kg", color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Tombol Setor Cepat
            item {
                Button(
                    onClick = onNavigateToDeposit,
                    colors = ButtonDefaults.buttonColors(containerColor = ActionGreen),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(52.dp)
                ) {
                    Text("+ Request Setor Sampah Sekarang", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }

            // Ringkasan Setoran & Penukaran
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        onClick = onNavigateToDeposit,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("Setoran Menunggu", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                text = "$setoranMenunggu",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = PendingOrange
                            )
                            Text("Lihat riwayat →", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }
                    }

                    Card(
                        onClick = onNavigateToReward,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("Penukaran Reward", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                text = "$penukaranCount",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = RewardBlue
                            )
                            Text("Tukar poin →", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                        }
                    }
                }
            }

            // Nilai Tukar Sampah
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
                            Text(
                                "NILAI TUKAR SAMPAH",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.labelLarge
                            )
                            Text(
                                "Semua →",
                                color = PrimaryGreen,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { onNavigateToDeposit() }
                            )
                        }

                        if (categories.isEmpty()) {
                            Text("Belum ada kategori sampah.", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                        } else {
                            categories.take(4).forEachIndexed { index, cat ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(cat.nama, style = MaterialTheme.typography.bodyMedium)
                                    Box(
                                        modifier = Modifier
                                            .background(SoftGreenBg, RoundedCornerShape(10.dp))
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            "${cat.poinPerKg} Poin/Kg",
                                            color = PrimaryGreen,
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }
                                if (index < categories.take(4).lastIndex) {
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