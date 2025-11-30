package com.example.recipeapp.home.view

import android.annotation.SuppressLint
import android.content.Context.MODE_PRIVATE
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.recipeapp.R
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.EMAIL_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.SHARED_PREFS
import com.example.recipeapp.base.network.APIClient
import com.example.recipeapp.base.network.dto.Category
import com.example.recipeapp.base.network.dto.Meal
import com.example.recipeapp.base.network.repo.CategoryRepoImpl
import com.example.recipeapp.base.parce_data.Data
import com.example.recipeapp.common.connection.ConnectionViewModel
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSourceImp
import com.example.recipeapp.home.adapters.CategoriesAdapter
import com.example.recipeapp.home.adapters.OnCategoryListener
import com.example.recipeapp.home.adapters.OnMealInteractionListener
import com.example.recipeapp.home.adapters.PopularMealAdapter
import com.example.recipeapp.home.repo.MealRepositoryImpl
import com.example.recipeapp.home.viewmodel.HomeViewModel
import com.example.recipeapp.home.viewmodel.HomeViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeFragment : Fragment(), OnMealInteractionListener, OnCategoryListener {
    private lateinit var favMealsList: MutableList<FavouriteUserMeal>
    private lateinit var cache: MutableMap<String, List<Meal>>
    private lateinit var mealsList: MutableList<Meal>
    private lateinit var categoryList: List<Category>
    private lateinit var recyclerViewAllMeals: RecyclerView
    private lateinit var categoryRecyclerView: RecyclerView
    private lateinit var popularMealAdapter: PopularMealAdapter
    private lateinit var categoryAdapter: CategoriesAdapter
    private lateinit var homeViewModel: HomeViewModel
    private lateinit var cardViewTopMeal: CardView
    private lateinit var topMealTitle: TextView
    private lateinit var popularTitle: TextView
    private lateinit var topMealImage: ImageView
    private lateinit var topMealFavIcon: ImageButton
    private lateinit var progressBarRandomMeal: ProgressBar
    private lateinit var progressBarAllMeals: ProgressBar
    private lateinit var connectionViewModel: ConnectionViewModel
    private var isFavourite = false

    companion object {
        var userEmail = ""
    }


    @SuppressLint("NotifyDataSetChanged", "SetTextI18n")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        val homeViewModelFactory = HomeViewModelFactory(
            repository = MealRepositoryImpl(
                remoteDataSource = APIClient,
                favLocalDataSource = FavLocalDataSourceImp(view.context)
            ),
            categoryRepo = CategoryRepoImpl(
                remoteDataSource = APIClient,
            )
        )
        val sharedPreferences = requireActivity().getSharedPreferences(SHARED_PREFS, MODE_PRIVATE)
        userEmail = sharedPreferences.getString(EMAIL_KEY, "").toString()

        homeViewModel = ViewModelProvider(this, homeViewModelFactory)[HomeViewModel::class.java]

        cardViewTopMeal = view.findViewById(R.id.cardView_topMeal)
        topMealTitle = view.findViewById(R.id.top_meal_title)
        topMealImage = view.findViewById(R.id.top_meal_image)
        topMealFavIcon = view.findViewById(R.id.addtofavs_top)
        popularTitle = view.findViewById(R.id.textView_popularRecipes)

        recyclerViewAllMeals = view.findViewById(R.id.recyclerView_home)
        categoryRecyclerView = view.findViewById(R.id.recyclerView_categories)
        progressBarRandomMeal = view.findViewById(R.id.progressBar_randomMeal)
        progressBarAllMeals = view.findViewById(R.id.progressBar_allMeals)

        mealsList = mutableListOf()
        favMealsList = mutableListOf()
        categoryList = mutableListOf()
        cache = mutableMapOf()

        recyclerViewAllMeals.layoutManager =
            LinearLayoutManager(view.context, LinearLayoutManager.HORIZONTAL, false)

        popularMealAdapter =
            PopularMealAdapter(view.context, mealsList, favMealsList, lifecycleScope, this)

        recyclerViewAllMeals.adapter = popularMealAdapter

        progressBarRandomMeal.visibility = View.VISIBLE
        progressBarAllMeals.visibility = View.VISIBLE

        connectionViewModel = ViewModelProvider(this)[ConnectionViewModel::class.java]
        connectionViewModel.checkConnection()
        connectionViewModel.isConnected.observe(requireActivity()) { isConnection ->
            if (isConnection) {
                val randomCharString = getRandomLowercaseChar()
                homeViewModel.getMealsList(randomCharString)
                homeViewModel.getRandomMeal()
                homeViewModel.getAllFavouriteMeal(userEmail)
                homeViewModel.getAllCategories()
            }
        }

        categoryRecyclerView.layoutManager =
            LinearLayoutManager(view.context, LinearLayoutManager.HORIZONTAL, false)

        categoryAdapter = CategoriesAdapter(view.context, categoryList, this)
        categoryRecyclerView.adapter = categoryAdapter

        observeViewModel()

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

    private fun observeViewModel() {
        homeViewModel.mealList.observe(viewLifecycleOwner) { response ->
            mealsList.clear()
            mealsList.addAll(response ?: listOf())
            popularMealAdapter.updatePopularMeals(mealsList)
            progressBarAllMeals.visibility = View.GONE
            recyclerViewAllMeals.visibility = View.VISIBLE
        }

        homeViewModel.randomMealList.observe(viewLifecycleOwner) { response ->
            progressBarRandomMeal.visibility = View.GONE
            mealsList = response?.toMutableList() ?: mutableListOf()
            if (mealsList.isNotEmpty()) {
                val topMeal = mealsList[0]
                topMealTitle.text = topMeal.strMeal
                Glide.with(requireContext()).load(topMeal.strMealThumb)
                    .apply(
                        RequestOptions().error(R.drawable.baseline_broken_image_24)
                            .placeholder(R.drawable.baseline_downloading_24)
                    )
                    .into(topMealImage)

                val favouriteUserMeal = FavouriteUserMeal(userEmail, topMeal)

                isFavourite = favMealsList.contains(favouriteUserMeal)
                topMealFavIcon.setImageResource(
                    if (isFavourite) R.drawable.baseline_favorite_24
                    else R.drawable.baseline_favorite_border_24
                )

                topMealFavIcon.setOnClickListener {
                    lifecycleScope.launch {
                        isFavourite = favMealsList.contains(favouriteUserMeal)
                        val isRemoved = onFavIconClicked(favouriteUserMeal, isFavourite)

                        if (isFavourite) {
                            if (isRemoved) {
                                favMealsList.remove(favouriteUserMeal)
                                topMealFavIcon.setImageResource(R.drawable.baseline_favorite_border_24)
                            }
                        } else {
                            topMealFavIcon.setImageResource(R.drawable.baseline_favorite_24)
                            favMealsList.add(favouriteUserMeal)
                        }
                    }
                }
                cardViewTopMeal.setOnClickListener {
                    navigateToDetails(topMeal)
                }
            }
        }

        homeViewModel.favMealsList.observe(viewLifecycleOwner) { response ->
            favMealsList.clear()
            favMealsList.addAll(response ?: listOf())
        }

        homeViewModel.categoryList.observe(viewLifecycleOwner) { response ->
            categoryList = response
            categoryAdapter.updateCategoryList(categoryList)
        }

        homeViewModel.categoryMealList.observe(viewLifecycleOwner) { response ->
            homeViewModel.convertToMealList(response)
        }
    }

    override suspend fun onFavIconClicked(
        favouriteUserMeal: FavouriteUserMeal,
        isFav: Boolean
    ): Boolean {
        val completableDeferred = CompletableDeferred<Boolean>()

        withContext(Dispatchers.Main) {
            if (isFav) {
                val builder = MaterialAlertDialogBuilder(requireContext())
                    .setTitle("Remove from favorites?")
                    .setMessage("Are you sure you want to remove this item from your favorites?")
                    .setPositiveButton("Yes") { dialog, _ ->
                        homeViewModel.deleteFavouriteMeal(favouriteUserMeal)
                        Toast.makeText(context, "Removed from favorites", Toast.LENGTH_SHORT).show()
                        completableDeferred.complete(true)
                        dialog.dismiss()
                    }
                    .setNegativeButton("No") { dialog, _ ->
                        completableDeferred.complete(false)
                        dialog.dismiss()
                    }
                builder.show()
            } else {
                homeViewModel.insertFavouriteMeal(favouriteUserMeal)
                Toast.makeText(context, "Added to favorites", Toast.LENGTH_SHORT).show()
                completableDeferred.complete(false)
            }
        }
        return completableDeferred.await()
    }

    override fun navigateToDetails(meal: Meal) {
        val data = Data(
            userEmail, meal.idMeal, meal.strMeal, meal.strArea,
            meal.strCategory, meal.strMealThumb, meal.strInstructions, meal.strYoutube
        )

        val action = HomeFragmentDirections.actionGlobalMealDetailsFragment(data)
        findNavController().navigate(action)
    }

    private fun getRandomLowercaseChar(): String {
        val excludedChars = setOf('q', 'u', 'x', 'z')
        val availableChars = ('a'..'z').filter { it !in excludedChars }
        return availableChars.random().toString()
    }

    @SuppressLint("SetTextI18n")
    override fun getMeals(category: String) {
        progressBarAllMeals.visibility = View.VISIBLE
        recyclerViewAllMeals.visibility = View.GONE
        homeViewModel.getAllMealsByCategory(category)
        popularTitle.text = "$category Recipes"
    }
}