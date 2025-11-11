package com.filippodude.widgets_crate

import com.filippodude.widgets_crate.widgets.general_poll.firebase.PollFirebaseMessaging
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.filippodude.widgets_crate.widgets.minecraft_time.WidgetChannel as TimeWidgetChannel
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetChannel as ServerFetcherWidgetChannel
import com.filippodude.widgets_crate.widgets.minecraft_sign.WidgetChannel as MinecraftSignWidgetChannel
import com.filippodude.widgets_crate.widgets.general_poll.WidgetChannel as GeneralPollWidgetChannel
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

const val DEVELOPMENT_MODE = false

lateinit var auth: FirebaseAuth
class MainActivity : FlutterActivity(){
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        val messenger = flutterEngine.dartExecutor.binaryMessenger

        // Firebase
        auth = Firebase.auth

        // Firebase Messaging Topics
        //PollFirebaseMessaging.subscribeToTopic()

        // Safe to initialize your channel now
        TimeWidgetChannel(messenger, context)
        ServerFetcherWidgetChannel(messenger, context)
        MinecraftSignWidgetChannel(messenger, context)
        GeneralPollWidgetChannel(messenger, context)


    }

}

