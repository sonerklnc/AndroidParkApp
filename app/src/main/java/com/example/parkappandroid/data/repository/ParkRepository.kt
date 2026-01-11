package com.example.parkappandroid.data.repository

import com.example.parkappandroid.data.api.RetrofitClient
import com.example.parkappandroid.data.model.Park
import com.example.parkappandroid.data.model.ParkDetay

class ParkRepository {
    private val apiService = RetrofitClient.apiService

    suspend fun getParkList(): Result<List<Park>> {
        return try {
            val response = apiService.getParkList()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null && body.isNotEmpty()) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Boş veri döndü"))
                }
            } else {
                Result.failure(Exception("API hatası: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Bağlantı hatası: ${e.message}"))
        }
    }

    suspend fun getParkDetay(parkId: Int): Result<ParkDetay> {
        return try {
            val response = apiService.getParkDetay(parkId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("API hatası: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

