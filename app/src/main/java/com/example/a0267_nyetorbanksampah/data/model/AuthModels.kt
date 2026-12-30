package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String,
    @SerializedName("no_hp")
    val noHp: String? = null,
    val alamat: String? = null
)

data class RefreshRequest(
    @SerializedName("refresh_token")
    val refreshToken: String
)

data class UserData(
    val id: Int,
    val nama: String,
    val email: String,
    val role: String,
    @SerializedName("total_poin")
    val totalPoin: Int = 0,
    @SerializedName("total_berat_kg")
    val totalBeratKg: Double = 0.0,
    @SerializedName("no_hp")
    val noHp: String? = null,
    val alamat: String? = null
)

data class AuthData(
    val token: String? = null,
    @SerializedName("access_token")
    val accessToken: String? = null,
    @SerializedName("refresh_token")
    val refreshToken: String? = null,
    val user: UserData? = null
)

data class AuthResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: AuthData? = null
)

data class ProfileResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: UserData? = null
)