package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras


class MainViewModelFactory(val counter: Int) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        //return super.create(modelClass)
        return MainViewModel(counter) as T
    }

    /*override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        //return super.create(modelClass, extras)      //this create function also calls above create function from ViewModelProvider.Factory interface
        return MainViewModel(counter) as T
    }*/
}