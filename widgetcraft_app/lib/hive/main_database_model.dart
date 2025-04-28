import 'package:hive/hive.dart';

part 'main_database_model.g.dart';

@HiveType(typeId: 0) 
class MainDatabaseModel {
  @HiveField(0)
  bool firstAppOpen;

  
  MainDatabaseModel({required this.firstAppOpen});
}