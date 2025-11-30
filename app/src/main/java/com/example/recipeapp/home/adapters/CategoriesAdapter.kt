package com.example.recipeapp.home.adapters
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
import com.example.recipeapp.base.network.dto.Category


class CategoriesAdapter(
    private val context: Context,
    private var categories: List<Category>,
    private val listener: OnCategoryListener
) : RecyclerView.Adapter<CategoriesAdapter.ViewHolder>() {

    class ViewHolder(raw: View) : RecyclerView.ViewHolder(raw) {
        val title : TextView = raw.findViewById(R.id.categoryTitle)
        val description : TextView = raw.findViewById(R.id.categoryDescription)
        val image : ImageView = raw.findViewById(R.id.categoryImage)
        val card : CardView = raw.findViewById(R.id.categoryCardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.category, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return categories.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.title.text = categories[position].strCategory
        holder.description.text = categories[position].strCategoryDescription

        Glide.with(context).load(categories[position].strCategoryThumb)
            .apply(
                RequestOptions().error(R.drawable.baseline_broken_image_24)
                    .placeholder(R.drawable.baseline_downloading_24)
            )
            .into(holder.image)

        holder.card.setOnClickListener {
            listener.getMeals(categories[position].strCategory)
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateCategoryList(categories: List<Category>){
        this.categories = categories
        notifyDataSetChanged()
    }
}