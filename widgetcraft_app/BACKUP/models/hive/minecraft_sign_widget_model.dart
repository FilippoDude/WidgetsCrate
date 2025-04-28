import 'package:hive/hive.dart';

part 'minecraft_sign_widget_model.g.dart';


@HiveType(typeId: 3) 
class MinecraftSignWidgetHiveModel {
  @HiveField(0)
  int backgroundId;
  
  @HiveField(1)
  String? row1;

  @HiveField(2)
  String? row2;

  @HiveField(3)
  String? row3;

  @HiveField(4)
  String? row4;

  MinecraftSignWidgetHiveModel({required this.backgroundId, required this.row1, required this.row2, required this.row3, required this.row4});
}
