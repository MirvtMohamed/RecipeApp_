package com.example.recipeapp.authentication.login.LoginViewModel

import android.content.Context
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.base.database.User
import com.example.recipeapp.base.database.repo.UserRepoImp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ViewModelLogin(val repo : UserRepoImp, val context: Context ) : ViewModel() {

    val userMutableLiveData = MutableLiveData<User>()

    val userLiveDate : LiveData<User>
        get() = userMutableLiveData

    fun showDialog(){
        val builder = AlertDialog.Builder(context)
        builder.setTitle("Login")
        builder.setMessage("Wrong Email or Password")
        builder.setPositiveButton("Try Again") { dialog, which ->
            dialog.dismiss()
        }
        builder.show()
    }
    suspend fun login(email : String , password : String){
        if(!repo.isUserExist(email)){
            viewModelScope.launch (Dispatchers.Main) {
                showDialog()
            }
        }
        else{
            val user = repo.getUser(email)
            if(password != user.password){
                viewModelScope.launch (Dispatchers.Main) {
                    showDialog()
                }
            }
            else{
                viewModelScope.launch (Dispatchers.Main){
                    userMutableLiveData.value = user

                }
            }
        }
    }
}