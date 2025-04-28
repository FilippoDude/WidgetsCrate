// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'minecraft_widget_model.dart';

// **************************************************************************
// TypeAdapterGenerator
// **************************************************************************

class MinecraftWidgetHiveModelAdapter
    extends TypeAdapter<MinecraftWidgetHiveModel> {
  @override
  final int typeId = 1;

  @override
  MinecraftWidgetHiveModel read(BinaryReader reader) {
    final numOfFields = reader.readByte();
    final fields = <int, dynamic>{
      for (int i = 0; i < numOfFields; i++) reader.readByte(): reader.read(),
    };
    return MinecraftWidgetHiveModel(
      updateTime: fields[0] as int,
      backgroundId: fields[1] as int,
      serverIp: fields[2] as String?,
      serverPort: fields[3] as String?,
    );
  }

  @override
  void write(BinaryWriter writer, MinecraftWidgetHiveModel obj) {
    writer
      ..writeByte(4)
      ..writeByte(0)
      ..write(obj.updateTime)
      ..writeByte(1)
      ..write(obj.backgroundId)
      ..writeByte(2)
      ..write(obj.serverIp)
      ..writeByte(3)
      ..write(obj.serverPort);
  }

  @override
  int get hashCode => typeId.hashCode;

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is MinecraftWidgetHiveModelAdapter &&
          runtimeType == other.runtimeType &&
          typeId == other.typeId;
}

class MinecraftWidgetHiveButtonModelAdapter
    extends TypeAdapter<MinecraftWidgetHiveButtonModel> {
  @override
  final int typeId = 2;

  @override
  MinecraftWidgetHiveButtonModel read(BinaryReader reader) {
    final numOfFields = reader.readByte();
    final fields = <int, dynamic>{
      for (int i = 0; i < numOfFields; i++) reader.readByte(): reader.read(),
    };
    return MinecraftWidgetHiveButtonModel(
      buttonText: fields[0] as String,
      destinationUrl: fields[1] as String,
      requestBody: fields[4] as String,
      requestType: fields[2] as String,
      requestHeaders: fields[3] as String,
    );
  }

  @override
  void write(BinaryWriter writer, MinecraftWidgetHiveButtonModel obj) {
    writer
      ..writeByte(5)
      ..writeByte(0)
      ..write(obj.buttonText)
      ..writeByte(1)
      ..write(obj.destinationUrl)
      ..writeByte(2)
      ..write(obj.requestType)
      ..writeByte(3)
      ..write(obj.requestHeaders)
      ..writeByte(4)
      ..write(obj.requestBody);
  }

  @override
  int get hashCode => typeId.hashCode;

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is MinecraftWidgetHiveButtonModelAdapter &&
          runtimeType == other.runtimeType &&
          typeId == other.typeId;
}
