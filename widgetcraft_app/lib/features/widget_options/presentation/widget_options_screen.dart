

import 'dart:ffi';

import 'package:flutter/material.dart';
import 'package:flutter_svg/svg.dart';
import 'package:widgetcraft_app/features/widget_options/models/widgets_options_args.dart';


class WidgetOptionsPage extends StatelessWidget{
  final Animation<double>? animation;
  final WidgetOptionsArguments arguments;
  const WidgetOptionsPage({super.key, this.animation, this.arguments = const WidgetOptionsArguments(WidgetSectionsType.settings, null, null)});

  @override
  Widget build(BuildContext context) {
    Widget child = Scaffold();
    switch (arguments.section) {
      case WidgetSectionsType.settings:
        if(arguments.widgetInfo != null){
          child = arguments.widgetInfo!.widgetInstance.getOptionsPage(widgetId: arguments.widgetId);
        }
    }

    // return animated page
    return Stack(
      children: [
        Positioned.fill(
          child: SlideTransition(
            position: Tween<Offset>(
              begin: Offset(0, -1), end: Offset(0, 0),
            ).animate( animation != null
              ? CurvedAnimation(parent: animation!, curve: Curves.ease)
              : const AlwaysStoppedAnimation(1.0),
            ),
            child: Container(
              color: Color(0xFF222222),
              width: double.infinity
            ),
          ),
        ),

        Positioned.fill(
          child: FutureBuilder(
            future: Future.delayed(Duration(milliseconds: 300)),
            builder: (context, snapshot) {
              if (snapshot.connectionState == ConnectionState.done) {
                if(animation != null){
                  return FadeTransition(
                    opacity: Tween<double>(begin: 0.0, end: 1.0).animate(
                      CurvedAnimation(parent: animation!, curve: const Interval(0.6, 1, curve: Curves.easeIn))
                    ),
                    child: child,
                  );
                } else {
                  return child;
                }
              } else {
                return SizedBox();
              }
            },
          ),
        ),
      ],
    );
  }
}
