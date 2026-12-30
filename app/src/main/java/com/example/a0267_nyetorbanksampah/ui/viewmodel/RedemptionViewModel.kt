package com.example.a0267_nyetorbanksampah.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0267_nyetorbanksampah.data.model.CreateRedemptionRequest
import com.example.a0267_nyetorbanksampah.data.model.RedemptionItem
import com.example.a0267_nyetorbanksampah.data.repository.BankSampahRepository
import com.example.a0267_nyetorbanksampah.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RedemptionViewModel(private val repository: BankSampahRepository) : ViewModel() {

    private val _redemptionsState = MutableStateFlow<Resource<List<RedemptionItem>>>(Resource.Loading)
    val redemptionsState: StateFlow<Resource<List<RedemptionItem>>> = _redemptionsState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    fun loadRedemptions() {
        viewModelScope.launch {
            _redemptionsState.value = Resource.Loading
            _redemptionsState.value = repository.getRedemptions()
        }
    }

    fun createRedemption(rewardId: Int, jumlah: Int = 1) {
        viewModelScope.launch {
            when (val result = repository.createRedemption(CreateRedemptionRequest(rewardId, jumlah))) {
                is Resource.Success -> {
                    _actionMessage.value = "Penukaran poin berhasil diajukan"
                    loadRedemptions()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun approveRedemption(id: Int) {
        viewModelScope.launch {
            when (val result = repository.approveRedemption(id)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadRedemptions()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun rejectRedemption(id: Int, alasan: String) {
        viewModelScope.launch {
            when (val result = repository.rejectRedemption(id, alasan)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadRedemptions()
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