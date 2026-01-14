package com.example.diffutilwithlistadapter

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        //recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = ProgrammingAdapter()
        //recyclerView.adapter = adapter

        val p1 = ProgrammingItem(1, "J", "Java")
        val p2 = ProgrammingItem(2, "K", "Kotlin")
        val p3 = ProgrammingItem(3, "A", "Android")

        adapter.submitList(listOf(p1, p2, p3))

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = adapter

        Handler(Looper.getMainLooper()).postDelayed(Runnable {
            val p3 = ProgrammingItem(3, "A", "Android")
            val p4 = ProgrammingItem(4, "R", "Rust")
            val p5 = ProgrammingItem(5, "G", "GoLang")
            val p6 = ProgrammingItem(6, "N", "Node")

            adapter.submitList(listOf(p3, p4, p5, p6))
        }, 2000)

        //Same thing with coroutine
        /*lifecycleScope.launch {
            delay(3000)

            val p0 = ProgrammingItem(3, "A", "Android")
            val p4 = ProgrammingItem(4, "R", "Rust")
            val p5 = ProgrammingItem(5, "G", "GoLang")
            val p6 = ProgrammingItem(6, "N", "Node")

            adapter.submitList(listOf(p1, p2, p3, p0, p4, p5, p6))
        }*/
    }
}