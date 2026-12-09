package com.filippodude.widgets_crate.widgets.copypaste.widget1

import android.app.Activity
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.util.Log
import com.filippodude.widgets_crate.widgets.copypaste.api.ClientData
import com.filippodude.widgets_crate.widgets.copypaste.api.ClipboardClient

class ClipboardActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    private var handled = false
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)

        if (!hasFocus || handled) return
        handled = true

        val clipboard =
            getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

        val clip = clipboard.primaryClip
        val text = clip
            ?.takeIf { it.itemCount > 0 }
            ?.getItemAt(0)
            ?.coerceToText(this)
            ?.toString()

        Log.d("CLIPBOARD", "Clipboard text = $text")

        if (!text.isNullOrBlank()) {
            val client = ClipboardClient();
            client.sendToServer(ClientData(clipboardText = text))
        } else {
            Log.d("CLIPBOARD", "Clipboard STILL null")
        }

        finish()
    }
}
