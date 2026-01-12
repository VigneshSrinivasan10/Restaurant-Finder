package com.example.restaurantfinder

import android.util.Log
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

class PlacesApiService(private val apiKey: String) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val gson = Gson()

    suspend fun searchRestaurants(
        latitude: Double,
        longitude: Double,
        cuisine: String,
        radius: Int = 5000
    ): List<Restaurant> = withContext(Dispatchers.IO) {
        try {
            val url = "https://maps.googleapis.com/maps/api/place/nearbysearch/json?" +
                    "location=$latitude,$longitude" +
                    "&radius=$radius" +
                    "&type=restaurant" +
                    "&keyword=$cuisine" +
                    "&key=$apiKey"

            val request = Request.Builder()
                .url(url)
                .build()

            val response = client.newCall(request).execute()
            val responseBody = response.body?.string()

            Log.d("PlacesAPI", "Response: $responseBody")

            if (response.isSuccessful && responseBody != null) {
                val placesResponse = gson.fromJson(responseBody, PlacesResponse::class.java)

                placesResponse.results
                    .filter { it.rating != null && it.rating > 0 }
                    .sortedByDescending { it.rating }
                    .take(5)
                    .map { place ->
                        Restaurant(
                            name = place.name,
                            address = place.vicinity ?: "Address not available",
                            rating = place.rating ?: 0.0,
                            userRatingsTotal = place.userRatingsTotal ?: 0,
                            isOpenNow = place.openingHours?.openNow,
                            latitude = place.geometry?.location?.lat ?: 0.0,
                            longitude = place.geometry?.location?.lng ?: 0.0
                        )
                    }
            } else {
                Log.e("PlacesAPI", "Error: ${response.code} - $responseBody")
                emptyList()
            }
        } catch (e: Exception) {
            Log.e("PlacesAPI", "Exception: ${e.message}", e)
            emptyList()
        }
    }

    data class PlacesResponse(
        val results: List<Place>,
        val status: String
    )

    data class Place(
        val name: String,
        val vicinity: String?,
        val rating: Double?,
        @SerializedName("user_ratings_total")
        val userRatingsTotal: Int?,
        @SerializedName("opening_hours")
        val openingHours: OpeningHours?,
        val geometry: Geometry?
    )

    data class OpeningHours(
        @SerializedName("open_now")
        val openNow: Boolean?
    )

    data class Geometry(
        val location: Location?
    )

    data class Location(
        val lat: Double?,
        val lng: Double?
    )
}
