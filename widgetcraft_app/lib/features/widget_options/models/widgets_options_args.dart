import 'package:widgetcraft_app/core/widget_configs.dart';

enum WidgetSectionsType { settings }
class WidgetOptionsArguments{
  final WidgetSectionsType section;
  final WidgetInfo? widgetInfo;
  final int? widgetId;
  const WidgetOptionsArguments(this.section, this.widgetInfo, this.widgetId);
}