# Widgets Crate

**An Android app full of customisable home-screen widgets**, built with Flutter for the app and native Kotlin (Jetpack Glance) for the widgets themselves.

Download page: [widgetscrate.filippodude.com/download](https://widgetscrate.filippodude.com/download)

<p>
  <img src="widgetcraft_app/assets/images/widgets_minecraft_preview.png" height="140" alt="Minecraft server widget">
  <img src="widgetcraft_app/assets/images/widgets_minecraft_time_preview.png" height="140" alt="Minecraft time widget">
  <img src="widgetcraft_app/assets/images/widgets_minecraft_sign_preview.png" height="140" alt="Minecraft sign widget">
  <img src="widgetcraft_app/assets/images/widgets_general_poll_preview.png" height="140" alt="Poll widget">
</p>

## Widgets

| Widget | What it does |
| --- | --- |
| Minecraft Server | Shows a server's status and player count, refreshed in the background |
| Minecraft Time | Shows the in-game day/night cycle with selectable backgrounds |
| Minecraft Sign | Custom text written on a Minecraft-style sign |
| General Poll | Live poll on the home screen, updated in real time with Firebase |
| Copy-Paste *(work in progress)* | One tap sends your clipboard text to a server, to paste it on another device |

## Tech stack

- **App (Flutter / Dart):** widget gallery, configuration pages, onboarding tutorial, Hive for local storage
- **Widgets (Kotlin):** Jetpack Glance + Compose, WorkManager for scheduled updates, Proto DataStore for widget state
- **Bridge:** Flutter ↔ Android communication through MethodChannels
- **Backend:** OkHttp + Moshi against a custom API; Firebase Auth, Firestore and Cloud Messaging for the live poll

## How it's built

- Every widget extends a shared base class on both sides: `WidgetBase` in Dart (`lib/core/widget_configs.dart`) and base classes in `android/.../widgets/base`.
- Adding a widget means defining its properties in `widget_configs.dart`, creating its options page, and implementing its native Glance widget and update worker.
- Each widget schedules its own background updates through WorkManager, following the same structure.

## Running locally

1. Open `widgetcraft_app` in VS Code (Flutter) and `widgetcraft_app/android` in Android Studio (native code).
2. Add your own `google-services.json` from a Firebase project to `widgetcraft_app/android/app/`.
3. Run `flutter pub get`, then `flutter run`.

If the install fails because the package already exists on the device:

```bash
adb shell pm uninstall --user 10 com.filippodude.widgets_crate
```

## Author

Made by [Filippo Grochala](https://filippodude.com) · [GitHub](https://github.com/FilippoDude)
