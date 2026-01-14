package com.example.databinding.bindingadapter

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide

@BindingAdapter("imageFromUrl")
fun ImageView.imageFromUrlConverter(url: String) {
    Glide.with(this.context).load(url).into(this)
}