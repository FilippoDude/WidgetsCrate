
/*import 'package:flutter/material.dart';
import 'package:flutter/rendering.dart';
import 'package:flutter/services.dart';
import 'package:widgetcraft_app/core/globals.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/background_radio.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/text_input.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/updatetime_radio.dart';
import 'package:widgetcraft_app/features/widget_options/services/android/default_widget_service.dart';

import '../widget_options_screen.dart';

final String dataBackgroundIdKey = "background_id";
final String dataRowsNumberKey = "rows_number";
final String dataRow1Key = "row_1";
final String dataRow2Key = "row_2";
final String dataRow3Key = "row_3";
final String dataRow4Key = "row_4";


class MinecraftSignWidgetPage extends StatefulWidget{
  final MethodChannel channel;
  final Map<String, dynamic> jsonPath;
  final int? widgetId;
  const MinecraftSignWidgetPage({super.key, required this.channel, required this.jsonPath, required this.widgetId});

  @override
  State<MinecraftSignWidgetPage> createState() => _MinecraftSignWidgetPageState();
}

class _MinecraftSignWidgetPageState extends State<MinecraftSignWidgetPage>{  
  @override
  void initState() {
    super.initState();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.transparent,
      appBar: pagesAppBar(context: context, title: widget.jsonPath["title"], id: widget.widgetId, addWidgetFunction: () => DefaultWidgetAndroidService.sendAddWidgetToAndroid(channel: widget.channel)),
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
                    future: widget.widgetId == null ? DefaultWidgetAndroidService.getWidgetsDefaults(channel: widget.channel) : DefaultWidgetAndroidService.getWidgetData(channel: widget.channel, widgetId: widget.widgetId!),
                    builder: (context, snapshot) {
                      if (snapshot.connectionState == ConnectionState.waiting) {
                        return const Center(child: CircularProgressIndicator());
                      } else if (snapshot.hasError || !mounted || !snapshot.hasData || (snapshot.data == null || snapshot.data!.isEmpty)) {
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
                            fontSize: 16
                          )),
                          Padding(
                            padding: const EdgeInsets.only(top: 8.0),
                            child: BackgroundRadio(
                              backgrounds: widget.jsonPath["options"]["backgrounds"], 
                              defaultValueFunction: () async {return androidData[dataBackgroundIdKey];},
                              callbackFunction: ({required int backgroundId}) async {
                                androidData[dataBackgroundIdKey] = backgroundId;
                                if(widget.widgetId != null){
                                  await DefaultWidgetAndroidService.sendToAndroid(channel: widget.channel, newDefaults: androidData, widgetId: widget.widgetId!);
                                } else {
                                  await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.channel,newDefaults: androidData);
                                }
                            }),
                          ),
                          SignRowsElement(channel: widget.channel, jsonPath: widget.jsonPath, widgetId: widget.widgetId, androidData: androidData),
                                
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
                          const SizedBox(
                            height: 300,
                          )
                        ],
                      );
                    }
                  ),
                ),
              )
            ],
          ),
        ),
      ),
    );
  }
}

class SignRowsElement extends StatefulWidget{
  final MethodChannel channel;
  final Map<String, dynamic> jsonPath;
  final int? widgetId;
  final Map<String, dynamic> androidData;

  const SignRowsElement({super.key, required this.channel, required this.jsonPath, required this.widgetId, required this.androidData});

  @override
  State<StatefulWidget> createState() => _SignRowsElementState();
}

class _SignRowsElementState extends State<SignRowsElement>{
  int rowsNumber = 0;

  @override
  void initState() {
    super.initState();
    setState(() {
      if(widget.androidData[dataRowsNumberKey] == 0){
        rowsNumber = widget.jsonPath["options"]["possible_rows"][0];
      } else {
        rowsNumber = widget.androidData[dataRowsNumberKey];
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
          fontSize: 16
        )),
        UpdatetimeRadio(
          buttons: widget.jsonPath["options"]["possible_rows"],
          defaultValueFunction: () async {return widget.androidData[dataRowsNumberKey];},
          callbackFunction: ({required int updateTime}) async { // get new rows number
            widget.androidData[dataRowsNumberKey] = updateTime;
            if(widget.widgetId != null){
              DefaultWidgetAndroidService.sendToAndroid(channel: widget.channel, newDefaults: widget.androidData, widgetId: widget.widgetId!);
            } else {
              DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.channel, newDefaults: widget.androidData);
            }
            setState(() {rowsNumber = updateTime;});
        }),

        const Text(
          "Text Rows", 
          style: TextStyle(
          color: Colors.white,
          fontFamily: "Poppins",
          fontWeight: FontWeight.bold,
          fontSize: 16
        )),
        CustomTextInput(
          defaultTextEditingController: TextEditingController(),
          hintText: "Row 1",
          defaultValueFunction: () async {return widget.androidData[dataRow1Key];},
          callbackFunction: ({required String text}) async {
            widget.androidData[dataRow1Key] = text;
            if(widget.widgetId != null){
              await DefaultWidgetAndroidService.sendToAndroid(channel: widget.channel, newDefaults: widget.androidData, widgetId: widget.widgetId!);
            } else {
              await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.channel, newDefaults: widget.androidData);
          }
        }),
        CustomTextInput(
          defaultTextEditingController: TextEditingController(),
          hintText: "Row 2",
          defaultValueFunction: () async {return widget.androidData[dataRow2Key];},
          callbackFunction: ({required String text}) async {
            widget.androidData[dataRow2Key] = text;
            if(widget.widgetId != null){
              await DefaultWidgetAndroidService.sendToAndroid(channel: widget.channel, newDefaults: widget.androidData, widgetId: widget.widgetId!);
            } else {
              await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.channel, newDefaults: widget.androidData);
          }
        }),
        if (rowsNumber > 2) ...[
          CustomTextInput(
            defaultTextEditingController: TextEditingController(),
            hintText: "Row 3",
            defaultValueFunction: () async {return widget.androidData[dataRow3Key];},
            callbackFunction: ({required String text}) async {
              widget.androidData[dataRow3Key] = text;
              if(widget.widgetId != null){
                await DefaultWidgetAndroidService.sendToAndroid(channel: widget.channel, newDefaults: widget.androidData, widgetId: widget.widgetId!);
              } else {
                await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.channel, newDefaults: widget.androidData);
            }
          }),
          CustomTextInput(
            defaultTextEditingController: TextEditingController(),
            hintText: "Row 4",
            defaultValueFunction: () async {return widget.androidData[dataRow4Key];},
            callbackFunction: ({required String text}) async {
              widget.androidData[dataRow4Key] = text;
              if(widget.widgetId != null){
                await DefaultWidgetAndroidService.sendToAndroid(channel: widget.channel, newDefaults: widget.androidData, widgetId: widget.widgetId!);
              } else {
                await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.channel, newDefaults: widget.androidData);
            }
          }
          ),
        ],
      ],
    );
  }
}
*/