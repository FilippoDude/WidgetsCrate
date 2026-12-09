import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:widgetcraft_app/core/widget_options_pages/copypastePage.dart';
import 'package:widgetcraft_app/core/widget_options_pages/generalPollPage.dart';
import 'package:widgetcraft_app/core/widget_options_pages/minecraftServerFetcherPage.dart';
import 'package:widgetcraft_app/core/widget_options_pages/minecraftSignPage.dart';
import 'package:widgetcraft_app/core/widget_options_pages/minecraftTimePage.dart';

/*abstract class WidgetSubtypeBase{
  Enum get channelKeys;
}

class MinecraftWidgetSubtype implements WidgetSubtypeBase{
  @override
  Enum get channelKeys => MinecraftServerFetcherChannelKeys;
}
class MinecraftWidgetGlobals{
  static Map<MinecraftWidgetSubtype, List<MinecraftServerFetcherChannelKeys>> subtypeKeys = {
    MinecraftWidgetSubtype.serverFetcher: MinecraftServerFetcherChannelKeys.values
  };
  static Map<MinecraftServerFetcherChannelKeys, String> channelKeys = {
    MinecraftServerFetcherChannelKeys.serverIp: "server_ip"
  };
}

final Map<WidgetType, List<Enum>> widgetSubtypes = {WidgetType.minecraft: MinecraftWidgetSubtype.values};
final Map<MinecraftWidgetSubtype, List<MinecraftServerFetcherChannelKeys>> minecraftSubtypesChannelKeys = {
  MinecraftWidgetSubtype.serverFetcher: MinecraftServerFetcherChannelKeys.values
};
final Map<MinecraftServerFetcherChannelKeys, String> minecraftServerFetcherChannelKeys = {
  MinecraftServerFetcherChannelKeys.serverIp: "lol"
};*/

// Base widget class that all home widgets must implement
abstract class WidgetBase {
  final String title;
  final String previewImagePath;
  final MethodChannel channel;
  final Enum subtype;

  WidgetBase({
    required this.channel,
    required this.previewImagePath,
    required this.title,
    required this.subtype,
  });
  Widget getOptionsPage({int? widgetId});
}

enum WidgetType { minecraft, general }

// MINECRAFT WIDGETS
enum MinecraftWidgetSubtype { serverFetcher, sign, time }

// -- Minecraft Server Fetcher
class MinecraftServerFetcherChannelKeys {
  final String serverIp;
  final String serverPort;
  final String updateTime;
  final String backgroundId;
  MinecraftServerFetcherChannelKeys({
    required this.serverIp,
    required this.serverPort,
    required this.updateTime,
    required this.backgroundId,
  });
}

class MinecraftServerFetcherWidget implements WidgetBase {
  @override
  final String title = "Minecraft Widget";
  @override
  final String previewImagePath = "assets/images/widgets_minecraft_preview.png";
  @override
  // UPDATE ON ANDROID
  final MethodChannel channel = MethodChannel(
    'com.filippodude.widgets_crate.widgets/minecraft_server_fetcher',
  );
  @override
  Enum get subtype => MinecraftWidgetSubtype.serverFetcher;

  MinecraftServerFetcherChannelKeys channelKeys =
      MinecraftServerFetcherChannelKeys(
        serverIp: "server_ip",
        serverPort: "server_port",
        updateTime: "update_time",
        backgroundId: "background_id",
      );

  final List<String> backgrounds = [
    "assets/images/widgets_minecraft_background_0.png",
    "assets/images/widgets_minecraft_background_1.png",
  ];

  @override
  Widget getOptionsPage({int? widgetId}) {
    return MinecraftServerFetcherWidgetPage(
      widgetId: widgetId,
      widgetInstance: this,
    );
  }

  MinecraftServerFetcherWidget();
}

// -- Minecraft Time
class MinecraftTimeChannelKeys {
  final String backgroundId;
  MinecraftTimeChannelKeys({required this.backgroundId});
}

class MinecraftTimeWidget implements WidgetBase {
  @override
  final String title = "Minecraft Widget";
  @override
  final String previewImagePath =
      "assets/images/widgets_minecraft_time_preview.png";
  @override
  // UPDATE ON ANDROID
  final MethodChannel channel = MethodChannel(
    'com.filippodude.widgets_crate.widgets/minecraft_time',
  );
  @override
  Enum get subtype => MinecraftWidgetSubtype.time;

  MinecraftTimeChannelKeys channelKeys = MinecraftTimeChannelKeys(
    backgroundId: "background_id",
  );

  final List<String> backgrounds = [
    "assets/images/widgets_minecraft_background_0.png",
  ];

