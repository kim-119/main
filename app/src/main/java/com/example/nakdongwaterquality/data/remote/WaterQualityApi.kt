package com.example.nakdongwaterquality

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import retrofit2.http.GET
import retrofit2.http.Query

@Serializable
data class WaterQualityResponse(
    val currentCount: Int = 0,
    val data: List<JsonObject> = emptyList(),
    val matchCount: Int = 0,
    val page: Int = 1,
    val perPage: Int = 10,
    val totalCount: Int = 0
)

interface WaterQualityApi {
    @GET("15117566/v1/uddi:216cd1d1-6b2f-48f4-94a6-bc0d2a6f2944")
    suspend fun getWaterQuality(
        @Query("page") page: Int = 1,
        @Query("perPage") perPage: Int = 20,
        @Query("serviceKey", encoded = true) serviceKey: String
    ): WaterQualityResponse
}
