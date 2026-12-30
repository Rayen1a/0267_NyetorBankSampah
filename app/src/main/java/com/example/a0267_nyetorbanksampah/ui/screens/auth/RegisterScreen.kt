package com.example.a0267_nyetorbanksampah.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.a0267_nyetorbanksampah.ui.viewmodel.AuthViewModel
import com.example.a0267_nyetorbanksampah.util.Resource

@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel,
    onNavigateBackToLogin: () -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var blokRumah by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var telegramChatId by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    val registerState by authViewModel.registerState.collectAsState()
    val isLoading = registerState is Resource.Loading

    LaunchedEffect(registerState) {
        if (registerState is Resource.Success) {
            authViewModel.resetStates()
            onNavigateBackToLogin()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Daftar Nasabah Baru",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Lengkapi data diri untuk mulai menabung sampah",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nama,
            onValueChange = {
                nama = it
                validationError = null
            },
            label = { Text("Nama Lengkap *") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = blokRumah,
            onValueChange = {
                blokRumah = it
                validationError = null
            },
            label = { Text("Blok Rumah *") },
            leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                validationError = null
            },
            label = { Text("Email *") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                validationError = null
            },
            label = { Text("Password *") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = telegramChatId,
            onValueChange = {
                telegramChatId = it
                validationError = null
            },
            label = { Text("Telegram Chat ID *") },
            leadingIcon = { Icon(Icons.Default.Send, contentDescription = null) },
            supportingText = { Text("Wajib angka valid untuk notifikasi bot Telegram") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        val errorMessage = validationError ?: (registerState as? Resource.Error)?.message
        if (!errorMessage.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val chatIdRegex = Regex("^-?\\d+$")
                when {
                    nama.trim().length < 3 -> {
                        validationError = "Nama lengkap wajib diisi (minimal 3 karakter)"
                    }
                    blokRumah.trim().length < 2 -> {
                        validationError = "Alamat blok rumah wajib diisi"
                    }
                    email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> {
                        validationError = "Format email tidak valid"
                    }
                    password.length < 6 -> {
                        validationError = "Kata sandi minimal harus terdiri dari 6 karakter"
                    }
                    telegramChatId.isBlank() || !chatIdRegex.matches(telegramChatId.trim()) -> {
                        validationError = "Telegram Chat ID wajib diisi dengan angka yang valid"
                    }
                    else -> {
                        authViewModel.register(nama, blokRumah, email, password, telegramChatId)
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                Text("Daftar")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = onNavigateBackToLogin, enabled = !isLoading) {
            Text("Sudah punya akun? Masuk")
        }
    }
}