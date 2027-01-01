package com.example.a0267_nyetorbanksampah.data.repository

import com.example.a0267_nyetorbanksampah.data.local.TokenManager
import com.example.a0267_nyetorbanksampah.data.model.AuthResponse
import com.example.a0267_nyetorbanksampah.data.model.LoginRequest
import com.example.a0267_nyetorbanksampah.data.model.RegisterRequest
import com.example.a0267_nyetorbanksampah.data.model.UpdateProfileRequest
import com.example.a0267_nyetorbanksampah.data.model.UserData
import com.example.a0267_nyetorbanksampah.data.network.ApiService
import com.example.a0267_nyetorbanksampah.util.Resource

class AuthRepository(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) {

    suspend fun login(email: String, password: String): Resource<AuthResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                val token = body.token
                val user = body.user

                if (!token.isNullOrBlank() && user != null) {
                    tokenManager.saveSession(
                        accessToken = token,
                        refreshToken = body.refreshToken,
                        role = user.role,
                        name = user.nama,
                        userId = user.id
                    )
                    Resource.Success(body)
                } else {
                    Resource.Error(body.message ?: "Token atau data user tidak ditemukan")
                }
            } else {
                Resource.Error(response.message().ifBlank { "Login gagal (${response.code()})" })
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun register(
        nama: String,
        blokRumah: String,
        email: String,
        password: String,
        telegramChatId: String
    ): Resource<AuthResponse> {
        return try {
            val response = apiService.register(
                RegisterRequest(
                    nama = nama,
                    blokRumah = blokRumah,
                    email = email,
                    password = password,
                    telegramChatId = telegramChatId
                )
            )
            if (response.isSuccessful && response.body() != null) {
                Resource.Success(response.body()!!)
            } else {
                Resource.Error(response.message().ifBlank { "Registrasi gagal (${response.code()})" })
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun getProfile(): Resource<UserData> {
        return try {
            val response = apiService.getProfile()
            if (response.isSuccessful && response.body()?.data != null) {
                Resource.Success(response.body()!!.data!!)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal memuat profil (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    suspend fun updateProfile(
        nama: String,
        blokRumah: String,
        telegramChatId: String
    ): Resource<UserData> {
        return try {
            val response = apiService.updateProfile(
                UpdateProfileRequest(
                    nama = nama,
                    blokRumah = blokRumah,
                    telegramChatId = telegramChatId
                )
            )
            if (response.isSuccessful && response.body()?.data != null) {
                val updatedUser = response.body()!!.data!!
                // Perbarui nama yang tersimpan di sesi lokal
                tokenManager.getAccessToken()?.let { token ->
                    tokenManager.saveSession(
                        accessToken = token,
                        refreshToken = tokenManager.getRefreshToken(),
                        role = updatedUser.role,
                        name = updatedUser.nama,
                        userId = updatedUser.id
                    )
                }
                Resource.Success(updatedUser)
            } else {
                Resource.Error(response.body()?.message ?: "Gagal memperbarui profil (${response.code()})")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Terjadi kesalahan jaringan")
        }
    }

    fun isLoggedIn(): Boolean = tokenManager.isLoggedIn()

    fun getUserRole(): String? = tokenManager.getUserRole()

    fun getUserName(): String? = tokenManager.getUserName()

    fun logout() {
        tokenManager.clearSession()
    }
}