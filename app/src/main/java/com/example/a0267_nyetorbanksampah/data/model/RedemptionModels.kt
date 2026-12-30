package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class RedemptionItem(
    val id: Int,
    @SerializedName("user_id")
    val userId: Int? = null,
    @SerializedName("reward_id")
    val rewardId: Int? = null,
    val jumlah: Int = 1,
    @SerializedName("total_poin")
    val totalPoin: Int = 0,
    val status: String = "pending",
    @SerializedName("alasan_penolakan")
    val alasanPenolakan: String? = null,
    @SerializedName("created_at")
    val createdAt: String? = null,
    val user: UserData? = null,
    val reward: RewardItem? = null
)

data class CreateRedemptionRequest(
    @SerializedName("reward_id")
    val rewardId: Int,
    val jumlah: Int = 1
)

data class RejectRedemptionRequest(
    @SerializedName("alasan_penolakan")
    val alasanPenolakan: String
)

data class RedemptionListResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: List<RedemptionItem> = emptyList()
)

data class RedemptionResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: RedemptionItem? = null
)