package com.example.quotesapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.quotesapp.databinding.ActivityMainBinding
import com.google.gson.GsonBuilder

//json data is from: https://type.fit/api/quotes

const val TAG: String = "MainActivity"

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var mainViewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //mainViewModel = ViewModelProvider(this, MainViewModelFactory(this@MainActivity))[MainViewModel::class.java]
        mainViewModel = ViewModelProvider(this, MainViewModelFactory(application/*applicationContext*/)).get(MainViewModel::class.java)

        setQuote(mainViewModel.getQuote())

        binding.tvRightArrow.setOnClickListener {
            setQuote(mainViewModel.nextQuote())
        }

        binding.tvLeftArrow.setOnClickListener {
            setQuote(mainViewModel.previousQuote())
        }

        binding.fabShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.setType("text/plain")
            intent.putExtra(Intent.EXTRA_TEXT, mainViewModel.getQuote().text)
            startActivity(intent)
        }

        //My approach for this app's logic
        /*showQuote()

        binding.tvRightArrow.setOnClickListener {
            mainViewModel.nextQuote()
            showQuote()
        }

        binding.tvLeftArrow.setOnClickListener {
            mainViewModel.previousQuote()
            showQuote()
        }*/

    }

    //My approach for this app's logic
    //Here, I've shown a toast for negative index (less than 0 index) or greater than lastIndex
    /*fun showQuote() {
        val quote = mainViewModel.getQuote()
        if (quote.text != binding.tvQuote.text && quote.author != binding.tvAuthor.text) {
            binding.tvQuote.text = quote.text
            binding.tvAuthor.text = quote.author
        } else {
            Toast.makeText(this, "No previous/next quote available!", Toast.LENGTH_SHORT).show()
        }
    }*/

    fun setQuote(quote: Quote) {
        binding.tvQuote.text = quote.text
        if (quote.author == null) {
            binding.tvAuthor.text = "Unknown"
        } else
            binding.tvAuthor.text = quote.author
    }
}