package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class DepositItem(
    val id: Int,
    @SerializedName("user_id")
    val userId: Int? = null,
    @SerializedName("category_id")
    val categoryId: Int? = null,
    @SerializedName("estimasi_berat_kg")
    val estimasiBeratKg: Double = 0.0,
    @SerializedName("berat_aktual_kg")
    val beratAktualKg: Double? = null,
    @SerializedName("poin_didapat")
    val totalPoin: Int? = null,
    val status: String = "Menunggu",
    val catatan: String? = null,
    @SerializedName("created_at")
    val createdAt: String? = null,
    val user: UserData? = null,
    val category: TrashCategory? = null
)

data class CreateDepositRequest(
    @SerializedName("category_id")
    val categoryId: Int,
    @SerializedName("estimasi_berat_kg")
    val estimasiBeratKg: Double,
    val catatan: String? = null
)

data class ApproveDepositRequest(
    @SerializedName("berat_aktual_kg")
    val beratAktualKg: Double
)

data class DepositListResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: List<DepositItem> = emptyList()
)

data class DepositResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: DepositItem? = null
)