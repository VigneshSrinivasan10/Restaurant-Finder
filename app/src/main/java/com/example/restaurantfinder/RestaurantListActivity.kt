package com.example.restaurantfinder

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RestaurantListActivity : AppCompatActivity() {

    private lateinit var restaurantsRecyclerView: RecyclerView
    private lateinit var emptyTextView: TextView
    private lateinit var headerTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_restaurant_list)

        restaurantsRecyclerView = findViewById(R.id.restaurantsRecyclerView)
        emptyTextView = findViewById(R.id.emptyTextView)
        headerTextView = findViewById(R.id.headerTextView)

        val restaurants = intent.getParcelableArrayListExtra<Restaurant>("restaurants") ?: emptyList()
        val cuisine = intent.getStringExtra("cuisine") ?: ""

        headerTextView.text = "Top $cuisine Restaurants"

        if (restaurants.isEmpty()) {
            restaurantsRecyclerView.visibility = View.GONE
            emptyTextView.visibility = View.VISIBLE
        } else {
            restaurantsRecyclerView.visibility = View.VISIBLE
            emptyTextView.visibility = View.GONE

            restaurantsRecyclerView.layoutManager = LinearLayoutManager(this)
            restaurantsRecyclerView.adapter = RestaurantAdapter(restaurants)
        }
    }
}
