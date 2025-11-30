package com.example.recipeapp.home.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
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
import com.example.recipeapp.search.view.SearchFragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class PopularMealAdapter(
    private val context: Context,
    private var meals: List<Meal>,
    private var favUserMeal: List<FavouriteUserMeal>,
    private val coroutineScope: CoroutineScope,
    private val listener: OnMealInteractionListener
) : RecyclerView.Adapter<PopularMealAdapter.ViewHolder>() {

    class ViewHolder(raw: View) : RecyclerView.ViewHolder(raw) {
        val title: TextView = raw.findViewById(R.id.meal_title)
        val mealImage: ImageView = raw.findViewById(R.id.meal_image)
        val favIcon: ImageButton = raw.findViewById(R.id.addtofavs_h)
        val homeRecyclerViewCard: CardView = raw.findViewById(R.id.meals_cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.most_popular_card, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return meals.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val meal = meals[position]
        holder.title.text = meal.strMeal
        Glide.with(context).load(meal.strMealThumb)
            .apply(
                RequestOptions().error(R.drawable.baseline_broken_image_24)
                    .placeholder(R.drawable.baseline_downloading_24)
            )
            .into(holder.mealImage)

        val favouriteUserMeal = FavouriteUserMeal(
            userEmail, meal.idMeal, meal.strMeal, meal.strArea,
            meal.strCategory, meal.strMealThumb, meal.strInstructions, meal.strYoutube
        )
        var isFav = favUserMeal.contains(favouriteUserMeal)
        holder.favIcon.setImageResource(if (isFav) R.drawable.baseline_favorite_24 else R.drawable.baseline_favorite_border_24)

        holder.favIcon.setOnClickListener {
            coroutineScope.launch {
                isFav = favUserMeal.contains(favouriteUserMeal)
                val isRemoved = listener.onFavIconClicked(favouriteUserMeal, isFav)

                if (isRemoved) {
                    (favUserMeal as MutableList<FavouriteUserMeal>).remove(favouriteUserMeal)
                    holder.favIcon.setImageResource(R.drawable.baseline_favorite_border_24)
                } else {
                    holder.favIcon.setImageResource(R.drawable.baseline_favorite_24)
                    (favUserMeal as MutableList<FavouriteUserMeal>).add(favouriteUserMeal)
                }
                notifyItemChanged(position) // Notify adapter about the item change
            }
        }
        holder.homeRecyclerViewCard.setOnClickListener {
            listener.navigateToDetails(meals[position])
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updatePopularMeals(newMeals: List<Meal>) {
        meals = newMeals
        notifyDataSetChanged()
    }
}
