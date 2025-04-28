/*import 'package:hive/hive.dart';
import 'package:widgetcraft_app/core/globals.dart';
import '../../models/hive/minecraft_widget_model.dart';

class MinecraftWidgetHiveService {
  static const String _boxName = "MinecraftWidgetBox"; 

  static Future<Map<String, dynamic>> toMap() async {
    final settings = await MinecraftWidgetHiveService.getSettings();
    return {
      "updateTime": settings.updateTime,
      "backgroundId": settings.backgroundId,
      "serverIp": settings.serverIp,
      "serverPort": settings.serverPort
    };
  }

  static Future<Box<MinecraftWidgetHiveModel>> openBox() async {
    return await Hive.openBox<MinecraftWidgetHiveModel>(_boxName);
  }

  static Future<void> saveSettings(MinecraftWidgetHiveModel settings) async {
    final box = await openBox();
    await box.put("main", settings);
  }

  static Future<MinecraftWidgetHiveModel> getSettings() async {
    final box = await openBox();
    return box.get("main", defaultValue: MinecraftWidgetHiveModel(updateTime: widgets["default_widget_options"]["update_minutes_options"][0], backgroundId: 0, serverIp: "", serverPort: "25565"))!;
  }
}*/