package com.example.lifecycleobservers.lifecycleawarecomponents

import android.util.Log
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import com.example.jetpackbycheezycode.TAG

class LifecycleEventObserver : LifecycleEventObserver {
    override fun onStateChanged(
        source: LifecycleOwner,
        event: Lifecycle.Event
    ) {
        Log.d(TAG, "LifecycleEventObserver - onStateChanged: ${event.targetState} of ${source/*.lifecycle.currentState*/} is called")
    }
}