package com.example.meds.util

import android.content.Context

object ImageUtils {
    fun getImageResId(context: Context, imageKey: String): Int {
        return context.resources.getIdentifier(imageKey, "drawable", context.packageName)
    }
}
