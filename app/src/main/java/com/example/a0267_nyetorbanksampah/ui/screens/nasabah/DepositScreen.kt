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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.data.model.TrashCategory
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.DepositViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepositScreen(
    categoryRewardViewModel: CategoryRewardViewModel,
    depositViewModel: DepositViewModel,
    onBack: () -> Unit
) {
    val categoriesState by categoryRewardViewModel.categoriesState.collectAsState()
    val depositsState by depositViewModel.depositsState.collectAsState()
    val actionMessage by depositViewModel.actionMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    var expanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<TrashCategory?>(null) }
    var estimasiBerat by remember { mutableStateOf("") }
    var catatan by remember { mutableStateOf("") }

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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Setor Sampah") },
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
                Card(modifier = Modifier.fillMaxWidth()) {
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
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Kirim Pengajuan Setoran")
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Riwayat Setoran",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            when (val state = depositsState) {
                is Resource.Loading -> item {
                    CircularProgressIndicator()
                }
                is Resource.Error -> item {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                }
                is Resource.Success -> {
                    if (state.data.isEmpty()) {
                        item {
                            Text(
                                "Belum ada riwayat setoran.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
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
                                            text = item.category?.nama ?: "Kategori #${item.categoryId ?: "-"}",
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = item.status.uppercase(),
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Text("Estimasi: ${item.estimasiBeratKg} kg")
                                    item.beratAktualKg?.let { Text("Berat Aktual: $it kg") }
                                    item.totalPoin?.let { Text("Poin Didapat: $it") }
                                    if (!item.catatan.isNullOrBlank()) {
                                        Text(
                                            "Catatan: ${item.catatan}",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                    if (item.status.equals("pending", ignoreCase = true)) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        OutlinedButton(
                                            onClick = { depositViewModel.cancelDeposit(item.id) }
                                        ) {
                                            Text("Batalkan")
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