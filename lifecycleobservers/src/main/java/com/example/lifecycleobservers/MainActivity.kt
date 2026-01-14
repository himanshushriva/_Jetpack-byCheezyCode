package com.example.lifecycleobservers

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lifecycleobservers.lifecycleawarecomponents.DefaultLifecycleObserver
import com.example.lifecycleobservers.lifecycleawarecomponents.LifecycleEventObserver
import com.example.lifecycleobservers.lifecycleawarecomponents.Observer

const val TAG = "MainActivity"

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

        //lifecycle.addObserver(Observer())
        lifecycle.addObserver(DefaultLifecycleObserver())
        //lifecycle.addObserver(LifecycleEventObserver())

        Log.d(TAG, "Owner - onCreate")
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "Owner - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "Owner - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "Owner - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "Owner - onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "Owner - onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Owner - onDestroy")
    }

}