package com.example.livedata

import androidx.lifecycle.ComputableLiveData
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    //val liveData: ComputableLiveData
    private var num = 1
    var factsLiveDataObject/*:  MutableLiveData<String>*/ = MutableLiveData<String>("Fact $num")
    val factsLiveData: LiveData<String> = factsLiveDataObject
    val liveDataObj /*: LiveData<String>*/ = object : LiveData<String>() { }    //object of an abstract class

    fun updateData() {
        factsLiveDataObject.value = "Fact ${++num}"
    }
}