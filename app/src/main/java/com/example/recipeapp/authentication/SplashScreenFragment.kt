package com.example.recipeapp.authentication

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.recipeapp.R
import com.example.recipeapp.RecipeActivityDirections
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.EMAIL_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.LOGGEDIN_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.SHARED_PREFS
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashScreenFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_splash_screen, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val sharedPreferences =
            requireActivity().getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE)
        val isLoggedIn = sharedPreferences.getBoolean(LOGGEDIN_KEY, false)

        lifecycleScope.launch {
            if (AuthActivity.isLoggedout) {
                if (isLoggedIn) {
                    val userEmail = sharedPreferences.getString(EMAIL_KEY, "") ?: ""
                    val action = RecipeActivityDirections.actionGlobalRecipeActivity(userEmail)
                    findNavController().navigate(action)
                    requireActivity().finish()
                } else {
                    findNavController().navigate(
                        R.id.action_global_loginFragment,
                        null,
                        navOptions {
                            popUpTo(findNavController().graph.startDestinationId) {
                                inclusive = true
                            }
                        }
                    )
                }
            } else {
                delay(4200)
                if (isLoggedIn) {
                    val userEmail = sharedPreferences.getString(EMAIL_KEY, "") ?: ""
                    val action = RecipeActivityDirections.actionGlobalRecipeActivity(userEmail)
                    findNavController().navigate(action)
                    requireActivity().finish()
                } else {
                    findNavController().navigate(
                        R.id.action_global_loginFragment,
                        null,
                        navOptions {
                            popUpTo(findNavController().graph.startDestinationId) {
                                inclusive = true
                            }
                        }
                    )
                }
            }
        }
    }
}