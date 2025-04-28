// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'minecraft_sign_widget_model.dart';

// **************************************************************************
// TypeAdapterGenerator
// **************************************************************************

class MinecraftSignWidgetHiveModelAdapter
    extends TypeAdapter<MinecraftSignWidgetHiveModel> {
  @override
  final int typeId = 3;

  @override
  MinecraftSignWidgetHiveModel read(BinaryReader reader) {
    final numOfFields = reader.readByte();
    final fields = <int, dynamic>{
      for (int i = 0; i < numOfFields; i++) reader.readByte(): reader.read(),
    };
    return MinecraftSignWidgetHiveModel(
      backgroundId: fields[0] as int,
      row1: fields[1] as String?,
      row2: fields[2] as String?,
      row3: fields[3] as String?,
      row4: fields[4] as String?,
    );
  }

  @override
  void write(BinaryWriter writer, MinecraftSignWidgetHiveModel obj) {
    writer
      ..writeByte(5)
      ..writeByte(0)
      ..write(obj.backgroundId)
      ..writeByte(1)
      ..write(obj.row1)
      ..writeByte(2)
      ..write(obj.row2)
      ..writeByte(3)
      ..write(obj.row3)
      ..writeByte(4)
      ..write(obj.row4);
  }

  @override
  int get hashCode => typeId.hashCode;

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is MinecraftSignWidgetHiveModelAdapter &&
          runtimeType == other.runtimeType &&
          typeId == other.typeId;
}
