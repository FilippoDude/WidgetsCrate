

import 'package:hive_flutter/hive_flutter.dart';
import 'package:widgetcraft_app/hive/main_database_model.dart';

class MainHiveDatabase{
  static const String _boxName = "main"; 


  static Future<Box<MainDatabaseModel>> openBox() async {
    return await Hive.openBox<MainDatabaseModel>(_boxName);
  }

  static Future<void> saveSettings(MainDatabaseModel settings) async {
    final box = await openBox();
    await box.put("main", settings);
  }

  static Future<MainDatabaseModel> getSettings() async {
    final box = await openBox();
    return box.get("main", defaultValue: MainDatabaseModel(firstAppOpen: false))!;
  }
}