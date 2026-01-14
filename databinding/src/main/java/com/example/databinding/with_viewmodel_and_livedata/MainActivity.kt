package com.example.databinding.with_viewmodel_and_livedata

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.databinding.R
import com.example.databinding.databinding.ActivityMain2Binding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMain2Binding
    lateinit var mainViewModel: MainViewModel
    private val TAG = "String"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main2)

        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), object : OnApplyWindowInsetsListener{
            override fun onApplyWindowInsets(
                v: View,
                insets: WindowInsetsCompat
            ): WindowInsetsCompat {
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                return insets
            }

        })*/
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        })

        mainViewModel = ViewModelProvider(this).get(MainViewModel::class.java)

        //Observing LiveData
        mainViewModel.quoteLiveData.observe(this,) {
            //binding.quoteText.text = it           //This won't set the LiveData value (`it`) in the first time. Actually it sets the LiveData value in the first time but Data Binding in quoteText(`@{quote}`) will change the value.
            //Log.d(TAG, "onCreate1: ${binding.quoteText.text}")
            binding.quote = it                      //But setting the value directly into the Data Binding variable will set the LiveData value in the first launch.
            //Log.d(TAG, "onCreate2: ${binding.quoteText.text}")

            //setQuote()
        }

        binding.btnUpdate.setOnClickListener() {
            mainViewModel.updateQuote()
            //setQuote()        //No need to call setText() anymore thanks to LiveData with Data Binding
        }
    }

    /*private fun setQuote() {
        //binding.quoteText.text = mainViewModel.quoteLiveData.value
        //binding.quote = mainViewModel.quoteLiveData.value
    }*/
}