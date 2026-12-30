package com.example.a0267_nyetorbanksampah.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0267_nyetorbanksampah.data.model.CreateDepositRequest
import com.example.a0267_nyetorbanksampah.data.model.DepositItem
import com.example.a0267_nyetorbanksampah.data.repository.BankSampahRepository
import com.example.a0267_nyetorbanksampah.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DepositViewModel(private val repository: BankSampahRepository) : ViewModel() {

    private val _depositsState = MutableStateFlow<Resource<List<DepositItem>>>(Resource.Loading)
    val depositsState: StateFlow<Resource<List<DepositItem>>> = _depositsState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    fun loadDeposits() {
        viewModelScope.launch {
            _depositsState.value = Resource.Loading
            _depositsState.value = repository.getDeposits()
        }
    }

    fun createDeposit(categoryId: Int, estimasiBeratKg: Double, catatan: String? = null) {
        viewModelScope.launch {
            when (val result = repository.createDeposit(
                CreateDepositRequest(categoryId, estimasiBeratKg, catatan?.ifBlank { null })
            )) {
                is Resource.Success -> {
                    _actionMessage.value = "Setoran berhasil diajukan"
                    loadDeposits()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun cancelDeposit(id: Int) {
        viewModelScope.launch {
            when (val result = repository.cancelDeposit(id)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadDeposits()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun approveDeposit(id: Int, beratAktualKg: Double) {
        viewModelScope.launch {
            when (val result = repository.approveDeposit(id, beratAktualKg)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadDeposits()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun rejectDeposit(id: Int) {
        viewModelScope.launch {
            when (val result = repository.rejectDeposit(id)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadDeposits()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun clearMessage() {
        _actionMessage.value = null
    }
}