package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val nama: String,
    @SerializedName("blok_rumah")
    val blokRumah: String,
    val email: String,
    val password: String,
    @SerializedName("telegram_chat_id")
    val telegramChatId: String
)

data class RefreshRequest(
    val refreshToken: String
)

data class UserData(
    val id: Int,
    val nama: String,
    @SerializedName("blok_rumah")
    val blokRumah: String? = null,
    val email: String,
    val role: String,
    @SerializedName("telegram_chat_id")
    val telegramChatId: String? = null,
    @SerializedName("total_poin")
    val totalPoin: Int = 0,
    @SerializedName("total_berat_kg")
    val totalBeratKg: Double = 0.0
)

data class AuthResponse(
    val success: Boolean = false,
    val message: String? = null,
    val token: String? = null,
    val refreshToken: String? = null,
    val user: UserData? = null,
    val data: UserData? = null // untuk respons register
)

data class ProfileResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: UserData? = null
)

data class UpdateProfileRequest(
    val nama: String,
    @SerializedName("blok_rumah")
    val blokRumah: String,
    @SerializedName("telegram_chat_id")
    val telegramChatId: String
)