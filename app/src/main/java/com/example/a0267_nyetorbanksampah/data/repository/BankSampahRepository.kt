package com.example.a0267_nyetorbanksampah.data.repository

import com.example.a0267_nyetorbanksampah.data.model.ApproveDepositRequest
import com.example.a0267_nyetorbanksampah.data.model.CategoryRequest
import com.example.a0267_nyetorbanksampah.data.model.CreateDepositRequest
import com.example.a0267_nyetorbanksampah.data.model.CreateRedemptionRequest
import com.example.a0267_nyetorbanksampah.data.model.DepositItem
import com.example.a0267_nyetorbanksampah.data.model.RedemptionItem
import com.example.a0267_nyetorbanksampah.data.model.RejectRedemptionRequest
import com.example.a0267_nyetorbanksampah.data.model.RewardItem
import com.example.a0267_nyetorbanksampah.data.model.RewardRequest
import com.example.a0267_nyetorbanksampah.data.model.TrashCategory
import com.example.a0267_nyetorbanksampah.data.network.ApiService
import com.example.a0267_nyetorbanksampah.util.Resource

class BankSampahRepository(private val apiService: ApiService) {

    // ========================
    // CATEGORIES
    // ========================
    suspend fun getCategories(): Resource<List<TrashCategory>> {
        return try {
            val response = apiService.getCategories()
            if (response.isSuccessful && response.body() != null) {
                Resource.Success(response.body()!!.data)
            } else {
                Resource.Error("Gagal memuat kategori (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun createCategory(request: CategoryRequest): Resource<TrashCategory> {
        return try {
            val response = apiService.createCategory(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal menambah kategori")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun updateCategory(id: Int, request: CategoryRequest): Resource<TrashCategory> {
        return try {
            val response = apiService.updateCategory(id, request)
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal mengubah kategori")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun deleteCategory(id: Int): Resource<String> {
        return try {
            val response = apiService.deleteCategory(id)
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Kategori berhasil dihapus")
            } else {
                Resource.Error("Gagal menghapus kategori (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    // ========================
    // REWARDS
    // ========================
    suspend fun getRewards(): Resource<List<RewardItem>> {
        return try {
            val response = apiService.getRewards()
            if (response.isSuccessful && response.body() != null) {
                Resource.Success(response.body()!!.data)
            } else {
                Resource.Error("Gagal memuat hadiah (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun createReward(request: RewardRequest): Resource<RewardItem> {
        return try {
            val response = apiService.createReward(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal menambah hadiah")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun updateReward(id: Int, request: RewardRequest): Resource<RewardItem> {
        return try {
            val response = apiService.updateReward(id, request)
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal mengubah hadiah")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun deleteReward(id: Int): Resource<String> {
        return try {
            val response = apiService.deleteReward(id)
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Hadiah berhasil dihapus")
            } else {
                Resource.Error("Gagal menghapus hadiah (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    // ========================
    // DEPOSITS (SETORAN)
    // ========================
    suspend fun getDeposits(): Resource<List<DepositItem>> {
        return try {
            val response = apiService.getDeposits()
            if (response.isSuccessful && response.body() != null) {
                Resource.Success(response.body()!!.data)
            } else {
                Resource.Error("Gagal memuat setoran (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun createDeposit(request: CreateDepositRequest): Resource<DepositItem> {
        return try {
            val response = apiService.createDeposit(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal mengajukan setoran")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun cancelDeposit(id: Int): Resource<String> {
        return try {
            val response = apiService.cancelDeposit(id)
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Setoran dibatalkan")
            } else {
                Resource.Error("Gagal membatalkan setoran (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun approveDeposit(id: Int, beratAktualKg: Double): Resource<String> {
        return try {
            val response = apiService.approveDeposit(id, ApproveDepositRequest(beratAktualKg))
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Setoran diverifikasi")
            } else {
                Resource.Error("Gagal memverifikasi setoran (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun rejectDeposit(id: Int): Resource<String> {
        return try {
            val response = apiService.rejectDeposit(id)
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Setoran ditolak")
            } else {
                Resource.Error("Gagal menolak setoran (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    // ========================
    // REDEMPTIONS (TUKAR POIN)
    // ========================
    suspend fun getRedemptions(): Resource<List<RedemptionItem>> {
        return try {
            val response = apiService.getRedemptions()
            if (response.isSuccessful && response.body() != null) {
                Resource.Success(response.body()!!.data)
            } else {
                Resource.Error("Gagal memuat penukaran poin (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun createRedemption(request: CreateRedemptionRequest): Resource<RedemptionItem> {
        return try {
            val response = apiService.createRedemption(request)
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal menukar poin")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun approveRedemption(id: Int): Resource<String> {
        return try {
            val response = apiService.approveRedemption(id)
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Penukaran disetujui")
            } else {
                Resource.Error("Gagal menyetujui penukaran (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun rejectRedemption(id: Int, alasan: String): Resource<String> {
        return try {
            val response = apiService.rejectRedemption(id, RejectRedemptionRequest(alasan))
            if (response.isSuccessful) {
                Resource.Success(response.body()?.message ?: "Penukaran ditolak")
            } else {
                Resource.Error("Gagal menolak penukaran (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }
}