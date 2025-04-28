/*import 'package:flutter/material.dart';
import 'package:flutter/rendering.dart';
import 'package:flutter/services.dart';
import 'package:widgetcraft_app/features/widget_options/services/android/default_widget_service.dart';

import '../widget_options_screen.dart';


class EpicgamesFreeGamesWidgetPage extends StatefulWidget{
  final MethodChannel channel;
  final Map<String, dynamic> jsonPath;
  final int? widgetId;
  
  const EpicgamesFreeGamesWidgetPage({super.key, required this.channel, required this.jsonPath, required this.widgetId});
  @override
  State<EpicgamesFreeGamesWidgetPage> createState() => _EpicgamesFreeGamesWidgetPageState();
}

class _EpicgamesFreeGamesWidgetPageState extends State<EpicgamesFreeGamesWidgetPage>{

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

                      final String dataBackgroundIdKey = "background_id";
      
                      return Column(
                        children: [
                          const Text(
                            "EMPTY", 
                            style: TextStyle(
                            color: Colors.white,
                            fontFamily: "Poppins",
                            fontWeight: FontWeight.bold,
                            fontSize: 16
                          )),
                                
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
                            height: 800,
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
}*/