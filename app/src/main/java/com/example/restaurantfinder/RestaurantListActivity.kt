package com.example.restaurantfinder

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RestaurantListActivity : AppCompatActivity() {

    private lateinit var restaurantsRecyclerView: RecyclerView
    private lateinit var emptyTextView: TextView
    private lateinit var headerTextView: TextView
    private lateinit var viewOnMapButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_restaurant_list)

        restaurantsRecyclerView = findViewById(R.id.restaurantsRecyclerView)
        emptyTextView = findViewById(R.id.emptyTextView)
        headerTextView = findViewById(R.id.headerTextView)
        viewOnMapButton = findViewById(R.id.viewOnMapButton)

        val restaurants = intent.getParcelableArrayListExtra<Restaurant>("restaurants") ?: emptyList()
        val cuisine = intent.getStringExtra("cuisine") ?: ""
        val userLatitude = intent.getDoubleExtra("latitude", 0.0)
        val userLongitude = intent.getDoubleExtra("longitude", 0.0)

        headerTextView.text = "Top $cuisine Restaurants"

        if (restaurants.isEmpty()) {
            restaurantsRecyclerView.visibility = View.GONE
            emptyTextView.visibility = View.VISIBLE
            viewOnMapButton.visibility = View.GONE
        } else {
            restaurantsRecyclerView.visibility = View.VISIBLE
            emptyTextView.visibility = View.GONE
            viewOnMapButton.visibility = View.VISIBLE

            restaurantsRecyclerView.layoutManager = LinearLayoutManager(this)
            restaurantsRecyclerView.adapter = RestaurantAdapter(restaurants)

            viewOnMapButton.setOnClickListener {
                val intent = Intent(this, MapActivity::class.java)
                intent.putParcelableArrayListExtra("restaurants", ArrayList(restaurants))
                intent.putExtra("latitude", userLatitude)
                intent.putExtra("longitude", userLongitude)
                startActivity(intent)
            }
        }
    }
}
