/*import 'package:hive/hive.dart';
import 'package:widgetcraft_app/core/globals.dart';
import 'package:widgetcraft_app/features/widget_options/models/hive/minecraft_sign_widget_model.dart';

class MinecraftSignWidgetHiveService {
  static const String _boxName = "MinecraftWidgetBox"; 

  static Future<Map<String, dynamic>> toMap() async {
    final settings = await MinecraftSignWidgetHiveService.getSettings();
    return {
      "backgroundId": settings.backgroundId,
      "row1": settings.row1,
      "row2": settings.row2,
      "row3": settings.row3,
      "row4": settings.row4
    };
  }

  static Future<Box<MinecraftSignWidgetHiveModel>> openBox() async {
    return await Hive.openBox<MinecraftSignWidgetHiveModel>(_boxName);
  }

  static Future<void> saveSettings(MinecraftSignWidgetHiveModel settings) async {
    final box = await openBox();
    await box.put("main", settings);
  }

  static Future<MinecraftSignWidgetHiveModel> getSettings() async {
    final box = await openBox();
    return box.get("main", defaultValue: MinecraftSignWidgetHiveModel(backgroundId: 0, row1: "", row2: "", row3: "", row4: ""))!;
  }
}*/