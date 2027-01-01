package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class RewardItem(
    val id: Int,
    @SerializedName("nama_reward")
    val nama: String,
    @SerializedName("poin_dibutuhkan")
    val poinDibutuhkan: Int = 0,
    val stok: Int = 0,
    val deskripsi: String? = null
)

data class RewardRequest(
    @SerializedName("nama_reward")
    val nama: String,
    @SerializedName("poin_dibutuhkan")
    val poinDibutuhkan: Int,
    val stok: Int,
    val deskripsi: String? = null
)

data class RewardListResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: List<RewardItem> = emptyList()
)

data class RewardResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: RewardItem? = null
)