  @override
  Widget getOptionsPage({int? widgetId}) {
    return MinecraftTimeWidgetPage(widgetId: widgetId, widgetInstance: this);
  }

  MinecraftTimeWidget();
}

// -- Minecraft Sign
class MinecraftSignChannelKeys {
  final String backgroundId;
  final String row1;
  final String row2;
  final String row3;
  final String row4;
  final String rowsNumber;
  final String textColor;
  MinecraftSignChannelKeys({
    required this.row1,
    required this.row2,
    required this.row3,
    required this.row4,
    required this.rowsNumber,
    required this.backgroundId,
    required this.textColor,
  });
}

class MinecraftSignWidget implements WidgetBase {
  @override
  final String title = "Minecraft Sign Widget";
  @override
  final String previewImagePath =
      "assets/images/widgets_minecraft_sign_preview.png";
  @override
  // UPDATE ON ANDROID
  final MethodChannel channel = MethodChannel(
    'com.filippodude.widgets_crate.widgets/minecraft_sign',
  );
  @override
  Enum get subtype => MinecraftWidgetSubtype.time;

  MinecraftSignChannelKeys channelKeys = MinecraftSignChannelKeys(
    backgroundId: "background_id",
    row1: "row_1",
    row2: "row_2",
    row3: "row_3",
    row4: "row_4",
    rowsNumber: "rows_number",
    textColor: "text_color",
  );

  final List<int> possibleRows = [4, 3, 2, 1];
  final List<String> possibleColors = [
    "White",
    "Black",
    "Red",
    "Blue",
    "Gold",
    "Orange",
  ];
  final List<String> backgrounds = [
    "assets/images/widgets_minecraft_sign_background_0.png",
  ];

  @override
  Widget getOptionsPage({int? widgetId}) {
    return MinecraftSignWidgetPage(widgetId: widgetId, widgetInstance: this);
  }

  MinecraftSignWidget();
}

// GENERAL WIDGETS
enum GeneralWidgetSubtype { poll }

// Poll widget
class GeneralPollChannelKeys {
  final String backgroundId;
  GeneralPollChannelKeys({required this.backgroundId});
}

class GeneralPollWidget implements WidgetBase {
  @override
  final String title = "Poll Widget";
  @override
  final String previewImagePath =
      "assets/images/widgets_general_poll_preview.png";
  @override
  // UPDATE ON ANDROID
  final MethodChannel channel = MethodChannel(
    'com.filippodude.widgets_crate.widgets/poll',
  );
  @override
  Enum get subtype => GeneralWidgetSubtype.poll;

  GeneralPollChannelKeys channelKeys = GeneralPollChannelKeys(
    backgroundId: "background_id",
  );

  final List<String> backgrounds = [
    "assets/images/widgets_minecraft_sign_background_0.png",
  ];

  @override
  Widget getOptionsPage({int? widgetId}) {
    return GeneralPollWidgetPage(widgetId: widgetId, widgetInstance: this);
  }

  GeneralPollWidget();
}

// Copypaste widget
class CopypasteChannelKeys {
  final String backgroundId;
  CopypasteChannelKeys({required this.backgroundId});
}

class CopypasteWidget implements WidgetBase {
  @override
  final String title = "Copypaste Widget";
  @override
  final String previewImagePath =
      "assets/images/widgets_general_poll_preview.png";
  @override
  // UPDATE ON ANDROID
  final MethodChannel channel = MethodChannel(
    'com.filippodude.widgets_crate.widgets/copypaste',
  );
  @override
  Enum get subtype => GeneralWidgetSubtype.poll;

  GeneralPollChannelKeys channelKeys = GeneralPollChannelKeys(
    backgroundId: "background_id",
  );

  final List<String> backgrounds = [
    "assets/images/widgets_minecraft_sign_background_0.png",
  ];

  @override
  Widget getOptionsPage({int? widgetId}) {
    return CopypasteWidgetPage(widgetId: widgetId, widgetInstance: this);
  }

  CopypasteWidget();
}

// Wrapper class that provides additional info about the class
class WidgetInfo {
  final WidgetType type;
  final WidgetBase widgetInstance;
  const WidgetInfo({required this.type, required this.widgetInstance});
}

// List of available widgets
final List<WidgetInfo> availableWidgets = [
  WidgetInfo(
    type: WidgetType.minecraft,
    widgetInstance: MinecraftServerFetcherWidget(),
  ),

  //WidgetInfo(type: WidgetType.minecraft, widgetInstance: MinecraftTimeWidget()),
  WidgetInfo(type: WidgetType.minecraft, widgetInstance: MinecraftSignWidget()),

  // WidgetInfo(
  //  type: WidgetType.general,
  // widgetInstance: GeneralPollWidget()
  // )
];
