# Widgets Crate

## THE mobile app for widgets!

It is made with a combination of Flutter and native Android Kotlin code.
To edit use VS Code and Android Studio directly inside the android project

Each widget is added via the widget_configs.dart file in core and extends the widgetBase class.
After defigning each property of the widget a page needs to be created for that widget (Each widget must have a page).

Communication via Flutter and Android is done via Communication Channels.

Widgets themselves update via the scheduled workers (native android part), each their own on how they handle it, but they all follow an organized structure via base classes.

FOR ISSUES:

- App unable to be installed because of existing package:
  1. Goto C:\Users\filip\AppData\Local\Android\Sdk\platform-tools
  2. Execute command .\adb shell pm uninstall --user 10 com.filippodude.widgets_crate
