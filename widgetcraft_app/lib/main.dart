import 'package:flutter/material.dart';
import 'package:hive_flutter/adapters.dart';
import 'package:widgetcraft_app/core/globals.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';
import 'package:widgetcraft_app/features/home/presentation/pages/active_widgets_screen.dart';
import 'package:widgetcraft_app/features/home/presentation/home_screen.dart';
import 'package:widgetcraft_app/features/tutorial/models/tutorial_args.dart';
import 'package:widgetcraft_app/features/tutorial/presentation/tutorial_screen.dart';
import 'package:widgetcraft_app/features/widget_options/models/widgets_options_args.dart';
import 'package:widgetcraft_app/features/widget_options/presentation/widget_options_screen.dart';
import 'package:widgetcraft_app/hive/main_database.dart';
import 'package:widgetcraft_app/hive/main_database_model.dart';
import 'package:google_mobile_ads/google_mobile_ads.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  MobileAds.instance.updateRequestConfiguration(
    RequestConfiguration(testDeviceIds: ['0346DFD01782B4E361B284F6F8F1FF63']),
  );
  MobileAds.instance.initialize();
  await Hive.initFlutter();
  Hive.registerAdapter(MainDatabaseModelAdapter());
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      theme: ThemeData(fontFamily: "Poppins"),
      home: FutureBuilder(
        future: MainHiveDatabase.getSettings(),
        builder: (context, snapshot) {
          if (snapshot.connectionState == ConnectionState.waiting) {
            return Center(child: CircularProgressIndicator());
          } else if (snapshot.hasData) {
            if (snapshot.data!.firstAppOpen != true) {
              WidgetsBinding.instance.addPostFrameCallback((_) {
                MainHiveDatabase.saveSettings(
                  MainDatabaseModel(firstAppOpen: true),
                );
                Navigator.of(context).pushReplacementNamed('/tutorialpage');
              });
            }
            return const HomePage();
          } else {
            return Center(child: Text("Error while loading json."));
          }
        },
      ),
      onGenerateRoute: (setting) {
        switch (setting.name) {
          case "/homepage":
            return _homePageRoute(
              setting.arguments != null
                  ? setting.arguments as HomeArguments
                  : null,
            );
          case "/widgetoptions":
            return _widgetOptionsRoute(
              setting.arguments != null
                  ? setting.arguments as WidgetOptionsArguments
                  : null,
            );
          case "/tutorialpage":
            return _tutorialPageRoute(
              setting.arguments != null
                  ? setting.arguments as TutorialPageArgs
                  : null,
            );
          default:
            return null;
        }
      },
    );
  }
}

PageRouteBuilder _homePageRoute(HomeArguments? arguments) {
  return PageRouteBuilder(
    pageBuilder: (context, animation, secondaryAnimation) {
      return arguments != null
          ? HomePage(animation: animation, arguments: arguments)
          : HomePage(animation: animation);
    },
    transitionDuration: Duration(milliseconds: 300),
  );
}

PageRouteBuilder _widgetOptionsRoute(WidgetOptionsArguments? arguments) {
  return PageRouteBuilder(
    pageBuilder: (context, animation, secondaryanimation) {
      return arguments != null
          ? WidgetOptionsPage(animation: animation, arguments: arguments)
          : WidgetOptionsPage(animation: animation);
    },
    transitionDuration: Duration(milliseconds: 300),
  );
}

PageRouteBuilder _tutorialPageRoute(TutorialPageArgs? arguments) {
  return PageRouteBuilder(
    pageBuilder: (context, animation, secondaryAnimation) {
      return TutorialPage(animation: animation, arguments: arguments);
    },
    transitionDuration: Duration(milliseconds: 600),
  );
}
