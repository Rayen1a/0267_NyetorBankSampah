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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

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

    // Form Kategori
    var catName by remember { mutableStateOf("") }
    var catPoin by remember { mutableStateOf("") }

    // Form Hadiah
    var rewName by remember { mutableStateOf("") }
    var rewPoin by remember { mutableStateOf("") }
    var rewStok by remember { mutableStateOf("") }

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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kelola Kategori & Hadiah") },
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
                    text = { Text("Hadiah") }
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
                        Card(modifier = Modifier.fillMaxWidth()) {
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
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Simpan Kategori")
                                }
                            }
                        }
                    }

                    val categories = (categoriesState as? Resource.Success)?.data ?: emptyList()
                    items(categories) { category ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(category.nama, fontWeight = FontWeight.Bold)
                                    Text("${category.poinPerKg} poin/kg")
                                }
                                IconButton(onClick = { categoryRewardViewModel.deleteCategory(category.id) }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Hapus",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                } else {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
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
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Simpan Hadiah")
                                }
                            }
                        }
                    }

                    val rewards = (rewardsState as? Resource.Success)?.data ?: emptyList()
                    items(rewards) { reward ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(reward.nama, fontWeight = FontWeight.Bold)
                                    Text("${reward.poinDibutuhkan} poin • Stok: ${reward.stok}")
                                }
                                IconButton(onClick = { categoryRewardViewModel.deleteReward(reward.id) }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Hapus",
                                        tint = MaterialTheme.colorScheme.error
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