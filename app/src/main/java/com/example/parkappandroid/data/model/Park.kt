package com.example.parkappandroid.data.model

import com.google.gson.annotations.SerializedName

data class Park(
    @SerializedName("parkID")
    val parkID: Int,

    @SerializedName("parkName")
    val parkAdi: String? = null,

    @SerializedName("lat")
    val latitude: String,

    @SerializedName("lng")
    val longitude: String,

    @SerializedName("capacity")
    val kapasitesi: Int,

    @SerializedName("emptyCapacity")
    val bosKapasite: Int,

    @SerializedName("parkType")
    val parkTipi: String? = null,

    @SerializedName("district")
    val ilce: String? = null,

    @SerializedName("workHours")
    val calismaSaatleri: String? = null,

    @SerializedName("freeTime")
    val ucretsizParklanmaDk: Int? = null,

    @SerializedName("isOpen")
    val isOpen: Int? = null
) {
    val latitudeDouble: Double
        get() = latitude.toDoubleOrNull() ?: 0.0

    val longitudeDouble: Double
        get() = longitude.toDoubleOrNull() ?: 0.0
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

