package com.example.a0267_nyetorbanksampah.ui.screens.nasabah

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.data.model.TrashCategory
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.DepositViewModel
import com.example.a0267_nyetorbanksampah.util.CsvArchiveHelper
import com.example.a0267_nyetorbanksampah.util.Resource
import kotlinx.coroutines.launch

private val PrimaryGreen = Color(0xFF007A4D)
private val SoftGreenBg = Color(0xFFE6F4EE)
private val SoftGreenBorder = Color(0xFF9ED5BE)
private val PendingBg = Color(0xFFFFF4D6)
private val PendingText = Color(0xFF9C6500)
private val CancelBg = Color(0xFFFDECEC)
private val CancelText = Color(0xFFD32F2F)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepositScreen(
    categoryRewardViewModel: CategoryRewardViewModel,
    depositViewModel: DepositViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val categoriesState by categoryRewardViewModel.categoriesState.collectAsState()
    val depositsState by depositViewModel.depositsState.collectAsState()
    val actionMessage by depositViewModel.actionMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    var expanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<TrashCategory?>(null) }
    var estimasiBerat by remember { mutableStateOf("") }
    var catatan by remember { mutableStateOf("") }

    var searchQuery by remember { mutableStateOf("") }
    var csvDialogLines by remember { mutableStateOf<List<String>?>(null) }

    LaunchedEffect(Unit) {
        categoryRewardViewModel.loadCategories()
        depositViewModel.loadDeposits()
    }

    LaunchedEffect(actionMessage) {
        actionMessage?.let {
            snackbarHostState.showSnackbar(it)
            depositViewModel.clearMessage()
        }
    }

    val categories = (categoriesState as? Resource.Success)?.data ?: emptyList()

    csvDialogLines?.let { lines ->
        AlertDialog(
            onDismissRequest = { csvDialogLines = null },
            title = { Text("Arsip Lokal CSV (${lines.size - 1} data)", fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .horizontalScroll(rememberScrollState())
                ) {
                    lines.forEachIndexed { index, line ->
                        Text(
                            text = line,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Normal,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { csvDialogLines = null }) {
                    Text("Tutup", color = PrimaryGreen)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Riwayat & Setor Sampah", fontWeight = FontWeight.Bold) },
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
            // Form Setor
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Ajukan Setoran Baru",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = selectedCategory?.let { "${it.nama} (${it.poinPerKg} poin/kg)" } ?: "",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Pilih Kategori Sampah") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                categories.forEach { category ->
                                    DropdownMenuItem(
                                        text = { Text("${category.nama} (${category.poinPerKg} poin/kg)") },
                                        onClick = {
                                            selectedCategory = category
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = estimasiBerat,
                            onValueChange = { estimasiBerat = it },
                            label = { Text("Estimasi Berat (kg)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = catatan,
                            onValueChange = { catatan = it },
                            label = { Text("Catatan (opsional)") },
                            maxLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Button(
                            onClick = {
                                val catId = selectedCategory?.id
                                val weight = estimasiBerat.toDoubleOrNull()
                                if (catId != null && weight != null && weight > 0) {
                                    depositViewModel.createDeposit(catId, weight, catatan)
                                    estimasiBerat = ""
                                    catatan = ""
                                }
                            },
                            enabled = selectedCategory != null && (estimasiBerat.toDoubleOrNull() ?: 0.0) > 0,
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("+ Kirim Pengajuan Setoran")
                        }
                    }
                }
            }

// Kartu Arsip Laporan Lokal (.CSV) — rapi, tombol di bawah teks
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = SoftGreenBg),
                    border = BorderStroke(1.dp, SoftGreenBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column {
                            Text(
                                "Arsip Laporan Lokal (.CSV)",
                                color = PrimaryGreen,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                "Simpan riwayat setoran ke penyimpanan internal",
                                color = PrimaryGreen,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    val list = (depositsState as? Resource.Success)?.data ?: emptyList()
                                    if (list.isEmpty()) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar("Belum ada data setoran untuk diekspor.")
                                        }
                                    } else {
                                        CsvArchiveHelper.exportDepositsToCsv(context, list)
                                            .onSuccess {
                                                scope.launch {
                                                    snackbarHostState.showSnackbar("Arsip berhasil disimpan: ${it.name}")
                                                }
                                            }
                                            .onFailure {
                                                scope.launch {
                                                    snackbarHostState.showSnackbar("Gagal ekspor: ${it.message}")
                                                }
                                            }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Ekspor CSV")
                            }
                            OutlinedButton(
                                onClick = {
                                    CsvArchiveHelper.readCsvArchive(context)
                                        .onSuccess { lines -> csvDialogLines = lines }
                                        .onFailure {
                                            scope.launch {
                                                snackbarHostState.showSnackbar(it.message ?: "Gagal membaca CSV.")
                                            }
                                        }
                                },
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, PrimaryGreen),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Baca CSV", color = PrimaryGreen)
                            }
                        }
                    }
                }
            }

// Search bar Riwayat Setoran — 1 baris rapi
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Cari kategori atau status...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Riwayat Setoran",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            when (val state = depositsState) {
                is Resource.Loading -> item { CircularProgressIndicator(color = PrimaryGreen) }
                is Resource.Error -> item {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                }
                is Resource.Success -> {
                    val filteredList = state.data.filter { item ->
                        val kategori = item.category?.nama ?: ""
                        kategori.contains(searchQuery, ignoreCase = true) ||
                                item.status.contains(searchQuery, ignoreCase = true)
                    }

                    if (filteredList.isEmpty()) {
                        item {
                            Text(
                                "Belum ada riwayat setoran.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(filteredList, key = { it.id }) { item ->
                            val (badgeBg, badgeText) = when {
                                item.status.equals("Selesai", ignoreCase = true) -> SoftGreenBg to PrimaryGreen
                                item.status.equals("Dibatalkan", ignoreCase = true) -> CancelBg to CancelText
                                else -> PendingBg to PendingText
                            }

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = item.category?.nama ?: "Kategori #${item.categoryId ?: "-"}",
                                            fontWeight = FontWeight.Bold
                                        )
                                        Box(
                                            modifier = Modifier
                                                .background(badgeBg, RoundedCornerShape(12.dp))
                                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = item.status,
                                                color = badgeText,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Text(
                                        "Berat (Est / Aktual): ${item.estimasiBeratKg} kg / ${item.beratAktualKg?.let { "$it kg" } ?: "-"}",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    Text(
                                        "Poin Didapat: ${item.totalPoin ?: 0} Poin",
                                        color = PrimaryGreen,
                                        fontWeight = FontWeight.SemiBold,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    if (!item.catatan.isNullOrBlank()) {
                                        Text(
                                            "Catatan: ${item.catatan}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.Gray
                                        )
                                    }
                                    if (item.status.equals("Menunggu", ignoreCase = true)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.End
                                        ) {
                                            Button(
                                                onClick = { depositViewModel.cancelDeposit(item.id) },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = CancelBg,
                                                    contentColor = CancelText
                                                ),
                                                shape = RoundedCornerShape(10.dp)
                                            ) {
                                                Text("Batalkan Pengajuan")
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
}