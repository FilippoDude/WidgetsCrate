package com.filippodude.widgets_crate.utils


import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect

import androidx.core.content.res.ResourcesCompat
import androidx.glance.ImageProvider


object TextToBitmapProvider {

    fun fromText(
        context: Context,
        text: String,
        fontResId: Int,
        textSize: Float = 48f,
        textColor: Int = Color.WHITE,
        bgColor: Int = Color.TRANSPARENT,
    ): ImageProvider {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textColor
            this.textSize = textSize
            typeface = ResourcesCompat.getFont(context, fontResId)
        }

        val bounds = Rect()
        paint.getTextBounds(text, 0, text.length, bounds)

        val fontMetrics = paint.fontMetrics
        val textHeight = (fontMetrics.descent - fontMetrics.ascent)
        val textWidth = paint.measureText(text)

        val padding = 6f
        val bitmapWidth = (textWidth + padding * 2).toInt()
        val bitmapHeight = (textHeight + padding * 2).toInt()

        val bitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(bgColor)

        // Calculate baseline: vertically center the text properly
        val x = padding
        val y = padding - fontMetrics.ascent  // This moves the baseline down enough to center the text

        canvas.drawText(text, x, y, paint)

        return ImageProvider(bitmap)
    }

}
