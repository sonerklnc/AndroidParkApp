package com.example.parkappandroid.data.model

import com.google.gson.annotations.SerializedName

data class TarifeBilgisi(
    @SerializedName("Tarife")
    val tarife: String? = null,

    @SerializedName("Fiyat")
    val fiyat: Double
)

