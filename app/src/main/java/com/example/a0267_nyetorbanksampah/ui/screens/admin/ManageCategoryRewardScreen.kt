package com.example.a0267_nyetorbanksampah.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.data.model.RewardItem
import com.example.a0267_nyetorbanksampah.data.model.TrashCategory
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

private val PrimaryGreen = Color(0xFF007A4D)
private val SoftGreenBg = Color(0xFFE6F4EE)
private val SoftRedBg = Color(0xFFFDECEC)
private val ErrorRed = Color(0xFFD32F2F)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageCategoryRewardScreen(
    categoryRewardViewModel: CategoryRewardViewModel,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val categoriesState by categoryRewardViewModel.categoriesState.collectAsState()
    val rewardsState by categoryRewardViewModel.rewardsState.collectAsState()
    val actionMessage by categoryRewardViewModel.actionMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Search
    var categoryQuery by remember { mutableStateOf("") }
    var rewardQuery by remember { mutableStateOf("") }

    // Form Tambah Kategori
    var catName by remember { mutableStateOf("") }
    var catPoin by remember { mutableStateOf("") }

    // Form Tambah Hadiah
    var rewName by remember { mutableStateOf("") }
    var rewPoin by remember { mutableStateOf("") }
    var rewStok by remember { mutableStateOf("") }

    // Dialog Edit
    var editingCategory by remember { mutableStateOf<TrashCategory?>(null) }
    var editCatName by remember { mutableStateOf("") }
    var editCatPoin by remember { mutableStateOf("") }

    var editingReward by remember { mutableStateOf<RewardItem?>(null) }
    var editRewName by remember { mutableStateOf("") }
    var editRewPoin by remember { mutableStateOf("") }
    var editRewStok by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        categoryRewardViewModel.loadCategories()
        categoryRewardViewModel.loadRewards()
    }

    LaunchedEffect(actionMessage) {
        actionMessage?.let {
            snackbarHostState.showSnackbar(it)
            categoryRewardViewModel.clearMessage()
        }
    }

    // Dialog Edit Kategori
    editingCategory?.let { cat ->
        AlertDialog(
            onDismissRequest = { editingCategory = null },
            title = { Text("Edit Kategori Sampah", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = editCatName,
                        onValueChange = { editCatName = it },
                        label = { Text("Nama Kategori") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = editCatPoin,
                        onValueChange = { editCatPoin = it },
                        label = { Text("Poin per kg") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val poin = editCatPoin.toIntOrNull()
                        if (editCatName.isNotBlank() && poin != null && poin > 0) {
                            categoryRewardViewModel.updateCategory(cat.id, editCatName.trim(), poin)
                            editingCategory = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingCategory = null }) {
                    Text("Batal")
                }
            }
        )
    }

    // Dialog Edit Hadiah
    editingReward?.let { rew ->
        AlertDialog(
            onDismissRequest = { editingReward = null },
            title = { Text("Edit Hadiah / Stok", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = editRewName,
                        onValueChange = { editRewName = it },
                        label = { Text("Nama Hadiah") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = editRewPoin,
                        onValueChange = { editRewPoin = it },
                        label = { Text("Poin Dibutuhkan") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = editRewStok,
                        onValueChange = { editRewStok = it },
                        label = { Text("Stok") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val poin = editRewPoin.toIntOrNull()
                        val stok = editRewStok.toIntOrNull()
                        if (editRewName.isNotBlank() && poin != null && poin > 0 && stok != null && stok >= 0) {
                            categoryRewardViewModel.updateReward(rew.id, editRewName.trim(), poin, stok)
                            editingReward = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingReward = null }) {
                    Text("Batal")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kelola Kategori & Hadiah", fontWeight = FontWeight.Bold) },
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
                    text = { Text("Kategori Sampah") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Katalog & Restok") }
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (selectedTab == 0) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("Tambah Kategori", fontWeight = FontWeight.Bold)
                                OutlinedTextField(
                                    value = catName,
                                    onValueChange = { catName = it },
                                    label = { Text("Nama Kategori (misal: Plastik)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = catPoin,
                                    onValueChange = { catPoin = it },
                                    label = { Text("Poin per kg") },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Button(
                                    onClick = {
                                        val poin = catPoin.toIntOrNull()
                                        if (catName.isNotBlank() && poin != null && poin > 0) {
                                            categoryRewardViewModel.addCategory(catName.trim(), poin)
                                            catName = ""
                                            catPoin = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("+ Simpan Kategori")
                                }
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = categoryQuery,
                            onValueChange = { categoryQuery = it },
                            placeholder = { Text("Cari nama kategori sampah...") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    val allCategories = (categoriesState as? Resource.Success)?.data ?: emptyList()
                    val filteredCategories = allCategories.filter {
                        it.nama.contains(categoryQuery, ignoreCase = true)
                    }

                    if (filteredCategories.isEmpty()) {
                        item {
                            Text(
                                "Kategori tidak ditemukan.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(filteredCategories, key = { it.id }) { category ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(category.nama, fontWeight = FontWeight.Bold)
                                        Box(
                                            modifier = Modifier
                                                .background(SoftGreenBg, RoundedCornerShape(12.dp))
                                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                "${category.poinPerKg} Poin/Kg",
                                                color = PrimaryGreen,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                                    ) {
                                        OutlinedButton(
                                            onClick = {
                                                editingCategory = category
                                                editCatName = category.nama
                                                editCatPoin = category.poinPerKg.toString()
                                            },
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text("Edit")
                                        }
                                        Button(
                                            onClick = { categoryRewardViewModel.deleteCategory(category.id) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = SoftRedBg,
                                                contentColor = ErrorRed
                                            ),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text("Hapus")
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("Tambah Hadiah", fontWeight = FontWeight.Bold)
                                OutlinedTextField(
                                    value = rewName,
                                    onValueChange = { rewName = it },
                                    label = { Text("Nama Hadiah") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = rewPoin,
                                    onValueChange = { rewPoin = it },
                                    label = { Text("Poin Dibutuhkan") },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = rewStok,
                                    onValueChange = { rewStok = it },
                                    label = { Text("Stok") },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Button(
                                    onClick = {
                                        val poin = rewPoin.toIntOrNull()
                                        val stok = rewStok.toIntOrNull()
                                        if (rewName.isNotBlank() && poin != null && stok != null) {
                                            categoryRewardViewModel.addReward(rewName.trim(), poin, stok)
                                            rewName = ""
                                            rewPoin = ""
                                            rewStok = ""
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("+ Simpan Hadiah")
                                }
                            }
                        }
                    }

                    item {
                        OutlinedTextField(
                            value = rewardQuery,
                            onValueChange = { rewardQuery = it },
                            placeholder = { Text("Cari nama hadiah...") },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            singleLine = true,
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    val allRewards = (rewardsState as? Resource.Success)?.data ?: emptyList()
                    val filteredRewards = allRewards.filter {
                        it.nama.contains(rewardQuery, ignoreCase = true)
                    }

                    if (filteredRewards.isEmpty()) {
                        item {
                            Text(
                                "Hadiah tidak ditemukan.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(filteredRewards, key = { it.id }) { reward ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(reward.nama, fontWeight = FontWeight.Bold)
                                        Box(
                                            modifier = Modifier
                                                .background(SoftGreenBg, RoundedCornerShape(12.dp))
                                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                "Stok: ${reward.stok}",
                                                color = PrimaryGreen,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            "${reward.poinDibutuhkan} Poin",
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color.DarkGray
                                        )
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Button(
                                                onClick = {
                                                    categoryRewardViewModel.updateReward(
                                                        id = reward.id,
                                                        nama = reward.nama,
                                                        poinDibutuhkan = reward.poinDibutuhkan,
                                                        stok = reward.stok + 5
                                                    )
                                                },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = SoftGreenBg,
                                                    contentColor = PrimaryGreen
                                                ),
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Text("+5 Restok")
                                            }
                                            OutlinedButton(
                                                onClick = {
                                                    editingReward = reward
                                                    editRewName = reward.nama
                                                    editRewPoin = reward.poinDibutuhkan.toString()
                                                    editRewStok = reward.stok.toString()
                                                },
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Text("Edit")
                                            }
                                            Button(
                                                onClick = { categoryRewardViewModel.deleteReward(reward.id) },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = SoftRedBg,
                                                    contentColor = ErrorRed
                                                ),
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Text("Hapus")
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