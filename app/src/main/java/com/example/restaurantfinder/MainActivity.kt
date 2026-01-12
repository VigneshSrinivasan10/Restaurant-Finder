package com.example.restaurantfinder

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import com.google.android.material.slider.Slider

class MainActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var cuisineSpinner: Spinner
    private lateinit var radiusSlider: Slider
    private lateinit var radiusValueTextView: TextView
    private lateinit var findRestaurantsButton: Button
    private lateinit var progressBar: ProgressBar

    private var selectedRadius: Int = 5000
    private val LOCATION_PERMISSION_REQUEST_CODE = 1001

    // Replace with your actual Google Places API key
    private val apiKey = "YOUR_API_KEY_HERE"

    private val cuisines = listOf(
        "Italian",
        "Chinese",
        "Japanese",
        "Mexican",
        "Indian",
        "Thai",
        "American",
        "French",
        "Mediterranean",
        "Korean",
        "Vietnamese",
        "Greek",
        "Spanish",
        "Middle Eastern",
        "BBQ",
        "Seafood",
        "Vegetarian",
        "Pizza",
        "Sushi",
        "Burgers"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        cuisineSpinner = findViewById(R.id.cuisineSpinner)
        radiusSlider = findViewById(R.id.radiusSlider)
        radiusValueTextView = findViewById(R.id.radiusValueTextView)
        findRestaurantsButton = findViewById(R.id.findRestaurantsButton)
        progressBar = findViewById(R.id.progressBar)

        setupCuisineSpinner()
        setupRadiusSlider()

        findRestaurantsButton.setOnClickListener {
            if (checkLocationPermission()) {
                searchRestaurants()
            } else {
                requestLocationPermission()
            }
        }
    }

    private fun setupCuisineSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cuisines)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        cuisineSpinner.adapter = adapter
    }

    private fun setupRadiusSlider() {
        radiusSlider.addOnChangeListener { slider, value, fromUser ->
            selectedRadius = value.toInt()
            val distanceInKm = value / 1000
            radiusValueTextView.text = String.format("%.1f km", distanceInKm)
        }
    }

    private fun checkLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestLocationPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ),
            LOCATION_PERMISSION_REQUEST_CODE
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                searchRestaurants()
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.location_permission_required),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun searchRestaurants() {
        if (!checkLocationPermission()) {
            return
        }

        showLoading(true)

        val cancellationTokenSource = CancellationTokenSource()

        fusedLocationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            cancellationTokenSource.token
        ).addOnSuccessListener { location: Location? ->
            if (location != null) {
                val selectedCuisine = cuisineSpinner.selectedItem.toString()
                fetchRestaurants(location.latitude, location.longitude, selectedCuisine)
            } else {
                showLoading(false)
                Toast.makeText(
                    this,
                    getString(R.string.enable_location),
                    Toast.LENGTH_LONG
                ).show()
            }
        }.addOnFailureListener { exception ->
            showLoading(false)
            Toast.makeText(
                this,
                "${getString(R.string.error_occurred)}: ${exception.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun fetchRestaurants(latitude: Double, longitude: Double, cuisine: String) {
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val placesService = PlacesApiService(apiKey)
                val restaurants = placesService.searchRestaurants(latitude, longitude, cuisine, selectedRadius)

                showLoading(false)

                if (restaurants.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        getString(R.string.no_restaurants_found),
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    val intent = Intent(this@MainActivity, RestaurantListActivity::class.java)
                    intent.putExtra("restaurants", ArrayList(restaurants))
                    intent.putExtra("cuisine", cuisine)
                    intent.putExtra("latitude", latitude)
                    intent.putExtra("longitude", longitude)
                    startActivity(intent)
                }
            } catch (e: Exception) {
                showLoading(false)
                Toast.makeText(
                    this@MainActivity,
                    "${getString(R.string.error_occurred)}: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
        findRestaurantsButton.isEnabled = !show
    }
}
