package com.example.recipeapp

import android.content.SharedPreferences
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.recipeapp.authentication.AuthActivity.Companion.isLoggedout
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.EMAIL_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.LOGGEDIN_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.SHARED_PREFS
import com.example.recipeapp.common.connection.ConnectionViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class RecipeActivity : AppCompatActivity() {

    private lateinit var navController: NavController
    private lateinit var bottomNav: BottomNavigationView
    private lateinit var toolbar: Toolbar
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var connectionViewModel: ConnectionViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe)

        toolbar = findViewById(R.id.topbar)
        setSupportActionBar(toolbar)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        bottomNav = findViewById(R.id.bottomNav)
        bottomNav.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.mealDetailsFragment, R.id.aboutFragment -> {
                    bottomNav.visibility = View.GONE
                    toolbar.visibility = View.GONE
                }
                else -> {
                    bottomNav.visibility = View.VISIBLE
                    toolbar.visibility = View.VISIBLE
                }
            }
        }

        connectionViewModel = ViewModelProvider(this)[ConnectionViewModel::class.java]
        connectionViewModel.connectionLiveData.observe(this){isConnected ->
            if (isConnected) {
                bottomNav.menu.findItem(R.id.itHome).isVisible = true
                bottomNav.menu.findItem(R.id.itSearch).isVisible = true
                bottomNav.selectedItemId = R.id.itHome
                findNavController(R.id.nav_host_fragment).popBackStack()
                findNavController(R.id.nav_host_fragment).navigate(R.id.homeFragment)
                Toast.makeText(this, "Connected", Toast.LENGTH_SHORT).show()
            } else {
                bottomNav.menu.findItem(R.id.itHome).isVisible = false
                bottomNav.menu.findItem(R.id.itSearch).isVisible = false
                bottomNav.selectedItemId = R.id.itFavorites
                findNavController(R.id.nav_host_fragment).popBackStack()
                findNavController(R.id.nav_host_fragment).navigate(R.id.favouriteFragment)
                Toast.makeText(this, "No internet connection, You are on offline mode.", Toast.LENGTH_SHORT).show()
            }
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.itHome -> {
                    if (navController.currentDestination?.id != R.id.homeFragment) {
                        toolbar.title = "Home"
                        findNavController(R.id.nav_host_fragment).popBackStack()
                        navController.navigate(R.id.homeFragment)
                    }
                    true
                }
                R.id.itSearch -> {
                    if (navController.currentDestination?.id != R.id.searchFragment) {
                        toolbar.title = "Search"
                        findNavController(R.id.nav_host_fragment).popBackStack()
                        navController.navigate(R.id.searchFragment)
                    }
                    true
                }
                R.id.itFavorites -> {
                    if (navController.currentDestination?.id != R.id.favouriteFragment) {
                        toolbar.title = "Favourites"
                        findNavController(R.id.nav_host_fragment).popBackStack()
                        navController.navigate(R.id.favouriteFragment)
                    }
                    true
                }
                else -> false
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.signOut_item -> {
                val builder = MaterialAlertDialogBuilder(this)
                    .setTitle("Sign Out")
                    .setMessage("Are you sure you want to sign out?")
                    .setPositiveButton("Yes") { dialog, _ ->
                        sharedPreferences = getSharedPreferences(SHARED_PREFS, MODE_PRIVATE)
                        val editor = sharedPreferences.edit()
                        editor.remove(EMAIL_KEY)
                        editor.putBoolean(LOGGEDIN_KEY, false)
                        isLoggedout = true
                        editor.apply()
                        findNavController(R.id.nav_host_fragment).navigate(R.id.action_global_authActivity)
                        finish()
                        dialog.dismiss()
                    }
                    .setNegativeButton("No") { dialog, _ ->
                        dialog.dismiss()
                    }
                builder.show()
                true

            }
            R.id.item_about -> {
                navController.navigate(R.id.action_global_aboutFragment)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}
