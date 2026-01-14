package com.example.livedata

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.get

class MainActivity : AppCompatActivity() {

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

        val tvFact: TextView = findViewById(R.id.tvFacts)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        //mainViewModel = ViewModelProvider(this).get(MainViewModel::class.java)
        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]

        //Log.d("TAG", "onCreate: ${mainViewModel.factsLiveData.value}")
        mainViewModel.factsLiveData.observe(this, /*Observer*/ {
            tvFact.text = it    // it == mainViewModel.factsLiveData.value
        })

        btnUpdate.setOnClickListener {
            mainViewModel.updateData()
        }
    }
}