package com.example.viewmodel

import androidx.lifecycle.ViewModel

class MainViewModel(initialValue: Int) : ViewModel() {

    //var counter = 0
    var counter = initialValue

    fun count(): Int {
        return ++counter
    }
}