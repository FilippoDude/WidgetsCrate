package com.filippodude.widgets_crate.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import androidx.core.content.res.ResourcesCompat
import androidx.glance.ImageProvider

object FixedFourRowBitmapProvider {
    enum class RowMode {
        FOUR_ROWS,
        TWO_BIG_ROWS,
        THREE_ROWS,
        ONE_ROW
    }
    fun fromRows(
        context: Context,
        rowTexts: List<String>,
        fontResId: Int,
        widthDp: Float,
        heightDp: Float,
        rowMode: RowMode = RowMode.FOUR_ROWS,
        textColor: Int = Color.WHITE,
        bgColor: Int = Color.TRANSPARENT,
        shadowColor: Int = Color.BLACK,
        shadowRadius: Float = 4f,
        shadowDx: Float = 2f,
        shadowDy: Float = 2f,
        horizontalOffsetDp: Float = 0f
    ): ImageProvider {
        val metrics = context.resources.displayMetrics
        val widthPx = (widthDp * metrics.density).toInt()
        val heightPx = (heightDp * metrics.density).toInt()
        val horizontalOffsetPx = horizontalOffsetDp * metrics.density

        val bitmap = Bitmap.createBitmap(widthPx, heightPx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(bgColor)

        val typeface = ResourcesCompat.getFont(context, fontResId)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textColor
            textAlign = Paint.Align.CENTER
            this.typeface = typeface
            setShadowLayer(shadowRadius, shadowDx, shadowDy, shadowColor)
        }

        when (rowMode) {
            RowMode.FOUR_ROWS -> {
                require(rowTexts.size == 4) { "Exactly 4 rows are required for FOUR_ROWS mode." }
                val rowHeight = heightPx / 5f
                paint.textSize = rowHeight * 0.7f
                val totalTextHeight = 4 * rowHeight
                val startY = (heightPx - totalTextHeight) / 2f

                for (i in 0 until 4) {
                    val text = rowTexts[i]
                    val centerY = (startY + rowHeight * i + rowHeight / 2)
                    val textBounds = Rect()
                    paint.getTextBounds(text, 0, text.length, textBounds)
                    val textHeight = textBounds.height()
                    val baselineY = centerY + textHeight / 2f
                    canvas.drawText(text, widthPx / 2f + horizontalOffsetPx, baselineY, paint)
                }
            }

            RowMode.TWO_BIG_ROWS -> {
                require(rowTexts.size == 2) { "Exactly 2 rows are required for TWO_BIG_ROWS mode." }
                val rowHeight = heightPx / 2.5f
                paint.textSize = rowHeight * 0.8f
                val totalTextHeight = 2 * rowHeight
                val startY = (heightPx - totalTextHeight) / 2f

                for (i in 0 until 2) {
                    val text = rowTexts[i]
                    val centerY = startY + rowHeight * i + rowHeight / 2
                    val textBounds = Rect()
                    paint.getTextBounds(text, 0, text.length, textBounds)
                    val textHeight = textBounds.height()
                    val baselineY = centerY + textHeight / 2f
                    canvas.drawText(text, widthPx / 2f + horizontalOffsetPx, baselineY, paint)
                }
            }
            RowMode.ONE_ROW -> {
                require(rowTexts.size == 1) { "Exactly 2 rows are required for TWO_BIG_ROWS mode." }
                val rowHeight = heightPx / 1f
                paint.textSize = rowHeight * 0.7f
                val totalTextHeight = 1 * rowHeight
                val startY = (heightPx - totalTextHeight) / 2f

                for (i in 0 until 1) {
                    val text = rowTexts[i]
                    val centerY = startY + rowHeight * i + rowHeight / 2
                    val textBounds = Rect()
                    paint.getTextBounds(text, 0, text.length, textBounds)
                    val textHeight = textBounds.height()
                    val baselineY = centerY + textHeight / 2f
                    canvas.drawText(text, widthPx / 2f + horizontalOffsetPx, baselineY, paint)
                }
            }
            RowMode.THREE_ROWS -> {
                require(rowTexts.size == 3) { "Exactly 2 rows are required for TWO_BIG_ROWS mode." }
                val rowHeight = heightPx / 3.5f
                paint.textSize = rowHeight * 0.7f
                val totalTextHeight = 3 * rowHeight
                val startY = (heightPx - totalTextHeight) / 2f

                for (i in 0 until 3) {
                    val text = rowTexts[i]
                    val centerY = startY + rowHeight * i + rowHeight / 2
                    val textBounds = Rect()
                    paint.getTextBounds(text, 0, text.length, textBounds)
                    val textHeight = textBounds.height()
                    val baselineY = centerY + textHeight / 2f
                    canvas.drawText(text, widthPx / 2f + horizontalOffsetPx, baselineY, paint)
                }
            }
        }

        return ImageProvider(bitmap)
    }
}