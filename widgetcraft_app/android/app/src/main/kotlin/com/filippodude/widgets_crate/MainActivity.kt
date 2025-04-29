package com.filippodude.widgets_crate

import com.filippodude.widgets_crate.widgets.minecraft_time.WidgetChannel as TimeWidgetChannel
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetChannel as ServerFetcherWidgetChannel
import com.filippodude.widgets_crate.widgets.minecraft_sign.WidgetChannel as MinecraftSignWidgetChannel
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

class MainActivity : FlutterActivity(){
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        val messenger = flutterEngine.dartExecutor.binaryMessenger

        // Safe to initialize your channel now
        TimeWidgetChannel(messenger, context)
        ServerFetcherWidgetChannel(messenger, context)
        MinecraftSignWidgetChannel(messenger, context)

    }

}

