package com.example.recipeapp.favourite.view

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recipeapp.R
import com.example.recipeapp.base.parce_data.Data
import com.example.recipeapp.favourite.OnMealClickListener
import com.example.recipeapp.favourite.adapter.FavouriteMealAdapter
import com.example.recipeapp.favourite.database.FavouriteUserMeal
import com.example.recipeapp.favourite.database.localDataSource.FavLocalDataSourceImp
import com.example.recipeapp.favourite.database.repo.FavouriteRepositoryImp
import com.example.recipeapp.favourite.viewModel.FavouriteViewModelFactory
import com.example.recipeapp.favourite.viewModel.favMealViewModel
import com.example.recipeapp.home.view.HomeFragment.Companion.userEmail
import com.example.recipeapp.meal_details.view.MealDetailsFragmentDirections

class FavouriteFragment : Fragment(), OnMealClickListener {
    private val viewModel: favMealViewModel by viewModels {
        FavouriteViewModelFactory(FavouriteRepositoryImp(FavLocalDataSourceImp(requireContext())))
    }
    private lateinit var favouriteMealAdapter: FavouriteMealAdapter
    private lateinit var favMealList: List<FavouriteUserMeal>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_favourite, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getFavouriteMeals(userEmail)

        favMealList = mutableListOf()
        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler)

        favouriteMealAdapter = FavouriteMealAdapter(favMealList, this)
        recyclerView.adapter = favouriteMealAdapter
        recyclerView.layoutManager = LinearLayoutManager(context)


        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            @SuppressLint("NotifyDataSetChanged")
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val favMeal = favMealList[viewHolder.adapterPosition]
                showDialog(favMeal)
                favouriteMealAdapter.notifyDataSetChanged()
            }
        }).attachToRecyclerView(recyclerView)


        viewModel.favMeals.observe(viewLifecycleOwner) { meals ->
            val noMeals: TextView = view.findViewById(R.id.NoMeals)
            favMealList = meals

            if (favMealList.isNotEmpty()) {
                favouriteMealAdapter.setMeals(favMealList)
            } else {
                favouriteMealAdapter.setMeals(favMealList)
                noMeals.visibility = View.VISIBLE
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    AlertDialog.Builder(requireContext())
                        .setMessage("Do you really want to exit?")
                        .setPositiveButton("Yes") { _, _ ->
                            requireActivity().finish()
                        }
                        .setNegativeButton("No") { dialog, _ ->
                            dialog.dismiss()
                        }
                        .create()
                        .show()
                }
            }
        )
    }

    private fun showDialog(favMeal: FavouriteUserMeal) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Delete Favourite Recipe")
        builder.setMessage("Are You Want To Delete This Recipe ?")
        builder.setPositiveButton("Yes") { dialog, _ ->
            viewModel.deleteFavouriteMeal(favMeal)
            dialog.dismiss()
        }
        builder.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }
        builder.show()
    }

    override fun onMealClick(favMeal: FavouriteUserMeal) {
        showDialog(favMeal)
    }

    override fun navigateFromFavToDetails(favMeal: FavouriteUserMeal) {
        val data = Data(
            userEmail, favMeal.mealId, favMeal.title, favMeal.area,
            favMeal.category, favMeal.image, favMeal.instructions, favMeal.strYoutube
        )
        val action = MealDetailsFragmentDirections.actionGlobalMealDetailsFragment(data)
        findNavController().navigate(action)
    }
}