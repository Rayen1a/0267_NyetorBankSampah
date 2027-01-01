package com.example.a0267_nyetorbanksampah.data.network

import com.example.a0267_nyetorbanksampah.data.model.ApproveDepositRequest
import com.example.a0267_nyetorbanksampah.data.model.AuthResponse
import com.example.a0267_nyetorbanksampah.data.model.CategoryListResponse
import com.example.a0267_nyetorbanksampah.data.model.CategoryRequest
import com.example.a0267_nyetorbanksampah.data.model.CategoryResponse
import com.example.a0267_nyetorbanksampah.data.model.CreateDepositRequest
import com.example.a0267_nyetorbanksampah.data.model.CreateRedemptionRequest
import com.example.a0267_nyetorbanksampah.data.model.DepositListResponse
import com.example.a0267_nyetorbanksampah.data.model.DepositResponse
import com.example.a0267_nyetorbanksampah.data.model.LoginRequest
import com.example.a0267_nyetorbanksampah.data.model.ProfileResponse
import com.example.a0267_nyetorbanksampah.data.model.UpdateProfileRequest
import com.example.a0267_nyetorbanksampah.data.model.RedemptionListResponse
import com.example.a0267_nyetorbanksampah.data.model.RedemptionResponse
import com.example.a0267_nyetorbanksampah.data.model.RefreshRequest
import com.example.a0267_nyetorbanksampah.data.model.RegisterRequest
import com.example.a0267_nyetorbanksampah.data.model.RejectRedemptionRequest
import com.example.a0267_nyetorbanksampah.data.model.RewardListResponse
import com.example.a0267_nyetorbanksampah.data.model.RewardRequest
import com.example.a0267_nyetorbanksampah.data.model.RewardResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    // ========================
    // AUTH
    // ========================
    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    @POST("api/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<AuthResponse>

    @POST("api/auth/refresh")
    suspend fun refreshToken(
        @Body request: RefreshRequest
    ): Response<AuthResponse>

    @GET("api/auth/profile")
    suspend fun getProfile(): Response<ProfileResponse>

    @PUT("api/auth/profile")
    suspend fun updateProfile(
        @Body request: UpdateProfileRequest
    ): Response<ProfileResponse>

    // ========================
    // CATEGORIES
    // ========================
    @GET("api/categories")
    suspend fun getCategories(): Response<CategoryListResponse>

    @POST("api/categories")
    suspend fun createCategory(
        @Body request: CategoryRequest
    ): Response<CategoryResponse>

    @PUT("api/categories/{id}")
    suspend fun updateCategory(
        @Path("id") id: Int,
        @Body request: CategoryRequest
    ): Response<CategoryResponse>

    @DELETE("api/categories/{id}")
    suspend fun deleteCategory(
        @Path("id") id: Int
    ): Response<CategoryResponse>

    // ========================
    // REWARDS
    // ========================
    @GET("api/rewards")
    suspend fun getRewards(): Response<RewardListResponse>

    @POST("api/rewards")
    suspend fun createReward(
        @Body request: RewardRequest
    ): Response<RewardResponse>

    @PUT("api/rewards/{id}")
    suspend fun updateReward(
        @Path("id") id: Int,
        @Body request: RewardRequest
    ): Response<RewardResponse>

    @DELETE("api/rewards/{id}")
    suspend fun deleteReward(
        @Path("id") id: Int
    ): Response<RewardResponse>

    // ========================
    // DEPOSITS (SETORAN)
    // ========================
    @GET("api/deposits")
    suspend fun getDeposits(): Response<DepositListResponse>

    @POST("api/deposits")
    suspend fun createDeposit(
        @Body request: CreateDepositRequest
    ): Response<DepositResponse>

    @PATCH("api/deposits/{id}/cancel")
    suspend fun cancelDeposit(
        @Path("id") id: Int
    ): Response<DepositResponse>

    @PATCH("api/deposits/{id}/approve")
    suspend fun approveDeposit(
        @Path("id") id: Int,
        @Body request: ApproveDepositRequest
    ): Response<DepositResponse>

    @PATCH("api/deposits/{id}/reject")
    suspend fun rejectDeposit(
        @Path("id") id: Int
    ): Response<DepositResponse>

    // ========================
    // REDEMPTIONS (TUKAR POIN)
    // ========================
    @GET("api/redemptions")
    suspend fun getRedemptions(): Response<RedemptionListResponse>

    @POST("api/redemptions")
    suspend fun createRedemption(
        @Body request: CreateRedemptionRequest
    ): Response<RedemptionResponse>

    @PATCH("api/redemptions/{id}/approve")
    suspend fun approveRedemption(
        @Path("id") id: Int
    ): Response<RedemptionResponse>

    @PATCH("api/redemptions/{id}/reject")
    suspend fun rejectRedemption(
        @Path("id") id: Int,
        @Body request: RejectRedemptionRequest
    ): Response<RedemptionResponse>
}