package com.example.restaurantfinder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RestaurantAdapter(private val restaurants: List<Restaurant>) :
    RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder>() {

    class RestaurantViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.restaurantNameTextView)
        val addressTextView: TextView = itemView.findViewById(R.id.restaurantAddressTextView)
        val ratingTextView: TextView = itemView.findViewById(R.id.restaurantRatingTextView)
        val reviewsTextView: TextView = itemView.findViewById(R.id.restaurantReviewsTextView)
        val statusTextView: TextView = itemView.findViewById(R.id.restaurantStatusTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestaurantViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_restaurant, parent, false)
        return RestaurantViewHolder(view)
    }

    override fun onBindViewHolder(holder: RestaurantViewHolder, position: Int) {
        val restaurant = restaurants[position]
        holder.nameTextView.text = restaurant.name
        holder.addressTextView.text = restaurant.address
        holder.ratingTextView.text = String.format("%.1f", restaurant.rating)
        holder.reviewsTextView.text = "(${restaurant.userRatingsTotal} reviews)"

        val statusText = when (restaurant.isOpenNow) {
            true -> "Open now"
            false -> "Closed"
            null -> "Hours not available"
        }
        holder.statusTextView.text = statusText
    }

    override fun getItemCount(): Int = restaurants.size
}
