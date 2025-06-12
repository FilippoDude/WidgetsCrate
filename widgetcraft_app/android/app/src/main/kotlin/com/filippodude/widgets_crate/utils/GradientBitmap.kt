package com.filippodude.widgets_crate.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import androidx.core.graphics.createBitmap
import androidx.glance.ImageProvider

object GradientBitmapImage{
    fun createGradientToImage(context: Context, width: Float, height:Float, startColor: Int, endColor: Int): ImageProvider {
        val metrics = context.resources.displayMetrics
        val widthInPx = (width * metrics.density).toInt()
        val heightInPx = (height * metrics.density).toInt()
        val bmp = Bitmap.createBitmap(widthInPx, heightInPx, Bitmap.Config.ARGB_8888)
        Canvas(bmp).drawRect(0f, 0f, widthInPx.toFloat(), heightInPx.toFloat(),
            Paint().apply {
                shader = LinearGradient(0f, 0f, widthInPx.toFloat(), 0f,
                    startColor, endColor, Shader.TileMode.CLAMP)
            }
        )
        return ImageProvider(bmp)
    }
}