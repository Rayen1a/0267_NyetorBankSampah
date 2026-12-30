package com.example.a0267_nyetorbanksampah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.a0267_nyetorbanksampah.data.local.TokenManager
import com.example.a0267_nyetorbanksampah.data.network.RetrofitClient
import com.example.a0267_nyetorbanksampah.data.repository.AuthRepository
import com.example.a0267_nyetorbanksampah.data.repository.BankSampahRepository
import com.example.a0267_nyetorbanksampah.ui.navigation.AppNavigation
import com.example.a0267_nyetorbanksampah.ui.theme._0267_NyetorBankSampahTheme
import com.example.a0267_nyetorbanksampah.ui.viewmodel.AuthViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.CategoryRewardViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.DepositViewModel
import com.example.a0267_nyetorbanksampah.ui.viewmodel.RedemptionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            _0267_NyetorBankSampahTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val tokenManager = remember { TokenManager(applicationContext) }
                    val apiService = remember { RetrofitClient.getApiService(applicationContext) }

                    val authRepository = remember { AuthRepository(apiService, tokenManager) }
                    val bankSampahRepository = remember { BankSampahRepository(apiService) }

                    val authViewModel = remember { AuthViewModel(authRepository) }
                    val categoryRewardViewModel = remember { CategoryRewardViewModel(bankSampahRepository) }
                    val depositViewModel = remember { DepositViewModel(bankSampahRepository) }
                    val redemptionViewModel = remember { RedemptionViewModel(bankSampahRepository) }

                    AppNavigation(
                        authViewModel = authViewModel,
                        categoryRewardViewModel = categoryRewardViewModel,
                        depositViewModel = depositViewModel,
                        redemptionViewModel = redemptionViewModel
                    )
                }
            }
        }
    }
}