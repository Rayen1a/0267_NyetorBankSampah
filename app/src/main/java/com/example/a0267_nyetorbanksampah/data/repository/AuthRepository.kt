package com.example.a0267_nyetorbanksampah.data.repository

import com.example.a0267_nyetorbanksampah.data.local.TokenManager
import com.example.a0267_nyetorbanksampah.data.model.AuthResponse
import com.example.a0267_nyetorbanksampah.data.model.LoginRequest
import com.example.a0267_nyetorbanksampah.data.model.RegisterRequest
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
                val authData = body.data
                val token = authData?.token ?: authData?.accessToken
                val user = authData?.user

                if (!token.isNullOrBlank() && user != null) {
                    tokenManager.saveSession(
                        accessToken = token,
                        refreshToken = authData.refreshToken,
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
        email: String,
        password: String,
        noHp: String? = null,
        alamat: String? = null
    ): Resource<AuthResponse> {
        return try {
            val response = apiService.register(
                RegisterRequest(
                    nama = nama,
                    email = email,
                    password = password,
                    noHp = noHp,
                    alamat = alamat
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

    fun isLoggedIn(): Boolean = tokenManager.isLoggedIn()

    fun getUserRole(): String? = tokenManager.getUserRole()

    fun getUserName(): String? = tokenManager.getUserName()

    fun logout() {
        tokenManager.clearSession()
    }
}