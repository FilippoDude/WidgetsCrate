package com.filippodude.widgets_crate.utils
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import androidx.core.graphics.createBitmap
import androidx.glance.ImageProvider

object RoundedImage{
    fun createRoundedImage(context:Context, width: Float, height: Float, color: Int, radius: Float): ImageProvider {
        val metrics = context.resources.displayMetrics
        val widthInPx = (width * metrics.density).toInt()
        val heightInPx = (height * metrics.density).toInt()

        val bitmap = Bitmap.createBitmap(widthInPx, heightInPx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = Paint().apply {
            isAntiAlias = true
            this.color = color
        }
        canvas.drawRoundRect(
            RectF(0f, 0f, widthInPx.toFloat(), heightInPx.toFloat()),
            radius, radius,
            paint
        )
        return ImageProvider(bitmap)
    }
}