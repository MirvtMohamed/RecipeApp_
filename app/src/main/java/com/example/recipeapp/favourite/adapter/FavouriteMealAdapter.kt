package com.example.recipeapp.favourite.adapter

import android.annotation.SuppressLint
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
import com.example.recipeapp.favourite.OnMealClickListener
import com.example.recipeapp.favourite.database.FavouriteUserMeal

class FavouriteMealAdapter(
    private var favouriteMeals: List<FavouriteUserMeal>, private val listener: OnMealClickListener
) : RecyclerView.Adapter<FavouriteMealAdapter.FavouriteMealViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavouriteMealViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.single_row, parent, false)
        return FavouriteMealViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavouriteMealViewHolder, position: Int) {
        holder.title.text = favouriteMeals[position].title
        holder.category.text = favouriteMeals[position].category
        holder.area.text = favouriteMeals[position].area
        holder.image.let {
            Glide.with(holder.itemView.context).load(favouriteMeals[position].image).apply(
                RequestOptions()
                    .placeholder(R.drawable.def)
                    .error(R.drawable.error)
            ).into(it)
        }
        holder.favCard.setOnClickListener {
            listener.navigateFromFavToDetails(favouriteMeals[position])
        }

        holder.favImage.setOnClickListener {
            listener.onMealClick(favouriteMeals[position])
        }
    }

    override fun getItemCount(): Int = favouriteMeals.size

    @SuppressLint("NotifyDataSetChanged")
    fun setMeals(meals: List<FavouriteUserMeal>) {
        favouriteMeals = meals
        notifyDataSetChanged()
    }

    class FavouriteMealViewHolder(row: View) : RecyclerView.ViewHolder(row) {
        val title: TextView = row.findViewById(R.id.title)
        val category: TextView = row.findViewById(R.id.category)
        val area: TextView = row.findViewById(R.id.area)
        val image: ImageView = row.findViewById(R.id.mealImage)
        val favImage: ImageView = row.findViewById(R.id.favIcon)
        val favCard: CardView = row.findViewById(R.id.favCard)
    }
}