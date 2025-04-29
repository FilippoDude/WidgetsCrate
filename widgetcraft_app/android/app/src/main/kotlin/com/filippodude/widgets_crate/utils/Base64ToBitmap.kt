package com.filippodude.widgets_crate.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable

import android.util.Base64
import androidx.core.content.ContextCompat
import com.filippodude.widgets_crate.R

object BitmapUtilities{
    fun getScaledBitmap(context: Context, drawableId: Int, width: Int, height: Int): Bitmap {
        val drawable = ContextCompat.getDrawable(context, drawableId)!!
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, width, height)
        drawable.draw(canvas)
        return bitmap
    }
    fun base64ToBitmap(context: Context, base64Str: String): Bitmap {
        return try {
            val base64Clean = base64Str.substringAfter("base64,", base64Str)
            val decodedBytes = Base64.decode(base64Clean, Base64.DEFAULT)

            // Check if the decoding actually worked
            val bitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
            bitmap ?: BitmapFactory.decodeResource(context.resources, R.drawable.grass_block_icon)
        } catch (e: Exception) {
            e.printStackTrace()
            BitmapFactory.decodeResource(context.resources, R.drawable.grass_block_icon)
        }
    }

}
