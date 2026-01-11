package com.example.parkappandroid.data.model

import com.google.gson.annotations.SerializedName

data class ParkDetay(
    @SerializedName("ParkID")
    val parkID: Int,

    @SerializedName("ParkAdi")
    val parkAdi: String? = null,

    @SerializedName("Latitude")
    val latitude: Double,

    @SerializedName("Longitude")
    val longitude: Double,

    @SerializedName("Kapasitesi")
    val kapasitesi: Int,

    @SerializedName("BosKapasite")
    val bosKapasite: Int,

    @SerializedName("ParkTipi")
    val parkTipi: String? = null,

    @SerializedName("Ilce")
    val ilce: String? = null,

    @SerializedName("GuncellemeTarihi")
    val guncellemeTarihi: String? = null,

    @SerializedName("CalismaSaatleri")
    val calismaSaatleri: String? = null,

    @SerializedName("UcretsizParklanmaDk")
    val ucretsizParklanmaDk: Int? = null,

    @SerializedName("AylikAbonelikUcreti")
    val aylikAbonelikUcreti: Double? = null,

    @SerializedName("Adres")
    val adres: String? = null,

    @SerializedName("AreaPolygon")
    val areaPolygon: List<List<Double>>? = null,

    @SerializedName("Tarifeler")
    val tarifeler: List<TarifeBilgisi>? = null,

    @SerializedName("LokasyonAdi")
    val lokasyonAdi: String? = null
) {
    val dolulukOrani: Float
        get() = if (kapasitesi > 0) {
            (kapasitesi - bosKapasite).toFloat() / kapasitesi.toFloat()
        } else {
            0f
        }

    val bosOran: Float
        get() = if (kapasitesi > 0) {
            bosKapasite.toFloat() / kapasitesi.toFloat()
        } else {
            0f
        }
}

