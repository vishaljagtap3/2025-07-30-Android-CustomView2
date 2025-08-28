package com.aavidsoft.customview2

import android.widget.ImageView
import androidx.databinding.BindingAdapter

@BindingAdapter("imageResource")
fun setImageResource(imageView : ImageView, imageId : Int) {
    imageView.setImageResource(imageId)
}