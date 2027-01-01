package com.example.a0267_nyetorbanksampah.data.model

import com.google.gson.annotations.SerializedName

data class TrashCategory(
    val id: Int,
    @SerializedName("nama_kategori")
    val nama: String,
    @SerializedName("poin_per_kg")
    val poinPerKg: Int = 0,
    val deskripsi: String? = null
)

data class CategoryRequest(
    @SerializedName("nama_kategori")
    val nama: String,
    @SerializedName("poin_per_kg")
    val poinPerKg: Int,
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