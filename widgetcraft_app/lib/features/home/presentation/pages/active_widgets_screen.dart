
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:hive_flutter/hive_flutter.dart';
import 'package:widgetcraft_app/core/globals.dart';
import 'package:widgetcraft_app/core/widget_configs.dart';
import 'package:widgetcraft_app/features/home/models/home_args.dart';
import 'package:widgetcraft_app/features/home/presentation/widgets/navbar.dart';
import 'package:widgetcraft_app/features/widget_options/models/widgets_options_args.dart';
import 'package:widgetcraft_app/features/widget_options/services/android/default_widget_service.dart';


class ActiveWidgetsPage extends StatelessWidget{
  final Animation<double>? animation;
  const ActiveWidgetsPage({super.key, this.animation});

  Future<List> getActiveWigetsList() async {
    var finalList = [];
    for(var widgetInfo in availableWidgets){
      final widgetIds = await DefaultWidgetAndroidService.getCurrentWidgets(channel: widgetInfo.widgetInstance.channel);
      for (var id in widgetIds) {
        finalList.add({
          "text": widgetInfo.widgetInstance.title,
          "imagePath": widgetInfo.widgetInstance.previewImagePath,
          "navigatorPath": "/widgetoptions",
          "arguments": WidgetOptionsArguments(WidgetSectionsType.settings, widgetInfo, id),
          "channel": widgetInfo.widgetInstance.channel,
          "id": id,
        });
      }
    }
    return finalList;
  }

  @override
  Widget build(BuildContext context) {
    return Positioned.fill(
      child: Container(
        width: double.infinity,
        decoration: BoxDecoration(
          color: Color(0xFF8D86C9)
        ),
        child: SlideTransition(
          position: Tween<Offset>(
            begin: Offset(1, 0), end: Offset.zero
          ).animate(    
            animation != null
            ? CurvedAnimation(parent: animation!, curve: Curves.ease)
            : const AlwaysStoppedAnimation(1.0),
          ),
          child: SingleChildScrollView(
          scrollDirection: Axis.vertical,
            child: Column(
              children: [
                Padding(
                  padding: EdgeInsets.only(top: 10),
                  child: FractionallySizedBox(
                    widthFactor: 0.8,
                    child: FutureBuilder(
                      future: getActiveWigetsList(), 
                      builder: (context, snapshot) {
                        if (snapshot.connectionState == ConnectionState.waiting) {
                          return const Center(child: CircularProgressIndicator());
                        } else if (snapshot.hasError) {
                          return Text('Error: ${snapshot.error}');
                        } else if (!snapshot.hasData || snapshot.data!.isEmpty) {
                          return Container(
                            alignment: Alignment.center, 
                            child: const Text('No widgets...',
                              style: TextStyle(
                                  color: Color(0xFFF7ECE1),
                                  fontFamily: "Poppins",
                                  fontWeight: FontWeight.bold
                              ),
                            ));
                        }
            
                        final widgetIds = snapshot.data!;
                        return Column(
                          spacing: 10,
                          children: widgetIds.map((widget) => _ActiveWidgetsRow(context: context, text: widget["text"], imagePath: widget["imagePath"], navigatorPath: widget["navigatorPath"], navigatorArguments: widget["arguments"], widgetId: widget["id"], channel: widget["channel"],)).toList(),
                        );
                      }
                    ),
                  ),
                ),
                SizedBox(
                  height: 100 ,
                )
              ],
            ),
          ),
        ),
      ),
    );

  }
  GestureDetector _ActiveWidgetsRow({required BuildContext context, required String text, required String imagePath, required String navigatorPath, required WidgetOptionsArguments navigatorArguments, required int widgetId, required MethodChannel channel}){
    return GestureDetector(
      onTap: (){
        Navigator.pushNamed(
          context,
          navigatorPath,
          arguments: navigatorArguments, 
        );
      },
      child: Container(
        height: 160,
        decoration: BoxDecoration(
          color: Colors.black26.withValues(alpha: 0.5),
          borderRadius: BorderRadius.circular(16),
          boxShadow: [
            BoxShadow(
              color: Color(0xFF242038),
              blurRadius: 4.0,
              spreadRadius: 2.0,
              offset: Offset(2, 4),
            ),
          ],
        
        ),
        child: ClipRRect(
          borderRadius: BorderRadius.circular(16),
          child: Container(
            decoration: BoxDecoration(
              image: DecorationImage(
                image: AssetImage(imagePath),
                fit: BoxFit.cover,
                opacity: 1
      
              )
            ),
            // BACKGROUND FILTER == CRASH?!?!
            child: //BackdropFilter(
              //filter: ImageFilter.blur(sigmaX: 3, sigmaY: 3),
              //child:
               Column(
                children: [
                  Flexible(
                    flex: 2,
                    child: Container(
                      decoration: BoxDecoration(),
                      child: Row(
                        children: [
                          Spacer(),
                          GestureDetector(
                            onTap: () {
                              DefaultWidgetAndroidService.sendDeactivateWidgetToAndroid(channel: channel, widgetId: widgetId);
                              Navigator.pushReplacementNamed(context, "/homepage", arguments: HomeArguments(HomeSectionsType.activeWidgets));
                            },
                            child: ClipRRect(
                              borderRadius: BorderRadius.only(bottomLeft: Radius.circular(10)),
                              child: Container(
                                height: double.infinity,
                                decoration: BoxDecoration(
                                  color: Color(0xFF242038),
                                ),
                                child: Padding(
                                  padding: const EdgeInsets.only(right: 8.0, left: 8.0, top: 8.0),
                                  child: Text("X", 
                                    style: TextStyle(
                                      color: Color(0xFFF7ECE1),
                                      fontFamily: "Poppins",
                                      fontWeight: FontWeight.bold
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          )
                        ]
                      )
                    )
                  ),
                  Flexible( // Only used inside Column Or Row
                    flex: 6,
                    child: Container(
                      decoration: BoxDecoration(),
                      alignment: Alignment.topLeft,
               
                    ),
                  ), 
                  Flexible(
                    flex: 2,
                    child: Container(
                      decoration: BoxDecoration(),
                      child: Row(
                        children: [
                          ClipRRect(
                            borderRadius: BorderRadius.only(topRight: Radius.circular(10)),
                            child: Container(
                              height: double.infinity,
                              decoration: BoxDecoration(
                                color: Color(0xFF242038),
                              ),
                              alignment: Alignment.center,
                              child: Padding(
                                padding: const EdgeInsets.only(left: 8.0, right: 8.0),
                                child: Text(text, 
                                  textAlign: TextAlign.center,
                                  style: TextStyle(
                                    color: Color(0xFFF7ECE1),
                                    fontFamily: "Poppins",
                                    fontWeight: FontWeight.bold
                                  ),
                                ),
                              ),
                            ),
                          ),
      
                          Spacer(),
      
                          ClipRRect(
                            borderRadius: BorderRadius.only(topLeft: Radius.circular(10)),
                            child: Container(
                              height: double.infinity,
                              decoration: BoxDecoration(
                                color: Color(0xFF242038),
                              ),
                              child: Padding(
                                padding: const EdgeInsets.only(right: 8.0, left: 8.0, top: 8.0),
                                child: Text(widgetId.toString(), 
                                  style: TextStyle(
                                    color: Color(0xFFF7ECE1),
                                    fontFamily: "Poppins",
                                    fontWeight: FontWeight.bold
                                  ),
                                ),
                              ),
                            ),
                          )
                        ],
                      ),
                    ),
                  )
                ],
              ),
            //),
          ),
        ),
      ),
    );
  }

}