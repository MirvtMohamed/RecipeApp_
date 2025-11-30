package com.example.recipeapp.authentication.login.view

import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.recipeapp.authentication.login.LoginViewModel.ViewModelLogin
import com.example.recipeapp.authentication.login.LoginViewModel.ViewModelLoginFactory
import com.example.recipeapp.R
import com.example.recipeapp.authentication.AuthActivity
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.EMAIL_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.LOGGEDIN_KEY
import com.example.recipeapp.authentication.signup.view.SignupFragment.Companion.SHARED_PREFS
import com.example.recipeapp.base.database.User
import com.example.recipeapp.base.database.localDataSource.LocalDataSource
import com.example.recipeapp.base.database.localDataSource.LocalDataSourceImp
import com.example.recipeapp.base.database.repo.UserRepoImp
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val email = view.findViewById<TextInputEditText>(R.id.editText)
        val password = view.findViewById<TextInputEditText>(R.id.editTextPassword)
        val login = view.findViewById<Button>(R.id.loginbtn)
        val register = view.findViewById<Button>(R.id.button)

        lateinit var sharedPreferences : SharedPreferences


        // Initialize your LocalDataSource
        val localDataSource: LocalDataSource = LocalDataSourceImp(view.context)

        // Initialize your UserRepoImp with the LocalDataSource
        val userRepo = UserRepoImp(localDataSource)

        // Use the ViewModelProvider.Factory to create an instance of ViewModelLogin
        val viewModelLogin: ViewModelLogin by viewModels {
            ViewModelLoginFactory(userRepo, requireActivity())
        }

        login.setOnClickListener {
            lifecycleScope.launch(Dispatchers.IO) {

                viewModelLogin.login(email.text.toString(), password.text.toString())
            }
        }
        register.setOnClickListener{
            findNavController().popBackStack()
            findNavController().navigate(R.id.action_global_signupFragment)
        }
        lifecycleScope.launch(Dispatchers.Main) {
            viewModelLogin.userLiveDate.observe(viewLifecycleOwner , Observer<User> { newData->

                sharedPreferences = requireActivity().getSharedPreferences(SHARED_PREFS, MODE_PRIVATE)
                val editor = sharedPreferences.edit()
                editor.putString(EMAIL_KEY, newData.email)
                editor.putBoolean(LOGGEDIN_KEY, true)
                editor.apply()
                //

                Toast.makeText(context, "Log in Successfully", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_global_recipeActivity)
                requireActivity().finish()
            })
        }

    }

}