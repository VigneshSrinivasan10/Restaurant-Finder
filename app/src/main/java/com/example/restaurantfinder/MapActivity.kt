package com.example.restaurantfinder

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions

class MapActivity : AppCompatActivity() {

    private lateinit var mapView: MapView
    private var googleMap: GoogleMap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        mapView = findViewById(R.id.mapView)
        mapView.onCreate(savedInstanceState)

        val restaurants = intent.getParcelableArrayListExtra<Restaurant>("restaurants") ?: emptyList()
        val userLatitude = intent.getDoubleExtra("latitude", 0.0)
        val userLongitude = intent.getDoubleExtra("longitude", 0.0)

        mapView.getMapAsync { map ->
            googleMap = map
            setupMap(map, restaurants, userLatitude, userLongitude)
        }
    }

    private fun setupMap(
        map: GoogleMap,
        restaurants: List<Restaurant>,
        userLatitude: Double,
        userLongitude: Double
    ) {
        val boundsBuilder = LatLngBounds.Builder()

        // Add user location marker
        val userLocation = LatLng(userLatitude, userLongitude)
        map.addMarker(
            MarkerOptions()
                .position(userLocation)
                .title("Your Location")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE))
        )
        boundsBuilder.include(userLocation)

        // Add restaurant markers with ratings
        restaurants.forEach { restaurant ->
            val position = LatLng(restaurant.latitude, restaurant.longitude)
            val markerIcon = createMarkerWithRating(restaurant.rating)

            map.addMarker(
                MarkerOptions()
                    .position(position)
                    .title(restaurant.name)
                    .snippet("Rating: ${restaurant.rating} ⭐ (${restaurant.userRatingsTotal} reviews)\n${restaurant.address}")
                    .icon(BitmapDescriptorFactory.fromBitmap(markerIcon))
            )
            boundsBuilder.include(position)
        }

        // Adjust camera to show all markers
        try {
            val bounds = boundsBuilder.build()
            val padding = 150
            map.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, padding))
        } catch (e: Exception) {
            // If bounds fail, just center on user location
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(userLocation, 14f))
        }

        // Enable zoom controls and location button
        map.uiSettings.isZoomControlsEnabled = true
        map.uiSettings.isMyLocationButtonEnabled = false
    }

    private fun createMarkerWithRating(rating: Double): Bitmap {
        val width = 120
        val height = 140
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Draw pin shape
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        // Pin color based on rating
        paint.color = when {
            rating >= 4.5 -> Color.rgb(0, 150, 0)    // Dark green
            rating >= 4.0 -> Color.rgb(100, 200, 0)  // Light green
            rating >= 3.5 -> Color.rgb(255, 165, 0)  // Orange
            else -> Color.rgb(255, 100, 0)            // Red-orange
        }

        // Draw pin body (circle)
        canvas.drawCircle(60f, 50f, 40f, paint)

        // Draw pin point (triangle)
        val path = android.graphics.Path()
        path.moveTo(60f, 90f)  // Bottom point
        path.lineTo(40f, 50f)  // Left
        path.lineTo(80f, 50f)  // Right
        path.close()
        canvas.drawPath(path, paint)

        // Draw rating text
        paint.color = Color.WHITE
        paint.textSize = 32f
        paint.textAlign = Paint.Align.CENTER
        paint.typeface = android.graphics.Typeface.DEFAULT_BOLD

        val ratingText = String.format("%.1f", rating)
        val textBounds = Rect()
        paint.getTextBounds(ratingText, 0, ratingText.length, textBounds)

        canvas.drawText(ratingText, 60f, 50f + (textBounds.height() / 2f), paint)

        return bitmap
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        mapView.onSaveInstanceState(outState)
    }
}
