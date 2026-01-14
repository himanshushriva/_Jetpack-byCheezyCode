package com.example.viewmodel

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    lateinit var tvCounter: TextView
    lateinit var btnCount: Button

    lateinit var mainViewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //If we will create an instance of MainViewModel class then it will be destroyed when this activity will be destroyed
        //mainViewModel = MainViewModel()
        //that is why we create ViewModel instance through ViewModelProvider


        //Creating ViewModel instance without an argument
        //mainViewModel = ViewModelProvider(this).get(MainViewModel::class.java)

        //Creating ViewModel instance with an argument
        mainViewModel = ViewModelProvider(this, MainViewModelFactory(10)).get(MainViewModel::class.java)

        tvCounter = findViewById(R.id.tvCounter)
        btnCount = findViewById(R.id.btnCount)


        //1st approach
        tvCounter.text = mainViewModel.counter.toString()

            //var counter = 0
        btnCount.setOnClickListener {
            //Without ViewModel
            /*counter++
            tvCounter.text = counter.toString()*/

            tvCounter.text = mainViewModel.count().toString()
        }


        //2nd approach
        /*setTextToTvCounter()

        btnCount.setOnClickListener {
            mainViewModel.count()
            setTextToTvCounter()
        }*/
    }

    fun setTextToTvCounter() {
        tvCounter.text = mainViewModel.counter.toString()
    }
}