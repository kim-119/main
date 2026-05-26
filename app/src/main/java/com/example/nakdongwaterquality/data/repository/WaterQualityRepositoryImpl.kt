package com.example.nakdongwaterquality

import javax.inject.Inject

class WaterQualityRepositoryImpl @Inject constructor(
    private val api: WaterQualityApi
) : WaterQualityRepository {

    override suspend fun getWaterQuality(page: Int, perPage: Int): WaterQualityResponse {
        return api.getWaterQuality(
            page = page,
            perPage = perPage,
            serviceKey = SERVICE_KEY
        )
    }

    private companion object {
        const val SERVICE_KEY = "\uC5EC\uAE30\uC5D0_\uACF5\uACF5\uB370\uC774\uD130_API_\uD0A4_\uBD99\uC5EC\uB123\uAE30"
    }
}
