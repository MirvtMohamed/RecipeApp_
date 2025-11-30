package com.example.recipeapp.search.view

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.ContextThemeWrapper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.airbnb.lottie.LottieAnimationView
import com.example.recipeapp.R
import com.example.recipeapp.base.network.APIClient
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.base.parce_data.Data
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSourceImp
import com.example.recipeapp.home.view.HomeFragment.Companion.userEmail
import com.example.recipeapp.meal_details.view.MealDetailsFragmentDirections
import com.example.recipeapp.search.adapters.OnMealInteractionListener
import com.example.recipeapp.search.adapters.SearchRecyclerViewAdapter
import com.example.recipeapp.search.repo.SearchRepositoryImpl
import com.example.recipeapp.search.viewModels.SearchViewModel
import com.example.recipeapp.search.viewModels.SearchViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class SearchFragment : Fragment(), OnMealInteractionListener {
    private lateinit var favMealsList: List<FavouriteUserMeal>
    private lateinit var cache: MutableMap<String, List<Meal>>
    private lateinit var mealsList: List<Meal>
    private var isExpanded = false

    private lateinit var notFoundAnimation: LottieAnimationView
    private lateinit var recAdapter: SearchRecyclerViewAdapter
    private lateinit var searchViewModel: SearchViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var lastItemCached: String
    private lateinit var searchEditText: EditText
    private lateinit var progressBar: ProgressBar
    private lateinit var searchIcon: ImageView

    @SuppressLint("NotifyDataSetChanged")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        recyclerView = view.findViewById(R.id.mealRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(view.context)
        searchEditText = view.findViewById(R.id.searchEditText)
        notFoundAnimation = view.findViewById(R.id.not_found_animation)
        searchIcon = view.findViewById(R.id.icon)
        progressBar = view.findViewById(R.id.progressBar)

        mealsList = mutableListOf()
        favMealsList = mutableListOf()
        cache = mutableMapOf(
            "" to mutableListOf()
        )

        searchViewModel = ViewModelProvider(
            this, SearchViewModelFactory(
                searchRepository = SearchRepositoryImpl(
                    remoteDataSource = APIClient,
                    favLocalDataSource = FavLocalDataSourceImp(view.context)
                )
            )
        )[SearchViewModel::class.java]

        recAdapter =
            SearchRecyclerViewAdapter(view.context, mealsList, favMealsList, this)
        recyclerView.adapter = recAdapter

        searchViewModel.myResponse.observe(viewLifecycleOwner) { response ->
            mealsList = response?.meals ?: mutableListOf()
            val query = searchEditText.text.toString()

            if (cache.size == 10) {
                cache.remove(lastItemCached)
            }
            cache[query] = mealsList
            lastItemCached = query

            if (mealsList.isNotEmpty()) {
                closeNotFoundAnimation()
                recAdapter.updateMeals(mealsList)
            } else {
                startNotFoundAnimation()
            }
        }

        searchViewModel.getAllFavouriteMeal(userEmail)
        searchViewModel.favMealsList.observe(viewLifecycleOwner) { response ->
            favMealsList = response ?: mutableListOf()
            recAdapter.updateFavMeals(favMealsList)
        }

        searchIcon.setOnClickListener {
            toggleSearchBar()
        }

        searchEditText.doOnTextChanged { text, _, _, _ ->
            progressBar.visibility = View.VISIBLE
            if (!cache.containsKey(text.toString())) {
                searchViewModel.searchForMeal(text.toString())
            } else {
                mealsList = cache[text.toString()]!!
                if (mealsList.isEmpty() && text.toString().isNotEmpty()) {
                    startNotFoundAnimation()
                } else {
                    closeNotFoundAnimation()
                    recAdapter.updateMeals(mealsList)
                }
            }
            progressBar.visibility = View.GONE
        }

        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    AlertDialog.Builder(requireContext())
                        .setMessage("Do you really want to exit?")
                        .setPositiveButton("Yes") { _, _ ->
                            requireActivity().finishAffinity()
                        }
                        .setNegativeButton("No") { dialog, _ ->
                            dialog.dismiss()
                        }
                        .create()
                        .show()
                }
            }
        )
        return view
    }

    private fun startNotFoundAnimation() {
        recyclerView.visibility = View.GONE
        notFoundAnimation.visibility = View.VISIBLE
        notFoundAnimation.playAnimation()
    }

    private fun closeNotFoundAnimation() {
        recyclerView.visibility = View.VISIBLE
        notFoundAnimation.visibility = View.GONE
    }

    private fun toggleSearchBar() {
        if (isExpanded) {
            collapseSearchBar()
        } else {
            expandSearchBar()
        }
    }

    private fun expandSearchBar() {
        searchEditText.visibility = View.VISIBLE
        searchEditText.alpha = 0f

        val animator = ValueAnimator.ofFloat(0f, 1f)
        animator.addUpdateListener { animation ->
            val value = animation.animatedValue as Float
            searchEditText.alpha = value
            searchIcon.setImageResource(R.drawable.baseline_close_24)
        }
        animator.duration = 300
        animator.interpolator = AccelerateDecelerateInterpolator()
        animator.start()

        isExpanded = true

    }

    private fun collapseSearchBar() {
        val animator = ValueAnimator.ofFloat(1f, 0f)
        animator.addUpdateListener { animation ->
            val value = animation.animatedValue as Float
            searchEditText.alpha = value
            if (value == 0f) {
                searchEditText.visibility = View.INVISIBLE
            }
            searchIcon.setImageResource(R.drawable.baseline_search_24)
            val text = ""
            searchEditText.setText(text)
        }
        animator.duration = 300
        animator.interpolator = AccelerateDecelerateInterpolator()
        animator.start()

        isExpanded = false
    }

    override fun onFavIconClicked(
        favouriteUserMeal: FavouriteUserMeal, isFav: Boolean
    ) {
        if (isFav) {
            val builder = MaterialAlertDialogBuilder(
                ContextThemeWrapper(
                    requireContext(),
                    R.style.Theme_RecipeApp
                )
            )
                .setTitle("Remove from favorites?")
                .setMessage("Are you sure you want to remove this item from your favorites?")
                .setPositiveButton("Yes") { dialog, _ ->
                    searchViewModel.deleteFavouriteMeal(favouriteUserMeal)
                    Toast.makeText(context, "Removed from favorites", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }
                .setNegativeButton("No") { dialog, _ ->
                    dialog.dismiss()
                }
            builder.show()
        } else {
            searchViewModel.insertFavouriteMeal(favouriteUserMeal)
            Toast.makeText(context, "Added to favorites", Toast.LENGTH_SHORT).show()
        }
    }

    override fun navigateToDetails(meal: Meal) {
        val data = Data(
            userEmail, meal.idMeal, meal.strMeal, meal.strArea,
            meal.strCategory, meal.strMealThumb, meal.strInstructions, meal.strYoutube
        )

        val action = MealDetailsFragmentDirections.actionGlobalMealDetailsFragment(data)
        findNavController().navigate(action)
    }
}