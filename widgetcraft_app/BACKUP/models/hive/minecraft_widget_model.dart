import 'package:hive/hive.dart';

part 'minecraft_widget_model.g.dart';


@HiveType(typeId: 1) 
class MinecraftWidgetHiveModel {
  @HiveField(0)
  int updateTime;

  @HiveField(1)
  int backgroundId;
  
  @HiveField(2)
  String? serverIp;

  @HiveField(3)
  String? serverPort;

  MinecraftWidgetHiveModel({required this.updateTime, required this.backgroundId, required this.serverIp, required this.serverPort});
}

@HiveType(typeId: 2) 
class MinecraftWidgetHiveButtonModel {  
  @HiveField(0)
  String buttonText = "";

  @HiveField(1)
  String destinationUrl = "";

  @HiveField(2)
  String requestType = "";

  @HiveField(3)
  String requestHeaders = "";

  @HiveField(4)
  String requestBody = "";

  MinecraftWidgetHiveButtonModel({this.buttonText = "", this.destinationUrl = "",this.requestBody = "", this.requestType = "",  this.requestHeaders = ""});
} 