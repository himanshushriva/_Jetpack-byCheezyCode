package com.example.lifecycleobservers.lifecycleawarecomponents

import android.util.Log
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.OnLifecycleEvent
import com.example.jetpackbycheezycode.TAG

class Observer : LifecycleObserver {

    //private val TAG: String = "Observer"

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    fun onCreate() {
        Log.d(TAG, "LifecycleObserver - onCreate")
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    fun onStart() {
        Log.d(TAG, "LifecycleObserver - onStart")
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    fun onResume() {
        Log.d(TAG, "LifecycleObserver - onResume")
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    fun onPause() {
        Log.d(TAG, "LifecycleObserver - onPause")
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    fun onStop() {
        Log.d(TAG, "LifecycleObserver - onStop")
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    fun onDestroy() {
        Log.d(TAG, "LifecycleObserver - onDestroy")
    }

    /*@OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    fun onAnyEvent() {
        Log.d(TAG, "LifecycleObserver - onAnyEvent")
    }*/
}