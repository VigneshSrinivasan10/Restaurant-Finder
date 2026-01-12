package com.example.restaurantfinder

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Restaurant(
    val name: String,
    val address: String,
    val rating: Double,
    val userRatingsTotal: Int,
    val isOpenNow: Boolean?,
    val latitude: Double,
    val longitude: Double
) : Parcelable
