package com.example.databinding.with_viewmodel_and_livedata2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.databinding.R
import com.example.databinding.databinding.ActivityMain3Binding
//import com.example.databinding.with_viewmodel_and_livedata.MainViewModel

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMain3Binding
    lateinit var mainViewModel2: MainViewModel2
    //private val viewModel: MainViewModel2 by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main3)

        mainViewModel2 = ViewModelProvider(this).get(MainViewModel2::class.java)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        /*mainViewModel.quoteLiveData.observe(this) {
            binding.quoteText.text = it
        }*/


        //Setting mainViewModel object of MainViewModel to mainViewModel variable(not object,
        // because we cannot create an instance of ViewModel in XML file) defined in layout file
        binding.mainViewModel2 = mainViewModel2
        // After this, mainViewModel variable can act like an object of MainViewModel class and can call its functions and properties in its layout file


        //setting lifecycleOwner to use LiveData in layout file of ActivityMain3Binding (lifecycleOwner is REQUIRED for LiveData updates)
        binding.lifecycleOwner = this


        //This is being done within layout file.
        /*binding.btnUpdate.setOnClickListener() {
            mainViewModel.updateQuote()
            //setQuote()        //No need to call setText() anymore thanks to DataBinding
        }*/
    }
}