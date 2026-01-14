package com.example.databinding.with_viewmodel_and_livedata2

import androidx.databinding.InverseMethod
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel2 : ViewModel() {

    //MutableLiveData should be private, but I'm using it in the layout file for two-way data binding, so for that I made it public.
    /*private*/ val _quoteLiveDataObject = MutableLiveData<String>("What you give is what you get.")

    //We cannot set value to LiveData, not even from xml layout file, so we set value from layout file to MutableLiveDataObject in two-way data binding.
    //@get:InverseMethod("quoteLiveData")
    val quoteLiveData: LiveData<String> = _quoteLiveDataObject
        //set(value) { }
        /*@InverseMethod("getQuoteLiveData")
        set(crossinline ) = crossinline.value*/

    fun updateQuote() {
        _quoteLiveDataObject.value = "You will see it when you believe it."
    }
}