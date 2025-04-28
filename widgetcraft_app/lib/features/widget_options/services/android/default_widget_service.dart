import 'package:flutter/services.dart';


class DefaultWidgetAndroidService {

  static Future<void> sendDefaultsToAndroid({required MethodChannel channel, required Map<String, dynamic> newDefaults}) async{
    try{
      await channel.invokeListMethod('updateWidgetsDefaults', newDefaults);
    } on PlatformException catch (e) {
      null;
    }
  }  

  static Future<Map<String, dynamic>?> getWidgetsDefaults({required MethodChannel channel}) async {
    try {
      final result = await channel.invokeMethod('getWidgetsDefaults');
      return Map<String, dynamic>.from(result);
    } on PlatformException catch (e) {
      print("Error: ${e.message}");
      return null;
    }
  }

  static Future<void> sendToAndroid({required MethodChannel channel, required Map<String, dynamic> newDefaults, required int widgetId}) async{
    try{
      newDefaults["widget_id"] = widgetId;
      await channel.invokeListMethod('updateWidget', newDefaults).timeout(const Duration(seconds: 1));
    
    } on PlatformException catch (e) {
      null;
    }
  }

  static Future<Map<String, dynamic>?>? getWidgetData({required MethodChannel channel, required int widgetId}) async {
    try {
      final result = await channel.invokeMethod('getWidgetData', {"widget_id": widgetId});
      if (result == null) {
        return null;
      }
      return Map<String, dynamic>.from(result);
    } on PlatformException catch (e) {
      print("Error: ${e.message}");
      return null;
    }
  }

  static Future<void> sendAddWidgetToAndroid({required MethodChannel channel}) async{
    try{
      await channel.invokeListMethod('addWidget');
    
    } on PlatformException catch (e) {
      
      null;
    }
  }

  static Future<List<int>> getCurrentWidgets({required MethodChannel channel}) async{
    try{
      var result = await channel.invokeListMethod('getCurrentWidgets');
      return (result ?? []).cast<int>();
    } on PlatformException catch (e) {
      return [];
    }
  }

  static Future<void> sendDeactivateWidgetToAndroid({required MethodChannel channel, required int widgetId}) async {
    try {
      await channel.invokeMethod('deactivateWidget', {"widget_id": widgetId});
    } on PlatformException catch (e) {
      print("Error: ${e.message}");
      return null;
    }
  }

}