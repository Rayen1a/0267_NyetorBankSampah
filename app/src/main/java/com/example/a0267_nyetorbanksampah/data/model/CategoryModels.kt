package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class TrashCategory(
    val id: Int,
    val nama: String,
    @SerializedName("poin_per_kg")
    val poinPerKg: Int = 0,
    val satuan: String? = "kg",
    val deskripsi: String? = null
)

data class CategoryRequest(
    val nama: String,
    @SerializedName("poin_per_kg")
    val poinPerKg: Int,
    val satuan: String = "kg",
    val deskripsi: String? = null
)

data class CategoryListResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: List<TrashCategory> = emptyList()
)

data class CategoryResponse(
    val success: Boolean = false,
    val message: String? = null,
    val data: TrashCategory? = null
)