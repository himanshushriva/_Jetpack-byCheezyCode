package com.example.quotesapp

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.gson.Gson

class MainViewModel(val context: Context/*Application*/) : ViewModel() {

    //We can use list instead of array
    /*val quoteList: List<Quote> = emptyList()
    val quoteList: List<Quote> = listOf()
    val quoteList = listOf<Quote>()*/

    private var quoteList: Array<Quote> = emptyArray()
    private var currentIndex = 0
    private val quoteListSize: Int

    init {
        quoteList = loadQuotesFromAssets()
        quoteListSize = quoteList.size  //Calculating quoteList.size every time could be expensive.
    }

    private fun loadQuotesFromAssets(): Array<Quote> {
        val inputStream = context.assets.open("quotes.json"/*"new_quotes_file.json"*/)
        val size = inputStream.available()
        val buffer = ByteArray(size)
        /*val buffer = ByteArray(
            size, {
        }
        )*/
        inputStream.read(buffer)
        inputStream.close()
        val json = String(buffer, Charsets.UTF_8)
        /*Log.d(TAG, "json.take(50): ${ json.take(50) }")
        Log.d(TAG, "loadQuotesFromAssets: $json")*/
        val gson = Gson()
        return gson.fromJson/*<Quote>*/(json, Array<Quote>::class.java)
    }

    fun getQuote() = quoteList[currentIndex]


    fun nextQuote(): Quote {
        //method 1
        /*currentIndex = if (currentIndex == quoteList.lastIndex) {
            0
        } else {
            ++currentIndex
        }*/

        //method 2
        /*++currentIndex
        if (currentIndex == quoteList.size) {
            currentIndex = 0
        }*/

        currentIndex = (currentIndex + 1) % quoteListSize
        return quoteList[currentIndex]
    }

    fun previousQuote(): Quote {
        //method 1
        /*currentIndex = if (currentIndex == 0) {
            quoteList.size - 1
        } else {
            --currentIndex
        }*/

        //method 2
        /*--currentIndex
        if (currentIndex == -1) {
            currentIndex = quoteList.lastIndex     //quoteList.size-1
        }*/

        currentIndex = (currentIndex - 1 + quoteListSize) % quoteListSize
        return quoteList[currentIndex]
    }

    //My way of logic
    /*fun getQuote(): Quote = quoteList[index]

    fun nextQuote() {
        if (index < quoteList.size) {
            ++index     //index+=1
            getQuote()
        }
    }

    fun previousQuote() {
        if (index > 0) {
            --index     //index-=1
            getQuote()
        }
    }*/
}