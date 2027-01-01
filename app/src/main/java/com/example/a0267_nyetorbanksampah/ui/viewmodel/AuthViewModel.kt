package com.example.a0267_nyetorbanksampah.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0267_nyetorbanksampah.data.model.AuthResponse
import com.example.a0267_nyetorbanksampah.data.model.UserData
import com.example.a0267_nyetorbanksampah.data.repository.AuthRepository
import com.example.a0267_nyetorbanksampah.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<Resource<AuthResponse>?>(null)
    val loginState: StateFlow<Resource<AuthResponse>?> = _loginState.asStateFlow()

    private val _registerState = MutableStateFlow<Resource<AuthResponse>?>(null)
    val registerState: StateFlow<Resource<AuthResponse>?> = _registerState.asStateFlow()

    private val _profileState = MutableStateFlow<Resource<UserData>?>(null)
    val profileState: StateFlow<Resource<UserData>?> = _profileState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()
    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = Resource.Loading
            _loginState.value = repository.login(email.trim(), password)
        }
    }

    fun register(
        nama: String,
        blokRumah: String,
        email: String,
        password: String,
        telegramChatId: String
    ) {
        viewModelScope.launch {
            _registerState.value = Resource.Loading
            _registerState.value = repository.register(
                nama = nama.trim(),
                blokRumah = blokRumah.trim(),
                email = email.trim(),
                password = password,
                telegramChatId = telegramChatId.trim()
            )
        }
    }

    fun updateProfile(
        nama: String,
        blokRumah: String,
        telegramChatId: String
    ) {
        viewModelScope.launch {
            when (val result = repository.updateProfile(
                nama = nama.trim(),
                blokRumah = blokRumah.trim(),
                telegramChatId = telegramChatId.trim()
            )) {
                is Resource.Success -> {
                    _profileState.value = Resource.Success(result.data)
                    _actionMessage.value = "Profil berhasil diperbarui."
                }
                is Resource.Error -> {
                    _actionMessage.value = result.message
                }
                is Resource.Loading -> Unit
            }
        }
    }

    fun loadProfile() {
        viewModelScope.launch {
            _profileState.value = Resource.Loading
            _profileState.value = repository.getProfile()
        }
    }

    fun isLoggedIn(): Boolean = repository.isLoggedIn()

    fun getUserRole(): String? = repository.getUserRole()

    fun getUserName(): String? = repository.getUserName()

    fun resetStates() {
        _loginState.value = null
        _registerState.value = null
    }

    fun clearMessage() {
        _actionMessage.value = null
    }

    fun logout() {
        repository.logout()
        _loginState.value = null
        _profileState.value = null
    }
}