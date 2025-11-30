import 'package:flutter/material.dart';
import 'package:flutter/rendering.dart';
import 'package:flutter/services.dart';
import 'package:widgetcraft_app/core/widget_configs.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/default_appbar.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/background_radio.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/string_radio.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/text_input.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/updatetime_radio.dart';
import 'package:widgetcraft_app/features/widget_options/services/android/default_widget_service.dart';

class MinecraftSignWidgetPage extends StatefulWidget {
  final MinecraftSignWidget widgetInstance;
  final int? widgetId;

  const MinecraftSignWidgetPage({
    super.key,
    required this.widgetId,
    required this.widgetInstance,
  });
  @override
  State<MinecraftSignWidgetPage> createState() =>
      _MinecraftSignWidgetPageState();
}

class _MinecraftSignWidgetPageState extends State<MinecraftSignWidgetPage> {
  @override
  void initState() {
    super.initState();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.transparent,
      appBar: defaultAppbar(
        context: context,
        title: widget.widgetInstance.title,
        id: widget.widgetId,
        addWidgetFunction:
            () => DefaultWidgetAndroidService.sendAddWidgetToAndroid(
              channel: widget.widgetInstance.channel,
            ),
      ),
      body: Container(
        width: double.infinity,
        child: SingleChildScrollView(
          scrollDirection: Axis.vertical,
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.center,
            children: [
              Container(
                child: Padding(
                  padding: const EdgeInsets.only(top: 8.0),
                  child: FutureBuilder(
                    future:
                        widget.widgetId == null
                            ? DefaultWidgetAndroidService.getWidgetsDefaults(
                              channel: widget.widgetInstance.channel,
                            )
                            : DefaultWidgetAndroidService.getWidgetData(
                              channel: widget.widgetInstance.channel,
                              widgetId: widget.widgetId!,
                            ),
                    builder: (context, snapshot) {
                      if (snapshot.connectionState == ConnectionState.waiting) {
                        return const Center(child: CircularProgressIndicator());
                      } else if (snapshot.hasError ||
                          !mounted ||
                          !snapshot.hasData ||
                          (snapshot.data == null || snapshot.data!.isEmpty)) {
                        Navigator.pop(context);
                        return const SizedBox();
                      }

                      final androidData = snapshot.data!;

                      return Column(
                        children: [
                          const Text(
                            "BACKGROUND",
                            style: TextStyle(
                              color: Colors.white,
                              fontFamily: "Poppins",
                              fontWeight: FontWeight.bold,
                              fontSize: 16,
                            ),
                          ),
                          Padding(
                            padding: const EdgeInsets.only(top: 8.0),
                            child: BackgroundRadio(
                              backgrounds: widget.widgetInstance.backgrounds,
                              defaultValueFunction: () async {
                                return androidData[widget
                                    .widgetInstance
                                    .channelKeys
                                    .backgroundId];
                              },
                              callbackFunction: ({
                                required int backgroundId,
                              }) async {
                                androidData[widget
                                        .widgetInstance
                                        .channelKeys
                                        .backgroundId] =
                                    backgroundId;
                                if (widget.widgetId != null) {
                                  await DefaultWidgetAndroidService.sendToAndroid(
                                    channel: widget.widgetInstance.channel,
                                    newDefaults: androidData,
                                    widgetId: widget.widgetId!,
                                  );
                                } else {
                                  await DefaultWidgetAndroidService.sendDefaultsToAndroid(
                                    channel: widget.widgetInstance.channel,
                                    newDefaults: androidData,
                                  );
                                }
                              },
                            ),
                          ),
                          SignRowsElement(
                            channel: widget.widgetInstance.channel,
                            widgetInstance: widget.widgetInstance,
                            widgetId: widget.widgetId,
                            androidData: androidData,
                          ),

                          /*Container(
                            width: 200,
                            height: 36,
                            alignment: Alignment.center - Alignment(0.2, 0),
                            decoration: BoxDecoration(
                              color: Colors.grey,
                              borderRadius: BorderRadius.circular(5)
                            ),
                            child: Text(
                              "ADD WIDGET", 
                              style: TextStyle(
                                color: Colors.white,
                                fontFamily: "Poppins",
                                fontWeight: FontWeight.bold,
                                fontSize: 16
                              ),
                            ),
                          ),*/
                          const SizedBox(height: 300),
                        ],
                      );
                    },
                  ),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class SignRowsElement extends StatefulWidget {
  final MethodChannel channel;
  final MinecraftSignWidget widgetInstance;
  final int? widgetId;
  final Map<String, dynamic> androidData;

  const SignRowsElement({
    super.key,
    required this.channel,
    required this.widgetInstance,
    required this.widgetId,
    required this.androidData,
  });

  @override
  State<StatefulWidget> createState() => _SignRowsElementState();
}

class _SignRowsElementState extends State<SignRowsElement> {
  int rowsNumber = 0;
  String textColor = "";

  @override
  void initState() {
    super.initState();
    setState(() {
      if (widget.androidData[widget.widgetInstance.channelKeys.rowsNumber] ==
          0) {
        rowsNumber = widget.widgetInstance.possibleRows[0];
      } else {
        rowsNumber =
            widget.androidData[widget.widgetInstance.channelKeys.rowsNumber];
      }

      if (textColor.isEmpty) {
        textColor = widget.widgetInstance.possibleColors[0];
      } else {
        textColor =
            widget.androidData[widget.widgetInstance.channelKeys.rowsNumber];
      }
    });
  }

  @override
  Widget build(BuildContext context) {
    return Column(
      children: [
        const Text(
          "Rows number",
          style: TextStyle(
            color: Colors.white,
            fontFamily: "Poppins",
            fontWeight: FontWeight.bold,
            fontSize: 16,
          ),
        ),

        UpdatetimeRadio(
          buttons: widget.widgetInstance.possibleRows,
          defaultValueFunction: () async {
            return widget.androidData[widget
                .widgetInstance
                .channelKeys
                .rowsNumber];
          },
          callbackFunction: ({required int updateTime}) async {
            // get new rows number
            widget.androidData[widget.widgetInstance.channelKeys.rowsNumber] =
                updateTime;
            if (widget.widgetId != null) {
              DefaultWidgetAndroidService.sendToAndroid(
                channel: widget.channel,
                newDefaults: widget.androidData,
                widgetId: widget.widgetId!,
              );
            } else {
              DefaultWidgetAndroidService.sendDefaultsToAndroid(
                channel: widget.channel,
                newDefaults: widget.androidData,
              );
            }
            setState(() {
              rowsNumber = updateTime;
            });
          },
        ),

        const Text(
          "Text Rows",
          style: TextStyle(
            color: Colors.white,
            fontFamily: "Poppins",
            fontWeight: FontWeight.bold,
            fontSize: 16,
          ),
        ),
        CustomTextInput(
          defaultTextEditingController: TextEditingController(),
          hintText: "Row 1",
          defaultValueFunction: () async {
            return widget.androidData[widget.widgetInstance.channelKeys.row1];
          },
          callbackFunction: ({required String text}) async {
            widget.androidData[widget.widgetInstance.channelKeys.row1] = text;
            if (widget.widgetId != null) {
              await DefaultWidgetAndroidService.sendToAndroid(
                channel: widget.channel,
                newDefaults: widget.androidData,
                widgetId: widget.widgetId!,
              );
            } else {
              await DefaultWidgetAndroidService.sendDefaultsToAndroid(
                channel: widget.channel,
                newDefaults: widget.androidData,
              );
            }
          },
        ),
        if (rowsNumber > 1) ...[
          CustomTextInput(
            defaultTextEditingController: TextEditingController(),
            hintText: "Row 2",
            defaultValueFunction: () async {
              return widget.androidData[widget.widgetInstance.channelKeys.row2];
            },
            callbackFunction: ({required String text}) async {
              widget.androidData[widget.widgetInstance.channelKeys.row2] = text;
              if (widget.widgetId != null) {
                await DefaultWidgetAndroidService.sendToAndroid(
                  channel: widget.channel,
                  newDefaults: widget.androidData,
                  widgetId: widget.widgetId!,
                );
              } else {
                await DefaultWidgetAndroidService.sendDefaultsToAndroid(
                  channel: widget.channel,
                  newDefaults: widget.androidData,
                );
              }
            },
          ),
        ],
        if (rowsNumber > 2) ...[
          CustomTextInput(
            defaultTextEditingController: TextEditingController(),
            hintText: "Row 3",
            defaultValueFunction: () async {
              return widget.androidData[widget.widgetInstance.channelKeys.row3];
            },
            callbackFunction: ({required String text}) async {
              widget.androidData[widget.widgetInstance.channelKeys.row3] = text;
              if (widget.widgetId != null) {
                await DefaultWidgetAndroidService.sendToAndroid(
                  channel: widget.channel,
                  newDefaults: widget.androidData,
                  widgetId: widget.widgetId!,
                );
              } else {
                await DefaultWidgetAndroidService.sendDefaultsToAndroid(
                  channel: widget.channel,
                  newDefaults: widget.androidData,
                );
              }
            },
          ),
        ],
        if (rowsNumber > 3) ...[
          CustomTextInput(
            defaultTextEditingController: TextEditingController(),
            hintText: "Row 4",
            defaultValueFunction: () async {
              return widget.androidData[widget.widgetInstance.channelKeys.row4];
            },
            callbackFunction: ({required String text}) async {
              widget.androidData[widget.widgetInstance.channelKeys.row4] = text;
              if (widget.widgetId != null) {
                await DefaultWidgetAndroidService.sendToAndroid(
                  channel: widget.channel,
                  newDefaults: widget.androidData,
                  widgetId: widget.widgetId!,
                );
              } else {
                await DefaultWidgetAndroidService.sendDefaultsToAndroid(
                  channel: widget.channel,
                  newDefaults: widget.androidData,
                );
              }
            },
          ),
        ],
        Padding(
          padding: EdgeInsetsGeometry.only(top: 10),
          child: const Text(
            "Text color",
            style: TextStyle(
              color: Colors.white,
              fontFamily: "Poppins",
              fontWeight: FontWeight.bold,
              fontSize: 16,
            ),
          ),
        ),
        StringRadio(
          buttons: widget.widgetInstance.possibleColors,
          defaultValueFunction: () async {
            return widget.androidData[widget
                .widgetInstance
                .channelKeys
                .textColor];
          },
          callbackFunction: ({required String selectedString}) async {
            // get new rows number
            widget.androidData[widget.widgetInstance.channelKeys.textColor] =
                selectedString;
            if (widget.widgetId != null) {
              DefaultWidgetAndroidService.sendToAndroid(
                channel: widget.channel,
                newDefaults: widget.androidData,
                widgetId: widget.widgetId!,
              );
            } else {
              DefaultWidgetAndroidService.sendDefaultsToAndroid(
                channel: widget.channel,
                newDefaults: widget.androidData,
              );
            }
            setState(() {
              textColor = selectedString;
            });
          },
        ),
      ],
    );
  }
}
