import 'package:flutter/material.dart';
import 'package:flutter/rendering.dart';
import 'package:flutter/services.dart';
import 'package:widgetcraft_app/core/widget_configs.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/default_appbar.dart';
import 'package:widgetcraft_app/core/widget_options_pages/shared_components/form/background_radio.dart';
import 'package:widgetcraft_app/features/widget_options/services/android/default_widget_service.dart';

class GeneralPollWidgetPage extends StatefulWidget {
  final GeneralPollWidget widgetInstance;
  final int? widgetId;

  const GeneralPollWidgetPage({
    super.key,
    required this.widgetId,
    required this.widgetInstance,
  });
  @override
  State<GeneralPollWidgetPage> createState() => _WidgetPageState();
}

class _WidgetPageState extends State<GeneralPollWidgetPage> {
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
                            "EMPTY",
                            style: TextStyle(
                              color: Colors.white,
                              fontFamily: "Poppins",
                              fontWeight: FontWeight.bold,
                              fontSize: 16,
                            ),
                          ),
                          const Text(
                            "Votes are completly anonymous!",
                            style: TextStyle(
                              color: Colors.white,
                              fontFamily: "Poppins",
                              fontWeight: FontWeight.bold,
                              fontSize: 12,
                            ),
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
                          const SizedBox(height: 800),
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
