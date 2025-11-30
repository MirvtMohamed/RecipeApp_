package com.example.recipeapp.authentication.signup.view

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.recipeapp.R
import com.example.recipeapp.authentication.signup.signupViewModel.SignupViewModel
import com.example.recipeapp.authentication.signup.signupViewModel.SignupViewModelFactory
import com.example.recipeapp.base.database.User
import com.example.recipeapp.base.database.localDataSource.LocalDataSource
import com.example.recipeapp.base.database.localDataSource.LocalDataSourceImp
import com.example.recipeapp.base.database.repo.UserRepoImp
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText

class SignupFragment : Fragment() {

    companion object {
        const val SHARED_PREFS = "shared_prefs"
        const val EMAIL_KEY = "email_key"
        const val LOGGEDIN_KEY = "isLoggedIn"
    }

    private lateinit var editor: SharedPreferences.Editor
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var email: TextInputEditText
    private lateinit var password: TextInputEditText
    private lateinit var username: TextInputEditText
    private lateinit var signupbtn: Button
    private lateinit var signUpViewModel: SignupViewModel
    private lateinit var loginbtn: Button
    private lateinit var navController: androidx.navigation.NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_signup, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize NavController
        navController = findNavController()

        // Initialize ViewModel
        val localDataSource: LocalDataSource = LocalDataSourceImp(requireContext())
        val userRepo = UserRepoImp(localDataSource)
        val userViewModelFactory = SignupViewModelFactory(userRepo)
        signUpViewModel = ViewModelProvider(this, userViewModelFactory)[SignupViewModel::class.java]

        // Find views by ID
        username = view.findViewById(R.id.editTextUsername)
        email = view.findViewById(R.id.editTextEmail)
        password = view.findViewById(R.id.editTextPassword)
        signupbtn = view.findViewById(R.id.Signup)
        loginbtn = view.findViewById(R.id.signinbtn)

        // Observe isUserExists LiveData
        signUpViewModel.isUserExists.observe(viewLifecycleOwner) { exists ->
            if (exists) {
                showAlertDialog(
                    "The Account Is Signed In",
                    "That email address already exists."
                )
            } else {
                val isLogged = validateAndSignUp(
                    email.text.toString(),
                    username.text.toString(),
                    password.text.toString()
                )
                if (isLogged) {
                    saveEmailToSharedPrefs(email.text.toString())
                    Toast.makeText(requireActivity(), "Sign up Successfully", Toast.LENGTH_SHORT).show()
                    navController.navigate(R.id.action_global_recipeActivity)
                    requireActivity().finish()
                }
            }
        }

        // Set click listeners
        signupbtn.setOnClickListener {
            if (email.text.toString().isEmpty() || password.text.toString()
                    .isEmpty() || username.text.toString().isEmpty()
            ) {
                showAlertDialog("Wrong Input", "Fill all fields please.")
            } else {
                signUpViewModel.isUserExist(email.text.toString())
            }
        }

        loginbtn.setOnClickListener {
            navController.popBackStack()
            navController.navigate(R.id.action_global_loginFragment)
        }
    }

    private fun saveEmailToSharedPrefs(email: String) {
        sharedPreferences =
            requireActivity().getSharedPreferences(SHARED_PREFS, Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()
        editor.putString(EMAIL_KEY, email)
        editor.putBoolean(LOGGEDIN_KEY, true)
        editor.apply()
    }

    private fun showAlertDialog(title: String, message: String) {
        MaterialAlertDialogBuilder(requireActivity()).setTitle(title).setMessage(message)
            .setPositiveButton("Ok", null).show()
    }

    private fun validateAndSignUp(email: String, username: String, password: String): Boolean {
        when {
            !signUpViewModel.isValidPassword(password) -> showAlertDialog(
                "Invalid Password",
                "The password must contain at least one uppercase letter, " +
                        "one lowercase letter, one digit, one special character, " +
                        "has no white spaces, and is at least 6 characters long."
            )

            !signUpViewModel.isValidEmail(email) -> showAlertDialog(
                "Invalid Email", "Check that the email you entered is a valid email."
            )

            else -> {
                signUpViewModel.addUser(
                    User(
                        userName = username, email = email, password = password
                    )
                )
                return true
            }
        }
        return false
    }
}