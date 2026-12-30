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

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = Resource.Loading
            _loginState.value = repository.login(email.trim(), password)
        }
    }

    fun register(
        nama: String,
        email: String,
        password: String,
        noHp: String? = null,
        alamat: String? = null
    ) {
        viewModelScope.launch {
            _registerState.value = Resource.Loading
            _registerState.value = repository.register(
                nama = nama.trim(),
                email = email.trim(),
                password = password,
                noHp = noHp?.trim()?.ifBlank { null },
                alamat = alamat?.trim()?.ifBlank { null }
            )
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

    fun logout() {
        repository.logout()
        _loginState.value = null
        _profileState.value = null
    }
}