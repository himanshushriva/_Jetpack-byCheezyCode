package com.example.databinding.with_viewmodel_and_livedata

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _quoteLiveDataObject = MutableLiveData<String>("What you give is what you get.")
    val quoteLiveData: LiveData<String> = _quoteLiveDataObject

    fun updateQuote() {
        _quoteLiveDataObject.value = "You will see it when you believe it."
    }
}