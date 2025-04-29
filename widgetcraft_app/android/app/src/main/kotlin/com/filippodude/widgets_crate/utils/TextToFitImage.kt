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
        shadowColor: Int = Color.BLACK, // Shadow color (default is black)
        shadowRadius: Float = 10f, // Shadow radius
        shadowDx: Float = 5f, // Shadow X offset
        shadowDy: Float = 5f // Shadow Y offset
    ): ImageProvider {
        // Convert dp to pixels
        val metrics = context.resources.displayMetrics
        val targetWidthPx = targetWidthDp * metrics.density
        val targetHeightPx = targetHeightDp * metrics.density

        val padding = 10f
        var textSize = 100f // Start with a large font size
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textColor
            typeface = ResourcesCompat.getFont(context, fontResId)
            // Apply shadow to the paint
            setShadowLayer(shadowRadius, shadowDx, shadowDy, shadowColor)
        }

        val lines = mutableListOf<String>()
        var isFit = false

        while (textSize > 10f && !isFit) {
            paint.textSize = textSize

            lines.clear()

            // Word wrapping logic
            var currentLine = ""
            var currentLineWidth = 0f

            val words = text.split(" ")
            for (word in words) {
                val wordWidth = paint.measureText(word + " ")
                if (currentLineWidth + wordWidth > targetWidthPx - padding * 2) {
                    lines.add(currentLine.trim())  // Add the current line to the list
                    currentLine = "$word "         // Start a new line with the word
                    currentLineWidth = wordWidth  // Reset width for the new line
                } else {
                    currentLine += "$word "       // Add the word to the current line
                    currentLineWidth += wordWidth
                }
            }
            if (currentLine.isNotEmpty()) lines.add(currentLine.trim())  // Add any remaining text to lines

            // Calculate total height for the wrapped lines
            val lineHeight = paint.fontMetrics.descent - paint.fontMetrics.ascent
            val totalHeight = (lineHeight * lines.size) + padding * 2

            if (totalHeight <= targetHeightPx && paint.measureText(lines.maxOf { it }) + padding * 2 <= targetWidthPx) {
                isFit = true
            } else {
                textSize -= 1f
            }
        }

        // Now create the bitmap with the final text size and layout
        val lineHeight = paint.fontMetrics.descent - paint.fontMetrics.ascent
        val finalWidth = (paint.measureText(lines.maxOf { it }) + padding * 2).toInt()  // Corrected
        val finalHeight = (lineHeight * lines.size + padding * 2).toInt()

        val bitmap = Bitmap.createBitmap(finalWidth, finalHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(bgColor)

        // Draw each line of text on the canvas
        var yPos = padding - paint.fontMetrics.ascent
        for (line in lines) {
            // Draw shadowed text first
            paint.color = Color.BLACK // Draw the shadow in black (you can change this if needed)
            canvas.drawText(line, padding + shadowDx, yPos + shadowDy, paint)

            // Now draw the actual text
            paint.color = textColor
            canvas.drawText(line, padding, yPos, paint)

            yPos += lineHeight
        }

        return ImageProvider(bitmap)
    }
}