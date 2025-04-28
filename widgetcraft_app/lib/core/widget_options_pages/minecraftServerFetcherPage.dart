



import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:widgetcraft_app/core/globals.dart';
import 'package:widgetcraft_app/core/widget_configs.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/default_appbar.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/background_radio.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/server_text_input.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/updatetime_radio.dart';
import 'package:widgetcraft_app/features/widget_options/services/android/default_widget_service.dart';


class MinecraftServerFetcherWidgetPage extends StatefulWidget{
  final MinecraftServerFetcherWidget widgetInstance;
  final int? widgetId;
  
  const MinecraftServerFetcherWidgetPage({super.key, required this.widgetId, required this.widgetInstance});
  @override
  State<MinecraftServerFetcherWidgetPage> createState() => _MinecraftServerFetcherWidgetPageState();
}

class _MinecraftServerFetcherWidgetPageState extends State<MinecraftServerFetcherWidgetPage>{

  @override
  void initState() {
    super.initState();
  }

  @override
  Widget build(BuildContext context) {

    return Scaffold(
      backgroundColor: Colors.transparent,
      appBar: defaultAppbar(context: context, title: widget.widgetInstance.title, id: widget.widgetId, addWidgetFunction: () => DefaultWidgetAndroidService.sendAddWidgetToAndroid(channel: widget.widgetInstance.channel)),
      body: Container(
        color: Colors.transparent,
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
                    future: widget.widgetId == null ? DefaultWidgetAndroidService.getWidgetsDefaults(channel: widget.widgetInstance.channel) : DefaultWidgetAndroidService.getWidgetData(channel: widget.widgetInstance.channel, widgetId: widget.widgetId!),
                    builder: (context, snapshot) {
                      if (snapshot.connectionState == ConnectionState.waiting) {
                        return const Center(child: CircularProgressIndicator());
                      } else if (snapshot.hasError || !mounted || !snapshot.hasData || (snapshot.data == null || snapshot.data!.isEmpty)) {
                        Navigator.pop(context);
                        return const SizedBox(); 
                      }

                      final androidData = snapshot.data!;

                      final String dataServerIpKey = widget.widgetInstance.channelKeys.serverIp;
                      final String dataServerPortKey = widget.widgetInstance.channelKeys.serverPort;
                      final String dataUpdateTimeKey = widget.widgetInstance.channelKeys.updateTime;
                      final String dataBackgroundIdKey = widget.widgetInstance.channelKeys.backgroundId;
      
                      return Column(
                        children: [
                          
                          const Text(
                            "UPDATE TIME", 
                            style: TextStyle(
                            color: Colors.white,
                            fontFamily: "Poppins",
                            fontWeight: FontWeight.bold,
                            fontSize: 16
                          )),
                          UpdatetimeRadio(
                            buttons: Globals.widgetUpdateTimes, 
                            defaultValueFunction: () async {return androidData[dataUpdateTimeKey];},
                            callbackFunction: ({required int updateTime}) async {
                              androidData[dataUpdateTimeKey] = updateTime;
                              if(widget.widgetId != null){
                                await DefaultWidgetAndroidService.sendToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData, widgetId: widget.widgetId!);
                              } else {
                                await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData);
                              }
                          }),
                                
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
                              backgrounds: widget.widgetInstance.backgrounds, 
                              defaultValueFunction: () async {return androidData[dataBackgroundIdKey];},
                              callbackFunction: ({required int backgroundId}) async {
                                androidData[dataBackgroundIdKey] = backgroundId;
                                if(widget.widgetId != null){
                                  await DefaultWidgetAndroidService.sendToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData, widgetId: widget.widgetId!);
                                } else {
                                  await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData);
                                }
                            }),
                          ),
                          const Padding(
                            padding: const EdgeInsets.only(top: 8.0),
                            child: Text(
                              "SERVER", 
                              style: TextStyle(
                              color: Colors.white,
                              fontFamily: "Poppins",
                              fontWeight: FontWeight.bold,
                              fontSize: 16
                            )),
                          ),
                          ServerTextInput(
                            defaultValueFunctionServer: () async {return androidData[dataServerIpKey];},
                            callbackFunctionServer: ({required String text}) async {
                              androidData[dataServerIpKey] = text;
                              if(widget.widgetId != null){
                                await DefaultWidgetAndroidService.sendToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData, widgetId: widget.widgetId!);
                              } else {
                                await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData);
                              }
                            },
                            defaultValueFunctionPort: () async {return androidData[dataServerPortKey];},
                            callbackFunctionPort: ({required String text}) async {
                              androidData[dataServerPortKey] = text;
                              if(widget.widgetId != null){
                                await DefaultWidgetAndroidService.sendToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData, widgetId: widget.widgetId!);
                              } else {
                                await DefaultWidgetAndroidService.sendDefaultsToAndroid(channel: widget.widgetInstance.channel, newDefaults: androidData);
                              }
                            },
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