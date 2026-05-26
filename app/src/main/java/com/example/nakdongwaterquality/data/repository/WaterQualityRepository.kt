package com.example.nakdongwaterquality

interface WaterQualityRepository {
    suspend fun getWaterQuality(page: Int, perPage: Int): WaterQualityResponse
}
