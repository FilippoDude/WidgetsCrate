// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'main_database_model.dart';

// **************************************************************************
// TypeAdapterGenerator
// **************************************************************************

class MainDatabaseModelAdapter extends TypeAdapter<MainDatabaseModel> {
  @override
  final int typeId = 0;

  @override
  MainDatabaseModel read(BinaryReader reader) {
    final numOfFields = reader.readByte();
    final fields = <int, dynamic>{
      for (int i = 0; i < numOfFields; i++) reader.readByte(): reader.read(),
    };
    return MainDatabaseModel(
      firstAppOpen: fields[0] as bool,
    );
  }

  @override
  void write(BinaryWriter writer, MainDatabaseModel obj) {
    writer
      ..writeByte(1)
      ..writeByte(0)
      ..write(obj.firstAppOpen);
  }

  @override
  int get hashCode => typeId.hashCode;

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is MainDatabaseModelAdapter &&
          runtimeType == other.runtimeType &&
          typeId == other.typeId;
}
