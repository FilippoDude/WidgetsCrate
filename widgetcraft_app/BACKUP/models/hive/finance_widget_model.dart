import 'package:hive/hive.dart';

part 'finance_widget_model.g.dart';

@HiveType(typeId: 0) 
class FinanceWidgetHiveModel {
  @HiveField(0)
  int updateTime;

  @HiveField(1)
  int backgroundId;
  
  FinanceWidgetHiveModel({required this.updateTime, required this.backgroundId});
}