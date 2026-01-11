package com.example.parkappandroid.data.api

import com.example.parkappandroid.data.model.Park
import com.example.parkappandroid.data.model.ParkDetay
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface IsparkApiService {
    @GET("ispark/Park")
    suspend fun getParkList(): Response<List<Park>>

    @GET("ispark/ParkDetay")
    suspend fun getParkDetay(@Query("id") parkId: Int): Response<ParkDetay>
}

