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

object RoundedGradientImage {
    fun createRoundedGradientImage(
        context: Context,
        width: Float,
        height: Float,
        startColor: Int,
        endColor: Int,
        radius: Float,
        borderWidth: Float = 0f,
        borderColor: Int = Color.BLACK,
        percentage: Float = 1f
    ): ImageProvider {
        val metrics = context.resources.displayMetrics
        val widthInPx = (width * metrics.density).toInt()
        val heightInPx = (height * metrics.density).toInt()
        val borderPx = borderWidth * metrics.density

        val bitmap = Bitmap.createBitmap(widthInPx, heightInPx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        val fillWidth = (widthInPx * percentage.coerceIn(0f, 1f))

        // Draw the filled gradient part
        val gradientPaint = Paint().apply {
            isAntiAlias = true
            shader = LinearGradient(
                0f, 0f,
                fillWidth, 0f,
                startColor, endColor,
                Shader.TileMode.CLAMP
            )
        }

        val fillRect = RectF(0f, 0f, fillWidth, heightInPx.toFloat())
        canvas.drawRoundRect(fillRect, radius, radius, gradientPaint)

        // Draw border if needed
        if (borderPx > 0f) {
            val borderPaint = Paint().apply {
                isAntiAlias = true
                style = Paint.Style.STROKE
                strokeWidth = borderPx
                color = borderColor
            }

            val borderRect = RectF(
                borderPx / 2,
                borderPx / 2,
                widthInPx - borderPx / 2,
                heightInPx - borderPx / 2
            )
            canvas.drawRoundRect(borderRect, radius, radius, borderPaint)
        }

        return ImageProvider(bitmap)
    }
}