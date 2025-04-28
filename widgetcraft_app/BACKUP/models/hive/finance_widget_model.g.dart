// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'finance_widget_model.dart';

// **************************************************************************
// TypeAdapterGenerator
// **************************************************************************

class FinanceWidgetHiveModelAdapter
    extends TypeAdapter<FinanceWidgetHiveModel> {
  @override
  final int typeId = 0;

  @override
  FinanceWidgetHiveModel read(BinaryReader reader) {
    final numOfFields = reader.readByte();
    final fields = <int, dynamic>{
      for (int i = 0; i < numOfFields; i++) reader.readByte(): reader.read(),
    };
    return FinanceWidgetHiveModel(
      updateTime: fields[0] as int,
      backgroundId: fields[1] as int,
    );
  }

  @override
  void write(BinaryWriter writer, FinanceWidgetHiveModel obj) {
    writer
      ..writeByte(2)
      ..writeByte(0)
      ..write(obj.updateTime)
      ..writeByte(1)
      ..write(obj.backgroundId);
  }

  @override
  int get hashCode => typeId.hashCode;

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is FinanceWidgetHiveModelAdapter &&
          runtimeType == other.runtimeType &&
          typeId == other.typeId;
}
