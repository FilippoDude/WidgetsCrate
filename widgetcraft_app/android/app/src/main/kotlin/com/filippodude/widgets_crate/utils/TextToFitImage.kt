package com.filippodude.widgets_crate.utils
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

import androidx.core.content.res.ResourcesCompat
import androidx.glance.ImageProvider


object TextToFitBitmapProvider {

    fun fromText(
        context: Context,
        text: String,
        fontResId: Int,
        targetWidthDp: Float,
        targetHeightDp: Float,
        textColor: Int = Color.WHITE,
        bgColor: Int = Color.TRANSPARENT,
        shadowColor: Int = Color.BLACK,
        shadowRadius: Float = 10f,
        shadowDx: Float = 5f,
        shadowDy: Float = 5f
    ): ImageProvider {
        val metrics = context.resources.displayMetrics
        val targetWidthPx = targetWidthDp * metrics.density
        val targetHeightPx = targetHeightDp * metrics.density

        val padding = 2f
        var textSize = 100f
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textColor
            typeface = ResourcesCompat.getFont(context, fontResId)
            setShadowLayer(shadowRadius, shadowDx, shadowDy, shadowColor)
        }

        val lines = mutableListOf<String>()
        var isFit = false

        while (textSize > 10f && !isFit) {
            paint.textSize = textSize
            lines.clear()

            val words = text.split(" ")
            var currentLine = ""

            for (word in words) {
                val withWord = if (currentLine.isEmpty()) word else "$currentLine $word"
                val lineWidth = paint.measureText(withWord)

                if (lineWidth + padding * 2 > targetWidthPx) {
                    // If word itself is too long, hard break it
                    if (currentLine.isEmpty()) {
                        // Break the word letter by letter
                        var splitWord = ""
                        for (char in word) {
                            val testLine = splitWord + char
                            if (paint.measureText(testLine) + padding * 2 > targetWidthPx) {
                                lines.add(splitWord)
                                splitWord = "$char"
                            } else {
                                splitWord += char
                            }
                        }
                        if (splitWord.isNotEmpty()) lines.add(splitWord)
                        currentLine = ""
                    } else {
                        lines.add(currentLine)
                        currentLine = word
                    }
                } else {
                    currentLine = withWord
                }
            }

            if (currentLine.isNotEmpty()) lines.add(currentLine)

            val lineHeight = paint.fontMetrics.descent - paint.fontMetrics.ascent
            val totalHeight = lineHeight * lines.size + padding * 2

            if (totalHeight <= targetHeightPx) {
                isFit = true
            } else {
                textSize -= 1f
            }
        }

        val lineHeight = paint.fontMetrics.descent - paint.fontMetrics.ascent
        val finalWidth = (lines.maxOfOrNull { paint.measureText(it) } ?: 0f + padding * 2).toInt()
        val finalHeight = (lineHeight * lines.size + padding * 2).toInt()

        val bitmap = Bitmap.createBitmap(finalWidth, finalHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(bgColor)

        var yPos = padding - paint.fontMetrics.ascent
        for (line in lines) {
            // Shadow
            paint.color = Color.BLACK
            canvas.drawText(line, padding + shadowDx, yPos + shadowDy, paint)

            // Main text
            paint.color = textColor
            canvas.drawText(line, padding, yPos, paint)

            yPos += lineHeight
        }

        return ImageProvider(bitmap)
    }
}