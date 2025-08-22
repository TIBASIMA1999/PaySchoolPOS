package com.payschool.pos.network

import retrofit2.http.*

data class PaymentDTO(
    val id: Long? = null,
    val studentId: String,
    val amount: Double,
    val method: String,
    val createdAt: Long
)

data class SyncResponse(val serverId: Long)

interface ApiService {
    @POST("/api/payments")
    suspend fun sendPayment(@Body body: PaymentDTO): SyncResponse

    @GET("/api/students/{id}")
    suspend fun getStudent(@Path("id") id: String): Map<String, Any>
}