package com.example.recipeapp.common.connection

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class ConnectionViewModel(application: Application) : AndroidViewModel(application) {
    val connectionLiveData = ConnectionLiveData(application)

    private val _isConnected = MutableLiveData<Boolean>()
    val isConnected: LiveData<Boolean> = _isConnected

    fun checkConnection(){
        _isConnected.postValue(connectionLiveData.isConnected())
    }

}