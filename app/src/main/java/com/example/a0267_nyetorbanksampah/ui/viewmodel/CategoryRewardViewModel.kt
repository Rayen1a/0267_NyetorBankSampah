package com.example.a0267_nyetorbanksampah.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0267_nyetorbanksampah.data.model.CategoryRequest
import com.example.a0267_nyetorbanksampah.data.model.RewardItem
import com.example.a0267_nyetorbanksampah.data.model.RewardRequest
import com.example.a0267_nyetorbanksampah.data.model.TrashCategory
import com.example.a0267_nyetorbanksampah.data.repository.BankSampahRepository
import com.example.a0267_nyetorbanksampah.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryRewardViewModel(private val repository: BankSampahRepository) : ViewModel() {

    private val _categoriesState = MutableStateFlow<Resource<List<TrashCategory>>>(Resource.Loading)
    val categoriesState: StateFlow<Resource<List<TrashCategory>>> = _categoriesState.asStateFlow()

    private val _rewardsState = MutableStateFlow<Resource<List<RewardItem>>>(Resource.Loading)
    val rewardsState: StateFlow<Resource<List<RewardItem>>> = _rewardsState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    fun loadCategories() {
        viewModelScope.launch {
            _categoriesState.value = Resource.Loading
            _categoriesState.value = repository.getCategories()
        }
    }

    fun loadRewards() {
        viewModelScope.launch {
            _rewardsState.value = Resource.Loading
            _rewardsState.value = repository.getRewards()
        }
    }

    fun addCategory(nama: String, poinPerKg: Int, deskripsi: String? = null) {
        viewModelScope.launch {
            when (val result = repository.createCategory(CategoryRequest(nama, poinPerKg, deskripsi = deskripsi))) {
                is Resource.Success -> {
                    _actionMessage.value = "Kategori berhasil ditambahkan"
                    loadCategories()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun updateCategory(id: Int, nama: String, poinPerKg: Int, deskripsi: String? = null) {
        viewModelScope.launch {
            when (val result = repository.updateCategory(id, CategoryRequest(nama, poinPerKg, deskripsi = deskripsi))) {
                is Resource.Success -> {
                    _actionMessage.value = "Kategori berhasil diperbarui"
                    loadCategories()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun deleteCategory(id: Int) {
        viewModelScope.launch {
            when (val result = repository.deleteCategory(id)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadCategories()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun addReward(nama: String, poinDibutuhkan: Int, stok: Int, deskripsi: String? = null) {
        viewModelScope.launch {
            when (val result = repository.createReward(RewardRequest(nama, poinDibutuhkan, stok, deskripsi))) {
                is Resource.Success -> {
                    _actionMessage.value = "Hadiah berhasil ditambahkan"
                    loadRewards()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun updateReward(id: Int, nama: String, poinDibutuhkan: Int, stok: Int, deskripsi: String? = null) {
        viewModelScope.launch {
            when (val result = repository.updateReward(id, RewardRequest(nama, poinDibutuhkan, stok, deskripsi))) {
                is Resource.Success -> {
                    _actionMessage.value = "Hadiah berhasil diperbarui"
                    loadRewards()
                }
                is Resource.Error -> _actionMessage.value = result.message
                is Resource.Loading -> Unit
            }
        }
    }

    fun deleteReward(id: Int) {
        viewModelScope.launch {
            when (val result = repository.deleteReward(id)) {
                is Resource.Success -> {
                    _actionMessage.value = result.data
                    loadRewards()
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