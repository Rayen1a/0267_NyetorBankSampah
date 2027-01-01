package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class RedemptionItem(
    val id: Int,
    @SerializedName("user_id")
    val userId: Int? = null,
    @SerializedName("reward_item_id")
    val rewardId: Int? = null,
    @SerializedName("poin_ditukar")
    val totalPoin: Int = 0,
    val status: String = "Menunggu",
    @SerializedName("alasan_penolakan")
    val alasanPenolakan: String? = null,
    @SerializedName("created_at")
    val createdAt: String? = null,
    val user: UserData? = null,
    @SerializedName("reward_item")
    val reward: RewardItem? = null
)

data class CreateRedemptionRequest(
    @SerializedName("reward_item_id")
    val rewardId: Int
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