package com.example.recipeapp.search.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.recipeapp.R
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.home.view.HomeFragment.Companion.userEmail

class SearchRecyclerViewAdapter(
    private val context: Context,
    private var meals: List<Meal>,
    private var favUserMeal: List<FavouriteUserMeal>,
    private val listener: OnMealInteractionListener
) : RecyclerView.Adapter<SearchRecyclerViewAdapter.ViewHolder>() {

    class ViewHolder(raw: View) : RecyclerView.ViewHolder(raw) {
        val title: TextView = raw.findViewById(R.id.title)
        val category: TextView = raw.findViewById(R.id.category)
        val area: TextView = raw.findViewById(R.id.area)
        val mealImage: ImageView = raw.findViewById(R.id.mealImage)
        val favIcon: ImageView = raw.findViewById(R.id.favIcon)
        val searchRecyclerViewCard: CardView = raw.findViewById(R.id.searchRecyclerViewCard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context).inflate(R.layout.raw_recycler_view_search, parent, false)
        )
    }

    override fun getItemCount(): Int {
        return meals.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title.text = meals[position].strMeal
        holder.category.text = meals[position].strCategory
        holder.area.text = meals[position].strArea
        Glide.with(context).load(meals[position].strMealThumb)
            .apply(
                RequestOptions().error(R.drawable.baseline_wifi_tethering_error_24)
                    .placeholder(R.drawable.baseline_downloading_24)
            ).into(holder.mealImage)

        val favouriteUserMeal = FavouriteUserMeal(userEmail, meals[position])
        var isFav = favUserMeal.contains(favouriteUserMeal)

        if (isFav) {
            holder.favIcon.setImageResource(R.drawable.baseline_favorite_24)
        } else {
            holder.favIcon.setImageResource(R.drawable.baseline_favorite_border_24)
        }

        holder.favIcon.setOnClickListener {
            isFav = favUserMeal.contains(favouriteUserMeal)
            listener.onFavIconClicked(favouriteUserMeal, isFav)
        }
        holder.searchRecyclerViewCard.setOnClickListener{
            val meal = meals[position]
            listener.navigateToDetails(meal)
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateMeals(newMeals: List<Meal>) {
        meals = newMeals
        notifyDataSetChanged()
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateFavMeals(newFavMeals: List<FavouriteUserMeal>) {
        favUserMeal = newFavMeals
        notifyDataSetChanged()
    }
}